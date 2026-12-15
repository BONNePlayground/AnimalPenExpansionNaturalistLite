package lv.id.bonne.animalpen.expansion.naturalistlite.provider;


import com.starfish_studios.naturalist.Naturalist;
import com.starfish_studios.naturalist.registry.NaturalistItems;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;


/**
 * Gift loot tables used by animal interactions. Shared by loader data generators.
 */
public class ModGiftLootTables implements Consumer<BiConsumer<ResourceLocation, LootTable.Builder>>
{
    @Override
    public void accept(BiConsumer<ResourceLocation, LootTable.Builder> consumer)
    {
        // Bear shearing.
        consumer.accept(
            new ResourceLocation(Naturalist.MOD_ID, "animal_interactions/shear/bear_fur"),
            LootTable.lootTable().withPool(LootPool.lootPool().
                setRolls(UniformGenerator.between(1, 3)).
                add(LootItem.lootTableItem(NaturalistItems.BEAR_FUR.get())))
        );
    }
}
