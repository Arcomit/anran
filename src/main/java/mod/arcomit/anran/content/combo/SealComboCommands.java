package mod.arcomit.anran.content.combo;

import mods.flammpfeil.slashblade.capability.inputstate.CapabilityInputState;
import mods.flammpfeil.slashblade.registry.ComboStateRegistry;
import mods.flammpfeil.slashblade.registry.combo.ComboCommands;
import mods.flammpfeil.slashblade.util.InputCommand;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;

import java.util.Comparator;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/**
 * @Author: Arcomit
 * @CreateTime: 2025-09-24 14:57
 * @Description: TODO
 */
public class SealComboCommands {
    private static final Map<EnumSet<InputCommand>, ResourceLocation> COMBO_MAPPING = new HashMap();

    public static void init() {
        COMBO_MAPPING.put(
                EnumSet.of(
                        InputCommand.ON_GROUND,
                        InputCommand.SNEAK    ,
                        InputCommand.FORWARD  ,
                        InputCommand.R_CLICK
                ),
                ComboStateRegistry.VOID_SLASH.getId()
        );

        COMBO_MAPPING.put(
                EnumSet.of(
                        InputCommand.ON_GROUND,
                        InputCommand.L_CLICK
                ),
                ComboStateRegistry.JUDGEMENT_CUT.getId()
        );

        COMBO_MAPPING.put(
                EnumSet.of(
                        InputCommand.ON_GROUND,
                        InputCommand.BACK     ,
                        InputCommand.SNEAK    ,
                        InputCommand.R_CLICK
                ),
                ComboStateRegistry.VOID_SLASH.getId()
        );

        COMBO_MAPPING.put(
                EnumSet.of(
                        InputCommand.ON_GROUND,
                        InputCommand.R_CLICK
                ),
                ComboStateRegistry.PIERCING_JUST.getId()
        );

        COMBO_MAPPING.put(
                EnumSet.of(
                        InputCommand.ON_AIR,
                        InputCommand.SNEAK,
                        InputCommand.BACK,
                        InputCommand.R_CLICK
                ),
                ComboStateRegistry.DRIVE_HORIZONTAL.getId()
        );

        COMBO_MAPPING.put(
                EnumSet.of(
                        InputCommand.ON_AIR
                ),
                ComboStateRegistry.SAKURA_END_LEFT.getId()
        );
    }

    public static ResourceLocation getComboByCommand(LivingEntity a) {
        return ComboCommands.initStandByCommand(a, COMBO_MAPPING);
    }
}
