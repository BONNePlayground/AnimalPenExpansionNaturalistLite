package lv.id.bonne.animalpen.expansion.naturalistlite.provider;


import com.crispytwig.naturalist.Naturalist;
import com.crispytwig.naturalist.registry.NaturalistEntityTypes;
import com.crispytwig.naturalist.registry.NaturalistRegistry;
import com.crispytwig.naturalist.registry.NaturalistSoundEvents;
import com.crispytwig.naturalist.tags.NaturalistItemTags;
import com.crispytwig.naturalist.world.entity.animal.snail.Snail;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

import lv.id.bonne.animalpen.data.provider.AnimalInteractionProvider;
import lv.id.bonne.animalpen.expansion.naturalistlite.NaturalistLiteExpansion;
import lv.id.bonne.animalpen.interaction.cooldown.CooldownEntry;
import lv.id.bonne.animalpen.interaction.function.FunctionKey;
import lv.id.bonne.animalpen.interaction.ingredient.ConsumerEntry;
import lv.id.bonne.animalpen.interaction.ingredient.CustomIngredient;
import lv.id.bonne.animalpen.interaction.loot.LootEntry;
import lv.id.bonne.animalpen.interaction.model.AnimalInteraction;
import lv.id.bonne.animalpen.interaction.model.AnimalInteractionBuilder;
import lv.id.bonne.animalpen.interaction.textentry.TextEntry;
import lv.id.bonne.animalpen.registries.AnimalPenFunctionRegistry;
import lv.id.bonne.animalpen.registries.AnimalPenTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.PackOutput;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;


/**
 * Animal Interaction Data Provider.
 * <p>
 * Interactions are written one file per interaction: {@code animal_interactions/<entity>/<interaction>.json}.
 * Attack drops follow Naturalist entity loot tables. Mobs without a loot table drop only experience.
 */
public class ModAnimalInteractionProvider extends AnimalInteractionProvider
{
    public ModAnimalInteractionProvider(PackOutput generator,
        CompletableFuture<HolderLookup.Provider> lookupProvider)
    {
        super(generator, lookupProvider);
    }


    /**
     * Overrides generateData instead of run, so Animal Pen keeps its JSON key ordering around it.
     */
    @Override
    public CompletableFuture<?> generateData(CachedOutput cache)
    {
        List<CompletableFuture<?>> futures = new ArrayList<>();

        this.generatePenMobs(cache, futures);
        this.generateAviaryMobs(cache, futures);
        this.generateAquariumMobs(cache, futures);

        return CompletableFuture.allOf(futures.toArray(CompletableFuture[]::new));
    }


// ---------------------------------------------------------------------
// Section: Containers
// ---------------------------------------------------------------------


