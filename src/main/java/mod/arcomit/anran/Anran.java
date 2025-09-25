package mod.arcomit.anran;

import com.mojang.logging.LogUtils;
import mod.arcomit.anran.content.combo.SealComboCommands;
import mod.arcomit.anran.content.init.ArComboStates;
import mod.arcomit.anran.content.init.ArItems;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(Anran.MODID)
public class Anran {

    public static final String MODID = "slashblade_anran";
    public static final Logger LOGGER = LogUtils.getLogger();

    public Anran(FMLJavaModLoadingContext context) {
        LOGGER.info(MODID + " is loaded!");
        IEventBus modEventBus = context.getModEventBus();
        IEventBus forgeEventBus = MinecraftForge.EVENT_BUS;

        ArItems.register(modEventBus);
        ArComboStates.register(modEventBus);
        SealComboCommands.init();

        // Register our mod's ForgeConfigSpec so that Forge can create and load the config file for us
        context.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    public static ResourceLocation prefix(String path) {
        return ResourceLocation.fromNamespaceAndPath(Anran.MODID, path);
    }
}
