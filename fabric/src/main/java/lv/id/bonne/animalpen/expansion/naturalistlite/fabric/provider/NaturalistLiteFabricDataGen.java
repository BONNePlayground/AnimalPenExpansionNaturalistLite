package lv.id.bonne.animalpen.expansion.naturalistlite.fabric.provider;


import lv.id.bonne.animalpen.expansion.naturalistlite.provider.ModAnimalInteractionProvider;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;


/**
 * Fabric data generation entrypoint. Run with {@code gradlew :fabric:runDatagen}.
 * Output is used by both Fabric and Forge builds.
 */
public class NaturalistLiteFabricDataGen implements DataGeneratorEntrypoint
{
    @Override
    public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator)
    {
        FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();

        pack.addProvider(ModAnimalInteractionProvider::new);
        pack.addProvider(FabricModEntityTypeTagProvider::new);
        pack.addProvider(FabricModGiftLootProvider::new);

        NaturalistLiteFabricDataGen.exitWhenFinished();
    }


    /**
     * Data generation finishes on the main thread, but some mod leaves a non-daemon thread running,
     * so the JVM (and the Gradle run task) never exits. This waits for the main thread to finish and then
     * stops the JVM.
     */
    private static void exitWhenFinished()
    {
        Thread mainThread = Thread.currentThread();

        Thread watcher = new Thread(() -> {
            try
            {
                mainThread.join();
            }
            catch (InterruptedException e)
            {
                Thread.currentThread().interrupt();
                return;
            }

            System.exit(0);
        }, "Datagen exit watcher");

        watcher.setDaemon(true);
        watcher.start();
    }
}
