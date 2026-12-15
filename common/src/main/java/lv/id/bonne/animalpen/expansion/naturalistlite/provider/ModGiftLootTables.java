package lv.id.bonne.animalpen.expansion.naturalistlite.provider;


import com.crispytwig.naturalist.Naturalist;
import com.crispytwig.naturalist.registry.NaturalistRegistry;
import java.util.function.BiConsumer;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProvider;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;


/**
 * Gift loot tables used by animal interactions. Shared by loader data generators.
 */
public class ModGiftLootTables
{
    public void generate(BiConsumer<ResourceKey<LootTable>, LootTable.Builder> consumer)
    {
        // Egg collection with bucket.
        single(consumer, "bucket/alligator_egg", NaturalistRegistry.ALLIGATOR_EGG.get(), ContextIntProviders.exactly(1));
        single(consumer, "bucket/tortoise_egg", NaturalistRegistry.TORTOISE_EGG.get(), ContextIntProviders.exactly(1));
        single(consumer, "bucket/duck_egg", NaturalistRegistry.DUCK_EGG.get(), ContextIntProviders.exactly(1));
        single(consumer, "bucket/ostrich_egg", NaturalistRegistry.OSTRICH_EGG.get(), ContextIntProviders.exactly(1));
        single(consumer, "bucket/snail_eggs", NaturalistRegistry.SNAIL_EGGS.get(), ContextIntProviders.exactly(1));

        // Periodic snail slime drop.
        single(consumer, "drop/snail_slime", Items.SLIME_BALL, ContextIntProviders.exactly(1));

        // Bear shearing.
        single(consumer, "shear/bear_fur", NaturalistRegistry.FUR.get(), ContextIntProviders.between(1, 3));
    }


    private static void single(BiConsumer<ResourceKey<LootTable>, LootTable.Builder> consumer,
        String path,
        ItemLike item,
        Holder<ContextIntProvider> rolls)
    {
        consumer.accept(
            ResourceKey.create(Registries.LOOT_TABLE,
                Identifier.fromNamespaceAndPath(Naturalist.MOD_ID, "animal_interactions/" + path)),
            LootTable.lootTable().withPool(LootPool.lootPool().
                setRolls(rolls).
                add(LootItem.lootTableItem(item))));
    }
}