    private void generatePenMobs(CachedOutput cache, List<CompletableFuture<?>> futures)
    {
        this.generateSnail(cache, futures);
        this.generateBear(cache, futures, NaturalistEntityTypes.BEAR.get(), NaturalistSoundEvents.BEAR_AMBIENT.get());
        this.generateBear(cache, futures, NaturalistEntityTypes.BLACK_BEAR.get(), NaturalistSoundEvents.BLACK_BEAR_AMBIENT.get());

        this.generateMob(cache, futures, NaturalistEntityTypes.SNAKE.get(),
            CustomIngredient.of(NaturalistItemTags.SNAKE_TEMPT_ITEMS),
            NaturalistSoundEvents.SNAKE_HISS.get(),
            PEN_ATTACK_TOOLS,
            CustomIngredient.of(NaturalistRegistry.TOOTH.get(), NaturalistRegistry.MORSEL.get()));

        this.generateMob(cache, futures, NaturalistEntityTypes.DEER.get(),
            CustomIngredient.of(Items.APPLE),
            NaturalistSoundEvents.DEER_AMBIENT.get(),
            PEN_ATTACK_TOOLS,
            CustomIngredient.of(Items.LEATHER,
                NaturalistRegistry.VENISON.get(),
                NaturalistRegistry.COOKED_VENISON.get(),
                NaturalistRegistry.ANTLER.get()));

        this.generateMob(cache, futures, NaturalistEntityTypes.CATERPILLAR.get(),
            CustomIngredient.of(ItemTags.FLOWERS),
            null,
            PEN_ATTACK_TOOLS,
            CustomIngredient.of(Items.BONE_MEAL));

        this.generateMob(cache, futures, NaturalistEntityTypes.RHINO.get(),
            null,
            NaturalistSoundEvents.RHINO_AMBIENT.get(),
            PEN_ATTACK_TOOLS,
            CustomIngredient.of(NaturalistRegistry.HIDE.get(), NaturalistRegistry.BUSHMEAT.get()));

        this.generateMob(cache, futures, NaturalistEntityTypes.LION.get(),
            null,
            NaturalistSoundEvents.LION_AMBIENT.get(),
            PEN_ATTACK_TOOLS,
            CustomIngredient.of(NaturalistRegistry.TOOTH.get(), NaturalistRegistry.FUR.get()));

        this.generateMob(cache, futures, NaturalistEntityTypes.ELEPHANT.get(),
            null,
            NaturalistSoundEvents.ELEPHANT_AMBIENT.get(),
            PEN_ATTACK_TOOLS,
            CustomIngredient.of(NaturalistRegistry.HIDE.get(), NaturalistRegistry.BUSHMEAT.get()));

        this.generateMob(cache, futures, NaturalistEntityTypes.ZEBRA.get(),
            CustomIngredient.of(Items.WHEAT,
                Items.SUGAR,
                Blocks.HAY_BLOCK.asItem(),
                Items.APPLE,
                Items.GOLDEN_CARROT,
                Items.GOLDEN_APPLE,
                Items.ENCHANTED_GOLDEN_APPLE),
            NaturalistSoundEvents.ZEBRA_AMBIENT.get(),
            PEN_ATTACK_TOOLS,
            CustomIngredient.of(Items.LEATHER,
                NaturalistRegistry.BUSHMEAT.get(),
                NaturalistRegistry.COOKED_BUSHMEAT.get()));

        this.generateMob(cache, futures, NaturalistEntityTypes.GIRAFFE.get(),
            CustomIngredient.of(NaturalistItemTags.GIRAFFE_FOOD_ITEMS),
            NaturalistSoundEvents.GIRAFFE_AMBIENT.get(),
            PEN_ATTACK_TOOLS,
            CustomIngredient.of(NaturalistRegistry.BUSHMEAT.get(),
                NaturalistRegistry.COOKED_BUSHMEAT.get(),
                Blocks.HAY_BLOCK.asItem()));

        this.generateMob(cache, futures, NaturalistEntityTypes.HIPPO.get(),
            CustomIngredient.of(Blocks.MELON),
            NaturalistSoundEvents.HIPPO_AMBIENT.get(),
            PEN_ATTACK_TOOLS,
            CustomIngredient.of(Items.MELON_SLICE));

        this.generateMob(cache, futures, NaturalistEntityTypes.BOAR.get(),
            CustomIngredient.of(NaturalistItemTags.BOAR_FOOD_ITEMS),
            NaturalistSoundEvents.BOAR_AMBIENT.get(),
            PEN_ATTACK_TOOLS,
            CustomIngredient.of(Items.PORKCHOP,
                Items.COOKED_PORKCHOP,
                NaturalistRegistry.FAT.get(),
                NaturalistRegistry.HIDE.get()));

        this.generateMob(cache, futures, NaturalistEntityTypes.ALLIGATOR.get(),
            CustomIngredient.of(NaturalistItemTags.ALLIGATOR_FOOD_ITEMS),
            NaturalistSoundEvents.GATOR_AMBIENT.get(),
            PEN_ATTACK_TOOLS,
            CustomIngredient.of(NaturalistRegistry.TOOTH.get()));
        this.generateEggs(cache, futures, NaturalistEntityTypes.ALLIGATOR.get(), "alligator_egg",
            NaturalistRegistry.ALLIGATOR_EGG.get(), null);

        // Lizard tail drops only when the tail falls off, not on death.
        this.generateMob(cache, futures, NaturalistEntityTypes.LIZARD.get(),
            CustomIngredient.of(NaturalistItemTags.LIZARD_TEMPT_ITEMS),
            NaturalistSoundEvents.LIZARD_AMBIENT.get(),
            PEN_ATTACK_TOOLS,
            CustomIngredient.of(Items.BONE_MEAL, NaturalistRegistry.MORSEL.get()));

        this.generateMob(cache, futures, NaturalistEntityTypes.TORTOISE.get(),
            CustomIngredient.of(NaturalistItemTags.TORTOISE_TEMPT_ITEMS),
            NaturalistSoundEvents.TORTOISE_AMBIENT.get(),
            PEN_ATTACK_TOOLS,
            CustomIngredient.of(Items.TURTLE_SCUTE));
        this.generateEggs(cache, futures, NaturalistEntityTypes.TORTOISE.get(), "tortoise_egg",
            NaturalistRegistry.TORTOISE_EGG.get(), null);

        this.generateMob(cache, futures, NaturalistEntityTypes.ANT.get(),
            CustomIngredient.of(Items.SUGAR),
            NaturalistSoundEvents.ANT_AMBIENT.get(),
            PEN_ATTACK_TOOLS,
            CustomIngredient.EMPTY);

        this.generateMob(cache, futures, NaturalistEntityTypes.CAPYBARA.get(),
            CustomIngredient.of(NaturalistItemTags.CAPYBARA_FOOD_ITEMS),
            NaturalistSoundEvents.CAPYBARA_AMBIENT.get(),
            PEN_ATTACK_TOOLS,
            CustomIngredient.of(NaturalistRegistry.BUSHMEAT.get(),
                NaturalistRegistry.COOKED_BUSHMEAT.get(),
                NaturalistRegistry.FUR.get()));

        // Crab and giant isopod fit in pens and aquariums.
        this.generateMob(cache, futures, NaturalistEntityTypes.CRAB.get(),
            CustomIngredient.of(NaturalistItemTags.CRAB_FOOD),
            NaturalistSoundEvents.CRAB_AMBIENT.get(),
            CustomIngredient.merge(PEN_ATTACK_TOOLS, AQUARIUM_ATTACK_TOOLS),
            CustomIngredient.of(NaturalistRegistry.CRAB_MEAT.get(),
                NaturalistRegistry.COOKED_CRAB_MEAT.get(),
                Items.NAUTILUS_SHELL));

        this.generateMob(cache, futures, NaturalistEntityTypes.GIANT_ISOPOD.get(),
            CustomIngredient.of(NaturalistItemTags.GIANT_ISOPOD_FOOD),
            null,
            CustomIngredient.merge(PEN_ATTACK_TOOLS, AQUARIUM_ATTACK_TOOLS),
            CustomIngredient.of(Items.BONE_MEAL));

        this.generateMob(cache, futures, NaturalistEntityTypes.HEDGEHOG.get(),
            CustomIngredient.of(NaturalistItemTags.HEDGEHOG_FOOD_ITEMS),
            NaturalistSoundEvents.HEDGEHOG_AMBIENT.get(),
            PEN_ATTACK_TOOLS,
            CustomIngredient.of(NaturalistRegistry.MORSEL.get()));

        this.generateMob(cache, futures, NaturalistEntityTypes.KOMODO_DRAGON.get(),
            CustomIngredient.of(NaturalistItemTags.KOMODO_DRAGON_FOOD_ITEMS),
            NaturalistSoundEvents.KOMODO_DRAGON_AMBIENT.get(),
            PEN_ATTACK_TOOLS,
            CustomIngredient.of(NaturalistRegistry.HIDE.get(),
                NaturalistRegistry.BUSHMEAT.get(),
                NaturalistRegistry.COOKED_BUSHMEAT.get()));

        this.generateMob(cache, futures, NaturalistEntityTypes.MAMMOTH.get(),
            CustomIngredient.of(Items.MELON_SLICE),
            NaturalistSoundEvents.MAMMOTH_AMBIENT.get(),
            PEN_ATTACK_TOOLS,
            CustomIngredient.of(NaturalistRegistry.FAT.get(),
                NaturalistRegistry.FUR.get(),
                NaturalistRegistry.MAMMOTH_MEAT.get(),
                NaturalistRegistry.COOKED_MAMMOTH_MEAT.get()));

        this.generateMob(cache, futures, NaturalistEntityTypes.MOLE.get(),
            CustomIngredient.of(Items.SPIDER_EYE),
            NaturalistSoundEvents.MOLE_AMBIENT.get(),
            PEN_ATTACK_TOOLS,
            CustomIngredient.of(Items.DIRT, NaturalistRegistry.FUR.get()));

        this.generateMob(cache, futures, NaturalistEntityTypes.OSTRICH.get(),
            CustomIngredient.of(NaturalistItemTags.OSTRICH_FOOD_ITEMS),
            NaturalistSoundEvents.OSTRICH_AMBIENT.get(),
            PEN_ATTACK_TOOLS,
            CustomIngredient.of(NaturalistRegistry.DRUMSTICK.get(),
                NaturalistRegistry.COOKED_DRUMSTICK.get(),
                Items.FEATHER));
        this.generateEggs(cache, futures, NaturalistEntityTypes.OSTRICH.get(), "ostrich_egg",
            NaturalistRegistry.OSTRICH_EGG.get(), null);

        this.generateMob(cache, futures, NaturalistEntityTypes.DESERT_SCORPION.get(),
            null,
            NaturalistSoundEvents.SCORPION_AMBIENT.get(),
            PEN_ATTACK_TOOLS,
            CustomIngredient.of(NaturalistRegistry.SCORPION_POISON_GLAND.get()));

        this.generateMob(cache, futures, NaturalistEntityTypes.JUNGLE_SCORPION.get(),
            null,
            NaturalistSoundEvents.SCORPION_AMBIENT.get(),
            PEN_ATTACK_TOOLS,
            CustomIngredient.of(NaturalistRegistry.SCORPION_POISON_GLAND.get()));

        this.generateMob(cache, futures, NaturalistEntityTypes.RAT.get(),
            CustomIngredient.of(NaturalistItemTags.RAT_FOOD),
            NaturalistSoundEvents.RAT_AMBIENT.get(),
            PEN_ATTACK_TOOLS,
            CustomIngredient.of(NaturalistRegistry.FUR.get(), NaturalistRegistry.MORSEL.get()));

        this.generateMob(cache, futures, NaturalistEntityTypes.TIGER.get(),
            CustomIngredient.of(NaturalistItemTags.TIGER_FOOD_ITEMS),
            NaturalistSoundEvents.TIGER_AMBIENT.get(),
            PEN_ATTACK_TOOLS,
            CustomIngredient.of(NaturalistRegistry.TOOTH.get(), NaturalistRegistry.FUR.get()));

        this.generateMob(cache, futures, NaturalistEntityTypes.TURKEY.get(),
            CustomIngredient.of(NaturalistItemTags.TURKEY_FOOD_ITEMS),
            NaturalistSoundEvents.TURKEY_AMBIENT.get(),
            PEN_ATTACK_TOOLS,
            CustomIngredient.of(Items.FEATHER,
                NaturalistRegistry.DRUMSTICK.get(),
                NaturalistRegistry.COOKED_DRUMSTICK.get()));
    }


