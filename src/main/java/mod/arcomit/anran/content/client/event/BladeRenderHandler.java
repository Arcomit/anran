package mod.arcomit.anran.content.client.event;

import mod.arcomit.anran.Anran;
import mod.arcomit.anran.content.init.ArItems;
import mods.flammpfeil.slashblade.client.renderer.model.BladeModel;
import mods.flammpfeil.slashblade.item.ItemSlashBlade;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ModelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

import static mods.flammpfeil.slashblade.client.ClientHandler.bakeBlade;

/**
 * @Author: Arcomit
 * @CreateTime: 2025-09-23 12:29
 * @Description: TODO
 */
@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, modid = Anran.MODID, value = Dist.CLIENT)
public class BladeRenderHandler {
    @SubscribeEvent
    public static void setModelUser(final FMLClientSetupEvent event) {
        ArItems.ITEMS.getEntries().forEach(item -> {
            if (item.get() instanceof ItemSlashBlade blade) {
                ItemProperties.register(blade, ResourceLocation.parse("slashblade:user"),
                        (stack, level, entity, seed) -> {
                            BladeModel.user = entity;
                            return 0;
                        }
                );
            }
        });
    }

    @SubscribeEvent()
    public static void baked(final ModelEvent.ModifyBakingResult event) {
        ArItems.ITEMS.getEntries().forEach(item -> {
            if (item.get() instanceof ItemSlashBlade blade) {
                bakeBlade(blade, event);
            }
        });
    }
}
