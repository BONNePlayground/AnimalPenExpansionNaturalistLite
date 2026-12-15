package lv.id.bonne.animalpen.expansion.naturalistlite.provider;


import com.starfish_studios.naturalist.Naturalist;
import com.starfish_studios.naturalist.registry.NaturalistItems;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

import net.minecraft.loot.LootPool;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.provider.number.UniformLootNumberProvider;
import net.minecraft.util.Identifier;


/**
 * Gift loot tables used by animal interactions. Shared by loader data generators.
 */
public class ModGiftLootTables implements Consumer<BiConsumer<Identifier, LootTable.Builder>>
{
    @Override
    public void accept(BiConsumer<Identifier, LootTable.Builder> consumer)
    {
        // Bear shearing.
        consumer.accept(
            new Identifier(Naturalist.MOD_ID, "animal_interactions/shear/bear_fur"),
            LootTable.builder().pool(LootPool.builder().
                rolls(UniformLootNumberProvider.create(1, 3)).
                with(ItemEntry.builder(NaturalistItems.BEAR_FUR.get())))
        );
    }
}
