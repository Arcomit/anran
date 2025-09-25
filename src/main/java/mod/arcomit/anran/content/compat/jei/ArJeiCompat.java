package mod.arcomit.anran.content.compat.jei;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.registration.ISubtypeRegistration;
import mod.arcomit.anran.Anran;
import mod.arcomit.anran.content.init.ArItems;
import mods.flammpfeil.slashblade.compat.jei.JEICompat;
import mods.flammpfeil.slashblade.item.ItemSlashBlade;
import net.minecraft.resources.ResourceLocation;

/**
 * @Author: Arcomit
 * @CreateTime: 2025-09-23 11:58
 * @Description: TODO
 */
@JeiPlugin
public class ArJeiCompat implements IModPlugin {

    @Override
    public ResourceLocation getPluginUid() {
        return ResourceLocation.fromNamespaceAndPath(Anran.MODID, "jei_plugin");
    }

    @Override
    public void registerItemSubtypes(ISubtypeRegistration registration) {
        ArItems.ITEMS.getEntries().forEach(item -> {
            if (item.get() instanceof ItemSlashBlade blade) {
                registration.registerSubtypeInterpreter(blade, JEICompat::syncSlashBlade);
            }
        });
    }
}