    private void generateAviaryMobs(CachedOutput cache, List<CompletableFuture<?>> futures)
    {
        this.generateMob(cache, futures, NaturalistEntityTypes.BUTTERFLY.get(),
            CustomIngredient.of(ItemTags.FLOWERS),
            null,
            AVIARY_ATTACK_TOOLS,
            CustomIngredient.of(Items.BONE_MEAL));

        this.generateMob(cache, futures, NaturalistEntityTypes.FIREFLY.get(),
            null,
            null,
            AVIARY_ATTACK_TOOLS,
            CustomIngredient.of(NaturalistRegistry.GLOW_GOOP.get()));

        this.generateMob(cache, futures, NaturalistEntityTypes.BIRD.get(),
            CustomIngredient.of(NaturalistItemTags.BIRD_FOOD_ITEMS),
            NaturalistSoundEvents.BIRD_AMBIENT_BLUEJAY.get(),
            AVIARY_ATTACK_TOOLS,
            CustomIngredient.of(Items.FEATHER));

        this.generateMob(cache, futures, NaturalistEntityTypes.VULTURE.get(),
            CustomIngredient.of(Items.ROTTEN_FLESH),
            NaturalistSoundEvents.VULTURE_AMBIENT.get(),
            AVIARY_ATTACK_TOOLS,
            CustomIngredient.of(Items.FEATHER, Items.ROTTEN_FLESH, NaturalistRegistry.MORSEL.get()));

        // TODO: Summon area of effect
        // Froglass drops only when a frog kills the dragonfly.
        this.generateMob(cache, futures, NaturalistEntityTypes.DRAGONFLY.get(),
            null,
            null,
            AVIARY_ATTACK_TOOLS,
            CustomIngredient.EMPTY);

        // Duck fits in pens and aviaries.
        this.generateMob(cache, futures, NaturalistEntityTypes.DUCK.get(),
            CustomIngredient.of(NaturalistItemTags.DUCK_FOOD_ITEMS),
            NaturalistSoundEvents.DUCK_AMBIENT.get(),
            CustomIngredient.merge(PEN_ATTACK_TOOLS, AVIARY_ATTACK_TOOLS),
            CustomIngredient.of(Items.FEATHER, NaturalistRegistry.DUCK.get(), NaturalistRegistry.COOKED_DUCK.get()));
        this.generateEggs(cache, futures, NaturalistEntityTypes.DUCK.get(), "duck_egg",
            NaturalistRegistry.DUCK_EGG.get(), null);
    }


