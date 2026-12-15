package lv.id.bonne.animalpen.expansion.naturalistlite.fabric.provider;


import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;

import lv.id.bonne.animalpen.expansion.naturalistlite.provider.ModGiftLootTables;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.SimpleFabricLootTableSubProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;


/**
 * Writes gift loot tables used by animal interactions.
 */
public class FabricModGiftLootProvider extends SimpleFabricLootTableSubProvider
{
    public FabricModGiftLootProvider(FabricPackOutput output,
        CompletableFuture<HolderLookup.Provider> registryLookup)
    {
        super(output, registryLookup, LootContextParamSets.GIFT);
    }


    @Override
    public void generate(BiConsumer<ResourceKey<LootTable>, LootTable.Builder> consumer)
    {
        new ModGiftLootTables().generate(consumer);
    }


    @Override
    public void run()
    {
        // Tables are written through generate.
    }
}
