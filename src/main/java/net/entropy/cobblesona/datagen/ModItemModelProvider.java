package net.entropy.cobblesona.datagen;

import net.entropy.cobblesona.CobbleSona;
import net.entropy.cobblesona.block.ModBlocks;
import net.entropy.cobblesona.item.ModItems;
import net.entropy.cobblesona.item.custom.StampCardItem;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelBuilder;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, CobbleSona.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        basicItem(ModItems.COGNITIVE_FABRIC.get());
        basicItem(ModItems.KNIGHT_MASK.get());
        basicItem(ModItems.MASQUERADE_MASK.get());
        basicItem(ModItems.TENGU_MASK.get());
        basicItem(ModItems.META_NAVIGATOR.get());
        basicItem(ModItems.PANCAKES.get());
        basicItem(ModItems.WHITE_VELVET_FABRIC.get());
        basicItem(ModBlocks.SLOTH_DOOR.asItem());
        stampCard();
    }

    private void stampCard() {
        ItemModelBuilder card = withExistingParent("stamp_card", mcLoc("item/generated"))
                .texture("layer0", modLoc("item/stamp_card_0"));

        // Ascending order is required: the last matching override wins.
        int last = StampCardItem.TEXTURE_COUNT - 1;
        for (int stage = 1; stage <= last; stage++) {
            card.override()
                    .predicate(StampCardItem.STAGE_PROPERTY, (float) stage / last)
                    .model(basicItem(modLoc("stamp_card_" + stage)))
                    .end();
        }
    }
}
