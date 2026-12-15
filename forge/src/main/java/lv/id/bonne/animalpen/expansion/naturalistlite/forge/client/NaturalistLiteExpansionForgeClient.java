package lv.id.bonne.animalpen.expansion.naturalistlite.forge.client;


import lv.id.bonne.animalpen.expansion.naturalistlite.NaturalistLiteExpansion;
import lv.id.bonne.animalpen.expansion.naturalistlite.client.NaturalistLiteExpansionClient;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;


@Mod.EventBusSubscriber(modid = NaturalistLiteExpansion.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class NaturalistLiteExpansionForgeClient
{
    @SubscribeEvent
    public static void init(FMLClientSetupEvent event)
    {
        NaturalistLiteExpansionClient.init();
    }
}