    private void generateAquariumMobs(CachedOutput cache, List<CompletableFuture<?>> futures)
    {
        this.generateFish(cache, futures, NaturalistEntityTypes.CATFISH.get(),
            NaturalistRegistry.CATFISH_BUCKET.get(),
            SoundEvents.SALMON_AMBIENT,
            CustomIngredient.of(NaturalistRegistry.CATFISH.get(), NaturalistRegistry.COOKED_CATFISH.get()));

        this.generateFish(cache, futures, NaturalistEntityTypes.BASS.get(),
            NaturalistRegistry.BASS_BUCKET.get(),
            SoundEvents.SALMON_AMBIENT,
            CustomIngredient.of(NaturalistRegistry.BASS.get(), NaturalistRegistry.COOKED_BASS.get()));

        this.generateFish(cache, futures, NaturalistEntityTypes.ANGLERFISH.get(),
            NaturalistRegistry.ANGLERFISH_BUCKET.get(),
            NaturalistSoundEvents.ANGLERFISH_SWIM.get(),
            CustomIngredient.of(Items.GLOWSTONE_DUST,
                NaturalistRegistry.ANGLERFISH.get(),
                NaturalistRegistry.COOKED_ANGLERFISH.get()));

        this.generateFish(cache, futures, NaturalistEntityTypes.RAY.get(),
            NaturalistRegistry.RAY_BUCKET.get(),
            NaturalistSoundEvents.RAY_SWIM.get(),
            CustomIngredient.of(NaturalistRegistry.CRAB_MEAT.get(), NaturalistRegistry.COOKED_CRAB_MEAT.get()));

        this.generateFish(cache, futures, NaturalistEntityTypes.BLOBFISH.get(),
            NaturalistRegistry.BLOBFISH_BUCKET.get(),
            NaturalistSoundEvents.BLOBFISH_SWIM.get(),
            CustomIngredient.of(NaturalistRegistry.BLOBFISH.get(), NaturalistRegistry.COOKED_BLOBFISH.get()));

        this.generateFish(cache, futures, NaturalistEntityTypes.PIRANHA.get(),
            NaturalistRegistry.PIRANHA_BUCKET.get(),
            NaturalistSoundEvents.PIRANHA_FLOP.get(),
            CustomIngredient.of(NaturalistRegistry.PIRANHA.get(),
                NaturalistRegistry.COOKED_PIRANHA.get(),
                Items.BONE_MEAL));

        this.generateFish(cache, futures, NaturalistEntityTypes.JELLYFISH.get(),
            NaturalistRegistry.JELLYFISH_BUCKET.get(),
            NaturalistSoundEvents.JELLYFISH_IDLE.get(),
            CustomIngredient.of(Items.SLIME_BALL));

        this.generateFish(cache, futures, NaturalistEntityTypes.STARFISH.get(),
            NaturalistRegistry.STARFISH_BUCKET.get(),
            null,
            CustomIngredient.EMPTY);

        this.generateMob(cache, futures, NaturalistEntityTypes.CLAM.get(),
            null,
            NaturalistSoundEvents.CLAM_AMBIENT.get(),
            AQUARIUM_ATTACK_TOOLS,
            CustomIngredient.of(NaturalistRegistry.CLAM_MEAT.get(), NaturalistRegistry.COOKED_CLAM_MEAT.get()));

        this.generateMob(cache, futures, NaturalistEntityTypes.GREAT_WHITE_SHARK.get(),
            CustomIngredient.of(NaturalistItemTags.GREAT_WHITE_SHARK_FOOD_ITEMS),
            NaturalistSoundEvents.GREAT_WHITE_SHARK_AMBIENT.get(),
            AQUARIUM_ATTACK_TOOLS,
            CustomIngredient.of(NaturalistRegistry.TOOTH.get()));

        this.generateMob(cache, futures, NaturalistEntityTypes.WHALE.get(),
            CustomIngredient.of(Items.COD,
                Items.COOKED_COD,
                Items.SALMON,
                Items.COOKED_SALMON,
                NaturalistRegistry.CRAB_MEAT.get(),
                NaturalistRegistry.COOKED_CRAB_MEAT.get()),
            NaturalistSoundEvents.WHALE_AMBIENT.get(),
            AQUARIUM_ATTACK_TOOLS,
            CustomIngredient.of(Items.COD, Items.SALMON, Items.TROPICAL_FISH, NaturalistRegistry.FAT.get()));
    }


// ---------------------------------------------------------------------
// Section: Mob generators
// ---------------------------------------------------------------------


