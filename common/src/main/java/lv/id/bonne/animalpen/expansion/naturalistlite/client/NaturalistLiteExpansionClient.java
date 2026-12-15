package lv.id.bonne.animalpen.expansion.naturalistlite.client;


import com.crispytwig.naturalist.registry.NaturalistEntityTypes;
import com.crispytwig.naturalist.world.entity.animal.bird.Bird;
import com.crispytwig.naturalist.world.entity.animal.butterfly.Butterfly;
import com.crispytwig.naturalist.world.entity.animal.clam.Clam;
import com.crispytwig.naturalist.world.entity.animal.crab.Crab;
import com.crispytwig.naturalist.world.entity.animal.dragonfly.Dragonfly;
import com.crispytwig.naturalist.world.entity.animal.duck.Duck;
import com.crispytwig.naturalist.world.entity.animal.firefly.Firefly;
import com.crispytwig.naturalist.world.entity.animal.fish.Anglerfish;
import com.crispytwig.naturalist.world.entity.animal.fish.Bass;
import com.crispytwig.naturalist.world.entity.animal.fish.Blobfish;
import com.crispytwig.naturalist.world.entity.animal.fish.Catfish;
import com.crispytwig.naturalist.world.entity.animal.fish.Piranha;
import com.crispytwig.naturalist.world.entity.animal.fish.Ray;
import com.crispytwig.naturalist.world.entity.animal.giantisopod.GiantIsopod;
import com.crispytwig.naturalist.world.entity.animal.greatwhiteshark.GreatWhiteShark;
import com.crispytwig.naturalist.world.entity.animal.jellyfish.Jellyfish;
import com.crispytwig.naturalist.world.entity.animal.starfish.Starfish;
import com.crispytwig.naturalist.world.entity.animal.vulture.Vulture;
import com.crispytwig.naturalist.world.entity.animal.whale.Whale;

import lv.id.bonne.animalpen.registries.AnimalPenMobAnimationsRegistry;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.Pose;


/**
 * Client setup: keeps Naturalist flying and swimming animations running for mobs displayed in
 * aviaries and aquariums. Must run after Naturalist entity types are registered.
 */
