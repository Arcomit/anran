package mod.arcomit.anran.content.init;

import mod.arcomit.anran.Anran;
import mod.arcomit.anran.content.combo.SealComboCommands;
import mods.flammpfeil.slashblade.SlashBlade;
import mods.flammpfeil.slashblade.ability.StunManager;
import mods.flammpfeil.slashblade.event.client.UserPoseOverrider;
import mods.flammpfeil.slashblade.init.DefaultResources;
import mods.flammpfeil.slashblade.registry.combo.ComboCommands;
import mods.flammpfeil.slashblade.registry.combo.ComboState;
import mods.flammpfeil.slashblade.util.AttackManager;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

/**
 * @Author: Arcomit
 * @CreateTime: 2025-09-24 14:58
 * @Description: TODO
 */
public class ArComboStates {
    public static final DeferredRegister<ComboState> COMBO_STATES = DeferredRegister.create(ComboState.REGISTRY_KEY, Anran.MODID);

    public static final RegistryObject<ComboState> SEAL_COMBO_ROOT = COMBO_STATES.register(
            "seal_combo_root",
            ComboState.Builder.newInstance()
                    .startAndEnd(0, 1)
                    .loop()
                    .timeout(1000)
                    .motionLoc(DefaultResources.ExMotionLocation)
                    .next(entity -> Anran.prefix("combo_a1_seal"))
                    .nextOfTimeout(entity -> SlashBlade.prefix("none"))
                    .addTickAction(UserPoseOverrider::resetRot)
                    ::build
    );

    public static final RegistryObject<ComboState> COMBO_A1_SEAL = COMBO_STATES.register(
            "combo_a1_seal",
            ComboState.Builder.newInstance()
                    .startAndEnd(1, 41)
                    .priority(100)
                    .motionLoc(DefaultResources.ExMotionLocation)
                    .next(
                            ComboState.TimeoutNext.buildFromFrame(
                                    5,
                                    entity -> Anran.prefix("combo_a2_seal")
                            )
                    )
                    .nextOfTimeout(entity -> SlashBlade.prefix("none"))
                    .clickAction(entity -> AttackManager.doSlash(entity, -10, true, false, 0.44f))
                    .addTickAction(UserPoseOverrider::resetRot)
                    .addHitEffect(StunManager::setStun)
                    ::build
    );

    public static final RegistryObject<ComboState> COMBO_A2_SEAL = COMBO_STATES.register(
            "combo_a2_seal",
            ComboState.Builder.newInstance()
                    .startAndEnd(100, 151)
                    .priority(100)
                    .motionLoc(DefaultResources.ExMotionLocation)
                    .next(
                            ComboState.TimeoutNext.buildFromFrame(
                                    5,
                                    entity -> Anran.prefix("combo_a1_seal")
                            )
                    )
                    .nextOfTimeout(entity -> SlashBlade.prefix("none"))
                    .clickAction((e) -> AttackManager.doSlash(e, 180 - 10, true, false, 0.44f))
                    .addHitEffect(StunManager::setStun)
                    ::build
    );

    public static void register(IEventBus modEventBus) {
        COMBO_STATES.register(modEventBus);
    }
}