    private void generateSnail(CachedOutput cache, List<CompletableFuture<?>> futures)
    {
        EntityType<?> snail = NaturalistEntityTypes.SNAIL.get();

        futures.add(this.generateInteractionsPerInteractionName(cache, snail, "feeding",
            this.generateFood(CustomIngredient.of(Items.BEETROOT)),
            Naturalist.MOD_ID));

        this.generateEggs(cache, futures, snail, "snail_eggs",
            NaturalistRegistry.SNAIL_EGGS.get(),
            NaturalistSoundEvents.SNAIL_AMBIENT.get());

        futures.add(this.generateInteractionsPerInteractionName(cache, snail, "slime",
            List.of(AnimalInteractionBuilder.create("slug_slime_drop").
                finishFunctions(FunctionKey.of(AnimalPenFunctionRegistry.DROP_LOOT.get(),
                    "loot_table",
                    Naturalist.MOD_ID + ":animal_interactions/drop/snail_slime")).
                cooldown(new CooldownEntry.Randomized(12000, 13200)).
                build()),
            Naturalist.MOD_ID));

        futures.add(this.generateInteractionsPerInteractionName(cache, snail, "dye",
            List.of(AnimalInteractionBuilder.create("dye").
                ingredient(CustomIngredient.of(Items.WHITE_DYE,
                    Items.ORANGE_DYE,
                    Items.MAGENTA_DYE,
                    Items.LIGHT_BLUE_DYE,
                    Items.YELLOW_DYE,
                    Items.LIME_DYE,
                    Items.PINK_DYE,
                    Items.GRAY_DYE,
                    Items.LIGHT_GRAY_DYE,
                    Items.CYAN_DYE,
                    Items.PURPLE_DYE,
                    Items.BLUE_DYE,
                    Items.BROWN_DYE,
                    Items.GREEN_DYE,
                    Items.RED_DYE,
                    Items.BLACK_DYE)).
                consume(new ConsumerEntry.Replace()).
                sound(SoundEvents.DYE_USE.getLocation()).
                ordering(ORDER_EXTRA).
                runFunctions(FunctionKey.of(NaturalistLiteExpansion.SNAIL_CHANGE_COLOR.get())).
                textLines(TextEntry.ready("display.animal_pen.color_ready",
                    CustomIngredient.of(this.generateSnailColors().stream()))).
                build()),
            Naturalist.MOD_ID));

        this.generateAttackAndAmbient(cache, futures, snail,
            NaturalistSoundEvents.SNAIL_AMBIENT.get(),
            PEN_ATTACK_TOOLS,
            CustomIngredient.of(NaturalistRegistry.SNAIL_SHELL.get(), Items.SLIME_BALL));
    }


