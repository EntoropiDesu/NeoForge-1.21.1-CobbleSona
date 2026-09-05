package net.entropy.cobblesona.item.custom;
import net.entropy.cobblesona.component.ModDataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import javax.annotation.ParametersAreNonnullByDefault;
import java.util.List;

public class StampCardItem extends Item {

    public StampCardItem(Properties properties) {
        super(properties);
    }

    public static final Integer maxStamps = 6;

    @Override @ParametersAreNonnullByDefault
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        Integer stampCount = stack.getOrDefault(ModDataComponents.STAMPCOUNT, 0);
        tooltipComponents.add(Component.translatable("text.entropyscobblesona.display_stamp_count", stampCount.toString(), maxStamps));
        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
    }
}
