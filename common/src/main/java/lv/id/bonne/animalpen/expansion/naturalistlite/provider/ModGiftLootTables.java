package lv.id.bonne.animalpen.expansion.naturalistlite.provider;


import com.starfish_studios.naturalist.Naturalist;
import com.starfish_studios.naturalist.registry.NaturalistRegistry;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;


/**
 * Gift loot tables used by animal interactions. Shared by loader data generators.
 */
public class ModGiftLootTables implements Consumer<BiConsumer<ResourceLocation, LootTable.Builder>>
{
    @Override
    public void accept(BiConsumer<ResourceLocation, LootTable.Builder> consumer)
    {
        consumer.accept(
            ResourceLocation.tryBuild(Naturalist.MOD_ID, "animal_interactions/bucket/alligator_egg"),
            LootTable.lootTable().withPool(LootPool.lootPool().
                setRolls(ConstantValue.exactly(1)).
                add(LootItem.lootTableItem(NaturalistRegistry.ALLIGATOR_EGG.get())))
        );

        consumer.accept(
            ResourceLocation.tryBuild(Naturalist.MOD_ID, "animal_interactions/bucket/tortoise_egg"),
            LootTable.lootTable().withPool(LootPool.lootPool().
                setRolls(ConstantValue.exactly(1)).
                add(LootItem.lootTableItem(NaturalistRegistry.TORTOISE_EGG.get().asItem())))
        );

        consumer.accept(
            ResourceLocation.tryBuild(Naturalist.MOD_ID, "animal_interactions/bucket/duck_egg"),
            LootTable.lootTable().withPool(LootPool.lootPool().
                setRolls(ConstantValue.exactly(1)).
                add(LootItem.lootTableItem(NaturalistRegistry.DUCK_EGG.get())))
        );

        // Bear shearing.
        consumer.accept(
            ResourceLocation.tryBuild(Naturalist.MOD_ID, "animal_interactions/shear/bear_fur"),
            LootTable.lootTable().withPool(LootPool.lootPool().
                setRolls(UniformGenerator.between(1, 3)).
                add(LootItem.lootTableItem(NaturalistRegistry.BEAR_FUR.get())))
        );
    }
}