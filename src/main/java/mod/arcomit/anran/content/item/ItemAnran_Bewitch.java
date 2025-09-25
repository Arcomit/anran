package mod.arcomit.anran.content.item;

import mod.arcomit.anran.Anran;
import mods.flammpfeil.slashblade.client.renderer.CarryType;
import mods.flammpfeil.slashblade.item.ItemSlashBlade;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraftforge.common.capabilities.ICapabilityProvider;

import java.awt.*;

/**
 * @Author: Arcomit
 * @CreateTime: 2025-09-23 12:24
 * @Description: TODO
 */
public class ItemAnran_Bewitch extends ItemSlashBlade {
    public ItemAnran_Bewitch(Tier tier, int attackDamageIn, float attackSpeedIn, Properties builder) {
        super(tier, attackDamageIn, attackSpeedIn, builder);
    }

    ResourceLocation textrue = Anran.prefix("model/blade/one.png");
    ResourceLocation model = Anran.prefix("model/blade/one.obj");
    @Override
    public ICapabilityProvider initCapabilities(ItemStack stack, CompoundTag nbt) {
        CompoundTag tag = stack.getOrCreateTag();
        if (tag.contains("bladeState")) {
            CompoundTag bladeState = tag.getCompound("bladeState");
            bladeState.putString("TextureName", textrue.toString());
            bladeState.putString("ModelName", model.toString());
            bladeState.putInt("maxDamage", 1);
            bladeState.putFloat("baseAttackModifier", 1.0F);
            bladeState.putInt("SummonedSwordColor", new Color(3355647).getRGB());
            bladeState.putByte("StandbyRenderType", (byte) CarryType.NINJA.ordinal());
        }else{
            CompoundTag bladeState = new CompoundTag();
            bladeState.putString("TextureName", textrue.toString());
            bladeState.putString("ModelName", model.toString());
            bladeState.putInt("maxDamage", 1);
            bladeState.putFloat("baseAttackModifier", 1.0F);
            bladeState.putInt("SummonedSwordColor", new Color(3355647).getRGB());
            bladeState.putByte("StandbyRenderType", (byte) CarryType.NINJA.ordinal());
            tag.put("bladeState", bladeState);
        }
        tag.putBoolean("Unbreakable", true);//封印阶段不可破坏
        return super.initCapabilities(stack, nbt);
    }

    @Override
    public String getDescriptionId(ItemStack stack) {
        return super.getDescriptionId(stack);
    }
}
