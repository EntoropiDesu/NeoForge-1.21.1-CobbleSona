package net.entropy.cobblesona.datagen;

import net.entropy.cobblesona.CobbleSona;
import net.entropy.cobblesona.block.ModBlocks;
import net.entropy.cobblesona.item.ModItems;
import net.minecraft.data.PackOutput;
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
    }
}
