package lv.id.bonne.animalpen.expansion.naturalistlite.fabric;


import lv.id.bonne.animalpen.expansion.naturalistlite.NaturalistLiteExpansion;
import lv.id.bonne.animalpen.processing.function.wrapper.EntityFunctionEntry;
import lv.id.bonne.animalpen.registries.AnimalPenRegistry;
import net.fabricmc.api.ModInitializer;
import net.minecraft.core.Registry;


public final class NaturalistLiteExpansionFabric implements ModInitializer
{
    @Override
    public void onInitialize()
    {
        EntityFunctionEntry snailChangeColor = Registry.register(AnimalPenRegistry.ENTITY_FUNCTIONS,
            NaturalistLiteExpansion.resourceOf(NaturalistLiteExpansion.SNAIL_CHANGE_COLOR_NAME),
            NaturalistLiteExpansion.createSnailChangeColor());

        NaturalistLiteExpansion.init(() -> snailChangeColor);
    }
}
