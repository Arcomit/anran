package mod.arcomit.anran.content.init;

import mod.arcomit.anran.Anran;
import mod.arcomit.anran.content.item.ItemAnran_Bewitch;
import mod.arcomit.anran.content.item.ItemAnran_Deathbind;
import mod.arcomit.anran.content.item.ItemAnran_Seal;
import mods.flammpfeil.slashblade.item.ItemTierSlashBlade;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

/**
 * @Author: Arcomit
 * @CreateTime: 2025-09-23 11:57
 * @Description: TODO
 */
public class ArItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, Anran.MODID);

    public static final RegistryObject<Item> ANRAN_SEAL = ITEMS.register("anran_seal",
            () -> new ItemAnran_Seal(new ItemTierSlashBlade(40, 4F), 4, 0.0F, (new Item.Properties())));

    public static final RegistryObject<Item> ANRAN_BEWITCH = ITEMS.register("anran_bewitch",
            () -> new ItemAnran_Bewitch(new ItemTierSlashBlade(40, 4F), 4, 0.0F, (new Item.Properties())));

    public static final RegistryObject<Item> ANRAN_DEATHBIND = ITEMS.register("anran_deathbind",
            () -> new ItemAnran_Deathbind(new ItemTierSlashBlade(40, 4F), 4, 0.0F, (new Item.Properties())));

    public static void register(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
    }
}
