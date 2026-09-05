package net.entropy.cobblesona.block.custom;
import net.entropy.cobblesona.component.ModDataComponents;
import net.entropy.cobblesona.item.ModItems;
import net.entropy.cobblesona.item.custom.StampCardItem;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.NotNull;

public class StampBlock extends Block {
    public static final BooleanProperty CLICKABLE = BooleanProperty.create("clickable");

    public StampBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.defaultBlockState().setValue(CLICKABLE, true));
    }

    @Override
    protected @NotNull ItemInteractionResult useItemOn(@NotNull ItemStack stack, @NotNull BlockState state,
                                                       Level level, @NotNull BlockPos pos, @NotNull Player player,
                                                       @NotNull InteractionHand hand, @NotNull BlockHitResult hitResult) {
        if(!level.isClientSide()) {
            //check if itemstack.getitem.getitem in hand slot is a stamp card.
            if(stack.getItem().getClass() == ModItems.STAMP_CARD.get().getClass()) {
                Boolean clickable = state.getValue(StampBlock.CLICKABLE);
                Integer stampCount = player.getItemInHand(hand).getOrDefault(ModDataComponents.STAMPCOUNT, 0);
                if (!clickable) {
                    player.sendSystemMessage(Component.translatable("text.entropyscobblesona.stamp_not_clickable"));
                    return ItemInteractionResult.FAIL;
                }
                if (stampCount >= StampCardItem.maxStamps) {
                    player.sendSystemMessage(Component.translatable("text.entropyscobblesona.stamp_card_full"));
                    return ItemInteractionResult.FAIL;
                }
                player.getItemInHand(hand).set(ModDataComponents.STAMPCOUNT, stampCount + 1);
                level.setBlockAndUpdate(pos, state.setValue(CLICKABLE, false));
            }
            else {
                player.sendSystemMessage(Component.translatable("text.entropyscobblemon.no_stamp_card"));
            }
        }
        return ItemInteractionResult.SUCCESS;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(CLICKABLE);
    }
}