    private void generateBear(CachedOutput cache,
        List<CompletableFuture<?>> futures,
        EntityType<?> bear,
        SoundEvent ambientSound)
    {
        futures.add(this.generateInteractionsPerInteractionName(cache, bear, "feeding",
            this.generateFood(CustomIngredient.of(NaturalistItemTags.BEAR_TEMPT_ITEMS)),
            Naturalist.MOD_ID));

        futures.add(this.generateInteractionsPerInteractionName(cache, bear, "shearing",
            List.of(AnimalInteractionBuilder.create("shearing").
                ingredient(CustomIngredient.merge(CustomIngredient.of(Items.SHEARS),
                    CustomIngredient.of(AnimalPenTags.COMMON_SHEARS))).
                lootEntry(LootEntry.of(ResourceLocation.fromNamespaceAndPath(Naturalist.MOD_ID,
                    "animal_interactions/shear/bear_fur"), 320, true)).
                consume(new ConsumerEntry.Damage(1)).
                cooldown(new CooldownEntry.Static(1200)).
                sound(SoundEvents.SHEEP_SHEAR.getLocation()).
                redstoneBit(2).
                ordering(ORDER_PRODUCE).
                runFunctions(FunctionKey.of(AnimalPenFunctionRegistry.MOB_SET_SHEARED.get(), null, true)).
                finishFunctions(FunctionKey.of(AnimalPenFunctionRegistry.MOB_SET_SHEARED.get(), null, false)).
                textLines(TextEntry.ready("display.animal_pen.full_ready",
                    CustomIngredient.of(NaturalistRegistry.FUR.get()))).
                textLines(TextEntry.cooldown("display.animal_pen.wool_cooldown",
                    CustomIngredient.of(NaturalistRegistry.FUR.get()))).
                build()),
            Naturalist.MOD_ID));

        this.generateAttackAndAmbient(cache, futures, bear,
            ambientSound,
            PEN_ATTACK_TOOLS,
            CustomIngredient.of(NaturalistRegistry.FUR.get()));
    }


