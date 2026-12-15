package lv.id.bonne.animalpen.expansion.naturalistlite.provider;


import com.crispytwig.naturalist.Naturalist;
import com.crispytwig.naturalist.registry.NaturalistRegistry;
import java.util.function.BiConsumer;

import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.NumberProvider;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;


/**
 * Gift loot tables used by animal interactions. Shared by loader data generators.
 */
public class ModGiftLootTables implements LootTableSubProvider
{
    @Override
    public void generate(BiConsumer<ResourceKey<LootTable>, LootTable.Builder> consumer)
    {
        // Egg collection with bucket.
        single(consumer, "bucket/alligator_egg", NaturalistRegistry.ALLIGATOR_EGG.get(), ConstantValue.exactly(1));
        single(consumer, "bucket/tortoise_egg", NaturalistRegistry.TORTOISE_EGG.get(), ConstantValue.exactly(1));
        single(consumer, "bucket/duck_egg", NaturalistRegistry.DUCK_EGG.get(), ConstantValue.exactly(1));
        single(consumer, "bucket/ostrich_egg", NaturalistRegistry.OSTRICH_EGG.get(), ConstantValue.exactly(1));
        single(consumer, "bucket/snail_eggs", NaturalistRegistry.SNAIL_EGGS.get(), ConstantValue.exactly(1));

        // Periodic snail slime drop.
        single(consumer, "drop/snail_slime", Items.SLIME_BALL, ConstantValue.exactly(1));

        // Bear shearing.
        single(consumer, "shear/bear_fur", NaturalistRegistry.FUR.get(), UniformGenerator.between(1, 3));
    }


    private static void single(BiConsumer<ResourceKey<LootTable>, LootTable.Builder> consumer,
        String path,
        ItemLike item,
        NumberProvider rolls)
    {
        consumer.accept(
            ResourceKey.create(Registries.LOOT_TABLE,
                ResourceLocation.fromNamespaceAndPath(Naturalist.MOD_ID, "animal_interactions/" + path)),
            LootTable.lootTable().withPool(LootPool.lootPool().
                setRolls(rolls).
                add(LootItem.lootTableItem(item))));
    }
}
