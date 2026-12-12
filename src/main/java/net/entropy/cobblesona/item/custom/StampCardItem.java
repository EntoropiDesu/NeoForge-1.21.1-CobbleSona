package net.entropy.cobblesona.item.custom;
import net.entropy.cobblesona.CobbleSona;
import net.entropy.cobblesona.component.ModDataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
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

    // Textures stamp_card_0 .. stamp_card_6. Independent of maxStamps.
    public static final int TEXTURE_COUNT = 7;
    public static final ResourceLocation STAGE_PROPERTY =
            ResourceLocation.fromNamespaceAndPath(CobbleSona.MOD_ID, "stamp_stage");

    // Texture index for this stack. First = empty, last = full, others spread between.
    public static int textureStage(ItemStack stack) {
        int count = stack.getOrDefault(ModDataComponents.STAMPCOUNT, 0);
        int last = TEXTURE_COUNT - 1;
        if (count <= 0) return 0;
        if (count >= maxStamps) return last;
        return Math.max(1, count * last / maxStamps);
    }

    @Override @ParametersAreNonnullByDefault
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        Integer stampCount = stack.getOrDefault(ModDataComponents.STAMPCOUNT, 0);
        tooltipComponents.add(Component.translatable("text.entropyscobblesona.display_stamp_count", stampCount.toString(), maxStamps));
        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
    }
}