    private void generateFish(CachedOutput cache,
        List<CompletableFuture<?>> futures,
        EntityType<?> entityType,
        Item bucket,
        SoundEvent ambientSound,
        CustomIngredient attackDrops)
    {
        futures.add(this.generateInteractionsPerInteractionName(cache, entityType, "bucket",
            List.of(this.generateBucketable(Items.WATER_BUCKET, bucket, 2)),
            Naturalist.MOD_ID));

        this.generateAttackAndAmbient(cache, futures, entityType,
            ambientSound,
            AQUARIUM_ATTACK_TOOLS,
            attackDrops);
    }


    /**
     * Egg collection with bucket. Loot tables come from the gift loot provider.
     */
    private void generateEggs(CachedOutput cache,
        List<CompletableFuture<?>> futures,
        EntityType<?> entityType,
        String lootTable,
        ItemLike egg,
        SoundEvent sound)
    {
        AnimalInteractionBuilder builder = AnimalInteractionBuilder.create("eggs").
            ingredient(CustomIngredient.of(Items.BUCKET)).
            lootEntry(LootEntry.of(ResourceLocation.fromNamespaceAndPath(Naturalist.MOD_ID, "animal_interactions/bucket/" + lootTable),
                320,
                true)).
            cooldown(new CooldownEntry.Linear(6000, -20, 200)).
            redstoneBit(2).
            ordering(ORDER_PRODUCE).
            textLines(TextEntry.ready("display.animal_pen.full_ready", CustomIngredient.of(egg.asItem()))).
            textLines(TextEntry.cooldown("display.animal_pen.egg_cooldown", CustomIngredient.of(egg.asItem())));

        if (sound != null)
        {
            builder.sound(sound.getLocation());
        }

        AnimalInteraction eggs = builder.build();

        futures.add(this.generateInteractionsPerInteractionName(cache, entityType, "eggs",
            List.of(eggs),
            Naturalist.MOD_ID));
    }


// ---------------------------------------------------------------------
// Section: Helpers
// ---------------------------------------------------------------------


