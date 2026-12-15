package lv.id.bonne.animalpen.expansion.naturalistlite.neoforge;


import lv.id.bonne.animalpen.expansion.naturalistlite.NaturalistLiteExpansion;
import lv.id.bonne.animalpen.processing.function.wrapper.EntityFunctionEntry;
import lv.id.bonne.animalpen.registries.AnimalPenRegistry;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredRegister;


@Mod(NaturalistLiteExpansion.MOD_ID)
public final class NaturalistLiteExpansionNeoForge
{
    public NaturalistLiteExpansionNeoForge(IEventBus modBus)
    {
        NaturalistLiteExpansion.init(ENTITY_FUNCTIONS.register(NaturalistLiteExpansion.SNAIL_CHANGE_COLOR_NAME,
            NaturalistLiteExpansion::createSnailChangeColor));

        ENTITY_FUNCTIONS.register(modBus);
    }


    private static final DeferredRegister<EntityFunctionEntry> ENTITY_FUNCTIONS =
        DeferredRegister.create(AnimalPenRegistry.ENTITY_FUNCTIONS_REGISTRY_KEY, NaturalistLiteExpansion.MOD_ID);
}
