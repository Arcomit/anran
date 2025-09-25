package mod.arcomit.anran.content.client.event;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import mod.arcomit.anran.Anran;
import mod.arcomit.anran.content.item.ItemAnran_Seal;
import mod.arcomit.anran.core.obj.ObjModel;
import mod.arcomit.anran.core.obj.event.ObjModelManager;
import mod.arcomit.anran.utils.WriteVerticesInfo;
import mods.flammpfeil.slashblade.client.renderer.model.BladeModelManager;
import mods.flammpfeil.slashblade.client.renderer.model.obj.Face;
import mods.flammpfeil.slashblade.client.renderer.model.obj.WavefrontObject;
import mods.flammpfeil.slashblade.client.renderer.util.BladeRenderState;
import mods.flammpfeil.slashblade.event.client.RenderOverrideEvent;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.function.Function;

/**
 * @Author: Arcomit
 * @CreateTime: 2025-09-23 12:31
 * @Description: TODO
 */
@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.FORGE, modid = Anran.MODID, value = Dist.CLIENT)
public class AnranRenderHandler {
//    private static float currentVOffset = 0.0f;
//    private static final float SCROLL_SPEED = 0.5f;
//    private static ResourceLocation default_textrue = AnythingSlashblade.prefix("model/blade/black_smoke.png");
//    private static ResourceLocation default_model = AnythingSlashblade.prefix("model/blade/three.obj");
//    @SubscribeEvent
//    public static void onRender(RenderOverrideEvent event) {
//        if (event.getStack().getItem() instanceof AnythingSlashBladeItem) {
//            Minecraft mc = Minecraft.getInstance();
//            PoseStack poseStack = event.getPoseStack();
//            MultiBufferSource bufferSource = event.getBuffer();
//            int packedLight = event.getPackedLightIn();
//            float partialTick = mc.getPartialTick();
//
//            WavefrontObject model = BladeModelManager.getInstance().getModel(default_model);
//            if (event.getTarget().equals("effect")){
//                event.setCanceled(true);
//                currentVOffset -= SCROLL_SPEED * partialTick / 20.0f;
//                currentVOffset %= 1.0f;
//                Face.setUvOperator(1.0f, 1.0f, 0.0f, currentVOffset);
//                BladeRenderState.renderOverrided(ItemStack.EMPTY, model, "back_smoke", default_textrue, poseStack, bufferSource,
//                        packedLight);
//            }
//        }
//    }

    private static ResourceLocation default_model = Anran.prefix("slashblade/models/one.obj");
    @SubscribeEvent
    public static void onRender(RenderOverrideEvent event) {
        ItemStack blade = event.getStack();
        String target = event.getTarget();
        if (blade.getItem() instanceof ItemAnran_Seal && !target.startsWith("item_")) {
            event.setCanceled(true);

            Face.resetMatrix();
            Face.resetLightMap();
            Face.resetCol();
            Face.resetAlphaOverride();
            Face.resetUvOperator();
            BladeRenderState.resetCol();

            ResourceLocation texture = event.getTexture();
            PoseStack poseStack = event.getPoseStack();
            MultiBufferSource buffer = event.getBuffer();
            int packedLightIn = event.getPackedLightIn();
            Function<ResourceLocation, RenderType> getRenderType = event.getGetRenderType();
            boolean enableEffect = event.isEnableEffect();

            ObjModel model = ObjModelManager.get(default_model);
            RenderType rt = getRenderType.apply(texture);
            VertexConsumer vc = buffer.getBuffer(rt);//这行不要去掉，将 renderType 放入 MultiBufferSource 中，确保渲染将在 Iris 批量实体渲染中运行。

            WriteVerticesInfo.setLightMap(packedLightIn);
            WriteVerticesInfo.setPoseStack(poseStack);
            model.renderOnly(rt, target);
            if (blade.hasFoil() && enableEffect) {
                rt = BladeRenderState.getSlashBladeGlint();
                vc = buffer.getBuffer(rt);
                model.renderOnly(rt, target);
            }
            WriteVerticesInfo.resetPoseStack();
            WriteVerticesInfo.resetLightMap();
        }
    }
}