    /**
     * Generates feeding (if food is given), attack and ambient (if sound is given) interaction files.
     */
    private void generateMob(CachedOutput cache,
        List<CompletableFuture<?>> futures,
        EntityType<?> entityType,
        CustomIngredient food,
        SoundEvent ambientSound,
        CustomIngredient attackTools,
        CustomIngredient attackDrops)
    {
        if (food != null)
        {
            futures.add(this.generateInteractionsPerInteractionName(cache, entityType, "feeding",
                this.generateFood(food),
                Naturalist.MOD_ID));
        }

        this.generateAttackAndAmbient(cache, futures, entityType, ambientSound, attackTools, attackDrops);
    }


    /**
     * Generates attack and ambient (if sound is given) interaction files.
     */
    private void generateAttackAndAmbient(CachedOutput cache,
        List<CompletableFuture<?>> futures,
        EntityType<?> entityType,
        SoundEvent ambientSound,
        CustomIngredient attackTools,
        CustomIngredient attackDrops)
    {
        futures.add(this.generateInteractionsPerInteractionName(cache, entityType, "attack",
            List.of(this.generateAttackTextDisplays(attackTools, attackDrops)),
            Naturalist.MOD_ID));

        if (ambientSound != null)
        {
            futures.add(this.generateInteractionsPerInteractionName(cache, entityType, "ambient",
                List.of(this.generateAmbientSound(ambientSound)),
                Naturalist.MOD_ID));
        }
    }


    /**
     * Snail items in every shell color, shown on the dye interaction line.
     */
    private List<ItemStack> generateSnailColors()
    {
        List<ItemStack> colors = new ArrayList<>();

        for (Snail.Color value : Snail.Color.values())
        {
            ItemStack instance = NaturalistRegistry.SNAIL.get().getDefaultInstance();
            CompoundTag colorTag = new CompoundTag();
            colorTag.putInt("Color", value.getId());
            instance.set(DataComponents.CUSTOM_DATA, CustomData.of(colorTag));
            colors.add(instance);
        }

        return colors;
    }
}
