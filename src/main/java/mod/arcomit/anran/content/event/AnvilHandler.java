package mod.arcomit.anran.content.event;

import mod.arcomit.anran.Anran;
import mod.arcomit.anran.content.item.ItemAnran_Seal;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.AnvilUpdateEvent;
import net.minecraftforge.event.entity.player.AnvilRepairEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.jetbrains.annotations.TestOnly;


/**
 * @Author: Arcomit
 * @CreateTime: 2025-09-24 16:53
 * @Description: TODO
 */
@Mod.EventBusSubscriber(modid = Anran.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class AnvilHandler {

    @SubscribeEvent(priority = EventPriority.LOW)
    public static void onAnvilChange(AnvilUpdateEvent event) {

        ItemStack blade = event.getLeft();
        ItemStack material = event.getRight();

        ItemStack outPut = event.getOutput();

        if (outPut.isEmpty()){
            outPut = blade.copy();
        }

        if (outPut.getItem() instanceof ItemAnran_Seal && material.isEmpty()){
            String pattern = blade.getHoverName().getString();
            if (blade.getOrCreateTag().contains("etched")){
                pattern = pattern.replace(blade.getOrCreateTag().getString("etched"), "");
            }

            String changedName = event.getName();
            if (!changedName.equals("")){
                StringBuilder result = new StringBuilder(changedName);

                // 按顺序遍历pattern中的每个字符
                for (char c : pattern.toCharArray()) {
                    // 查找字符在当前结果中的首次出现位置
                    int index = result.indexOf(String.valueOf(c));
                    if (index != -1) {
                        // 删除找到的字符
                        result.deleteCharAt(index);
                    }
                }
                if (!result.toString().equals("")){
                    outPut.getOrCreateTag().putString("etched", result.toString());
                }else {
                    outPut.getOrCreateTag().remove("etched");
                }
                outPut.resetHoverName();
                event.setCost(1);
                event.setOutput(outPut);
            }
        }
    }
}