public class NaturalistLiteExpansionClient
{
    public static void init()
    {
        // Aviary animations
        AnimalPenMobAnimationsRegistry.AVIARY_ANIMATIONS.put(NaturalistEntityTypes.BUTTERFLY.get(),
            mob -> { if (mob instanceof Butterfly animal) animal.flyAnimationState.animateWhen(true, 0); });
        AnimalPenMobAnimationsRegistry.AVIARY_ANIMATIONS.put(NaturalistEntityTypes.FIREFLY.get(),
            mob -> { if (mob instanceof Firefly animal) animal.flyAnimationState.animateWhen(true, 0); });
        AnimalPenMobAnimationsRegistry.AVIARY_ANIMATIONS.put(NaturalistEntityTypes.VULTURE.get(),
            mob -> { if (mob instanceof Vulture animal) animal.flyAnimationState.animateWhen(true, 0); });
        AnimalPenMobAnimationsRegistry.AVIARY_ANIMATIONS.put(NaturalistEntityTypes.DRAGONFLY.get(),
            mob -> { if (mob instanceof Dragonfly animal) animal.flyAnimationState.animateWhen(true, 0); });
        AnimalPenMobAnimationsRegistry.AVIARY_ANIMATIONS.put(NaturalistEntityTypes.DUCK.get(),
            mob ->
            {
                if (mob instanceof Duck animal)
                {
                    animal.setOnGround(true);
                    animal.flapAnimationState.stop();
                    animal.idleAnimationState.animateWhen(true, animal.tickCount);
                }
            });
        AnimalPenMobAnimationsRegistry.AVIARY_OFFSETS.put(NaturalistEntityTypes.DUCK.get(), -4f / 16f);
        AnimalPenMobAnimationsRegistry.AVIARY_ANIMATIONS.put(NaturalistEntityTypes.BIRD.get(),
            mob -> { if (mob instanceof Bird animal) animal.flyAnimationState.animateWhen(true, 0); });

        // Aquarium animations
        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(NaturalistEntityTypes.CATFISH.get(),
            mob -> { if (mob instanceof Catfish fish) fish.swimAnimationState.animateWhen(true, 0); });
        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(NaturalistEntityTypes.BASS.get(),
            mob -> { if (mob instanceof Bass fish) fish.swimAnimationState.animateWhen(true, 0); });
        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(NaturalistEntityTypes.ANGLERFISH.get(),
            mob -> { if (mob instanceof Anglerfish fish) fish.swimAnimationState.animateWhen(true, 0); });
        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(NaturalistEntityTypes.RAY.get(),
            mob -> { if (mob instanceof Ray fish) fish.swimAnimationState.animateWhen(true, 0); });
        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(NaturalistEntityTypes.BLOBFISH.get(),
            mob -> { if (mob instanceof Blobfish fish) fish.swimAnimationState.animateWhen(true, 0); });
        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(NaturalistEntityTypes.PIRANHA.get(),
            mob -> { if (mob instanceof Piranha fish) fish.swimAnimationState.animateWhen(true, 0); });

        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(NaturalistEntityTypes.CLAM.get(),
            mob ->
            {
                if (mob instanceof Clam animal)
                {
                    NaturalistLiteExpansionClient.standOnAquariumFloor(animal);
                    animal.idleOpenAnimationState.animateWhen(true, animal.tickCount);
                }
            });
        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(NaturalistEntityTypes.CRAB.get(),
            mob ->
            {
                if (mob instanceof Crab animal)
                {
                    NaturalistLiteExpansionClient.standOnAquariumFloor(animal);
                    animal.walkAnimationState.stop();
                    animal.idleAnimationState.animateWhen(true, animal.tickCount);
                }
            });
        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(NaturalistEntityTypes.GIANT_ISOPOD.get(),
            mob ->
            {
                if (mob instanceof GiantIsopod animal)
                {
                    NaturalistLiteExpansionClient.standOnAquariumFloor(animal);
                    animal.swimAnimationState.stop();
                    animal.walkAnimationState.stop();
                    animal.idleAnimationState.animateWhen(true, animal.tickCount);
                }
            });
        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(NaturalistEntityTypes.STARFISH.get(),
            mob ->
            {
                if (mob instanceof Starfish animal)
                {
                    NaturalistLiteExpansionClient.standOnAquariumFloor(animal);
                    animal.idleAnimationState.animateWhen(true, animal.tickCount);
                }
            });

        AnimalPenMobAnimationsRegistry.AQUARIUM_OFFSETS.put(NaturalistEntityTypes.CLAM.get(), -8f / 16f);
        AnimalPenMobAnimationsRegistry.AQUARIUM_OFFSETS.put(NaturalistEntityTypes.CRAB.get(), -8f / 16f);
        AnimalPenMobAnimationsRegistry.AQUARIUM_OFFSETS.put(NaturalistEntityTypes.GIANT_ISOPOD.get(), -8f / 16f);
        AnimalPenMobAnimationsRegistry.AQUARIUM_OFFSETS.put(NaturalistEntityTypes.STARFISH.get(), -8f / 16f);

        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(NaturalistEntityTypes.GREAT_WHITE_SHARK.get(),
            mob -> { if (mob instanceof GreatWhiteShark fish) fish.swimAnimationState.animateWhen(true, 0); });
        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(NaturalistEntityTypes.JELLYFISH.get(),
            mob -> { if (mob instanceof Jellyfish fish) fish.swimAnimationState.animateWhen(true, 0); });
        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(NaturalistEntityTypes.WHALE.get(),
            mob -> { if (mob instanceof Whale fish) fish.swimAnimationState.animateWhen(true, 0); });
    }


    /**
     * The aquarium renderer poses every mob as swimming. Floor dwellers stand instead.
     */
    private static void standOnAquariumFloor(Mob mob)
    {
        mob.setPose(Pose.STANDING);
        mob.setSwimming(false);
        mob.setOnGround(true);
    }
}
