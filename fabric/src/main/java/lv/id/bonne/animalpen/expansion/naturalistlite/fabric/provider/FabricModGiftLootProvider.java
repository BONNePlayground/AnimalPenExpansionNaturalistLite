package lv.id.bonne.animalpen.expansion.naturalistlite.fabric.provider;


import java.util.function.BiConsumer;

import lv.id.bonne.animalpen.expansion.naturalistlite.provider.ModGiftLootTables;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.SimpleFabricLootTableProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;


/**
 * Writes gift loot tables used by animal interactions.
 */
public class FabricModGiftLootProvider extends SimpleFabricLootTableProvider
{
    public FabricModGiftLootProvider(FabricDataOutput output)
    {
        super(output, LootContextParamSets.GIFT);
    }


    @Override
    public void generate(BiConsumer<ResourceLocation, LootTable.Builder> consumer)
    {
        new ModGiftLootTables().generate(consumer);
    }
}
