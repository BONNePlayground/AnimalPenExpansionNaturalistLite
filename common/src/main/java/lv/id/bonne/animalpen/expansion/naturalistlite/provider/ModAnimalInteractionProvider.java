package lv.id.bonne.animalpen.expansion.naturalistlite.provider;


import com.starfish_studios.naturalist.Naturalist;
import com.starfish_studios.naturalist.registry.NaturalistEntityTypes;
import com.starfish_studios.naturalist.registry.NaturalistRegistry;
import com.starfish_studios.naturalist.registry.NaturalistSoundEvents;
import com.starfish_studios.naturalist.registry.NaturalistTags;
import java.io.IOException;
import java.util.List;

import lv.id.bonne.animalpen.data.provider.AnimalInteractionProvider;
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
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataGenerator;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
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
    public ModAnimalInteractionProvider(DataGenerator generator)
    {
        super(generator);
    }


    /**
     * Overrides generateData instead of run, so Animal Pen keeps its JSON key ordering around it.
     */
    @Override
    public void generateData(CachedOutput cache) throws IOException
    {
        // Animal pen
        this.generateSnail(cache);
        this.generateBear(cache);

        this.generateMob(cache, NaturalistEntityTypes.SNAKE.get(),
            CustomIngredient.of(NaturalistTags.ItemTags.SNAKE_TEMPT_ITEMS),
            NaturalistSoundEvents.SNAKE_HISS.get(),
            PEN_ATTACK_TOOLS,
            CustomIngredient.EMPTY);
        this.generateMob(cache, NaturalistEntityTypes.CORAL_SNAKE.get(),
            CustomIngredient.of(NaturalistTags.ItemTags.SNAKE_TEMPT_ITEMS),
            NaturalistSoundEvents.SNAKE_HISS.get(),
            PEN_ATTACK_TOOLS,
            CustomIngredient.EMPTY);
        this.generateMob(cache, NaturalistEntityTypes.RATTLESNAKE.get(),
            CustomIngredient.of(NaturalistTags.ItemTags.SNAKE_TEMPT_ITEMS),
            NaturalistSoundEvents.SNAKE_RATTLE.get(),
            PEN_ATTACK_TOOLS,
            CustomIngredient.EMPTY);

        this.generateMob(cache, NaturalistEntityTypes.DEER.get(),
            CustomIngredient.of(Items.APPLE),
            NaturalistSoundEvents.DEER_AMBIENT.get(),
            PEN_ATTACK_TOOLS,
            CustomIngredient.of(NaturalistRegistry.VENISON.get(),
                NaturalistRegistry.COOKED_VENISON.get(),
                NaturalistRegistry.ANTLER.get()));

        this.generateMob(cache, NaturalistEntityTypes.CATERPILLAR.get(),
            CustomIngredient.of(ItemTags.FLOWERS),
            null,
            PEN_ATTACK_TOOLS,
            CustomIngredient.EMPTY);

        this.generateMob(cache, NaturalistEntityTypes.RHINO.get(),
            null,
            NaturalistSoundEvents.RHINO_AMBIENT.get(),
            PEN_ATTACK_TOOLS,
            CustomIngredient.of(Items.LEATHER));

        this.generateMob(cache, NaturalistEntityTypes.LION.get(),
            null,
            NaturalistSoundEvents.LION_AMBIENT.get(),
            PEN_ATTACK_TOOLS,
            CustomIngredient.EMPTY);

        this.generateMob(cache, NaturalistEntityTypes.ELEPHANT.get(),
            null,
            NaturalistSoundEvents.ELEPHANT_AMBIENT.get(),
            PEN_ATTACK_TOOLS,
            CustomIngredient.of(Items.LEATHER));

        this.generateMob(cache, NaturalistEntityTypes.ZEBRA.get(),
            CustomIngredient.of(Items.WHEAT,
                Items.SUGAR,
                Blocks.HAY_BLOCK.asItem(),
                Items.APPLE,
                Items.GOLDEN_CARROT,
                Items.GOLDEN_APPLE,
                Items.ENCHANTED_GOLDEN_APPLE),
            NaturalistSoundEvents.ZEBRA_AMBIENT.get(),
            PEN_ATTACK_TOOLS,
            CustomIngredient.EMPTY);

        this.generateMob(cache, NaturalistEntityTypes.GIRAFFE.get(),
            CustomIngredient.of(NaturalistTags.ItemTags.GIRAFFE_FOOD_ITEMS),
            NaturalistSoundEvents.GIRAFFE_AMBIENT.get(),
            PEN_ATTACK_TOOLS,
            CustomIngredient.EMPTY);

        this.generateMob(cache, NaturalistEntityTypes.HIPPO.get(),
            CustomIngredient.of(Blocks.MELON),
            NaturalistSoundEvents.HIPPO_AMBIENT.get(),
            PEN_ATTACK_TOOLS,
            CustomIngredient.EMPTY);

        this.generateMob(cache, NaturalistEntityTypes.BOAR.get(),
            CustomIngredient.of(NaturalistTags.ItemTags.BOAR_FOOD_ITEMS),
            SoundEvents.PIG_AMBIENT,
            PEN_ATTACK_TOOLS,
            CustomIngredient.of(Items.LEATHER, Items.PORKCHOP, Items.COOKED_PORKCHOP));

        this.generateMob(cache, NaturalistEntityTypes.ALLIGATOR.get(),
            CustomIngredient.of(NaturalistTags.ItemTags.ALLIGATOR_FOOD_ITEMS),
            NaturalistSoundEvents.GATOR_AMBIENT.get(),
            PEN_ATTACK_TOOLS,
            CustomIngredient.of(NaturalistRegistry.REPTILE_HIDE.get()));
        this.generateEggs(cache, NaturalistEntityTypes.ALLIGATOR.get(), "alligator_egg",
            NaturalistRegistry.ALLIGATOR_EGG.get());

        // Lizard tail drops only when the tail falls off, not on death.
        this.generateMob(cache, NaturalistEntityTypes.LIZARD.get(),
            CustomIngredient.of(NaturalistTags.ItemTags.LIZARD_TEMPT_ITEMS),
            SoundEvents.SLIME_SQUISH,
            PEN_ATTACK_TOOLS,
            CustomIngredient.EMPTY);

        this.generateMob(cache, NaturalistEntityTypes.TORTOISE.get(),
            CustomIngredient.of(NaturalistTags.ItemTags.TORTOISE_TEMPT_ITEMS),
            null,
            PEN_ATTACK_TOOLS,
            CustomIngredient.EMPTY);
        this.generateEggs(cache, NaturalistEntityTypes.TORTOISE.get(), "tortoise_egg",
            NaturalistRegistry.TORTOISE_EGG.get());

        // Aviary
        this.generateMob(cache, NaturalistEntityTypes.BUTTERFLY.get(),
            CustomIngredient.of(ItemTags.FLOWERS),
            null,
            AVIARY_ATTACK_TOOLS,
            CustomIngredient.EMPTY);

        this.generateMob(cache, NaturalistEntityTypes.FIREFLY.get(),
            null,
            null,
            AVIARY_ATTACK_TOOLS,
            CustomIngredient.of(NaturalistRegistry.GLOW_GOOP.get()));

        this.generateMob(cache, NaturalistEntityTypes.BLUEJAY.get(),
            CustomIngredient.of(NaturalistTags.ItemTags.BIRD_FOOD_ITEMS),
            NaturalistSoundEvents.BIRD_AMBIENT_BLUEJAY.get(),
            AVIARY_ATTACK_TOOLS,
            CustomIngredient.of(Items.FEATHER));

        this.generateMob(cache, NaturalistEntityTypes.CANARY.get(),
            CustomIngredient.of(NaturalistTags.ItemTags.BIRD_FOOD_ITEMS),
            NaturalistSoundEvents.BIRD_AMBIENT_CANARY.get(),
            AVIARY_ATTACK_TOOLS,
            CustomIngredient.of(Items.FEATHER));

        this.generateMob(cache, NaturalistEntityTypes.CARDINAL.get(),
            CustomIngredient.of(NaturalistTags.ItemTags.BIRD_FOOD_ITEMS),
            NaturalistSoundEvents.BIRD_AMBIENT_CARDINAL.get(),
            AVIARY_ATTACK_TOOLS,
            CustomIngredient.of(Items.FEATHER));

        this.generateMob(cache, NaturalistEntityTypes.ROBIN.get(),
            CustomIngredient.of(NaturalistTags.ItemTags.BIRD_FOOD_ITEMS),
            NaturalistSoundEvents.BIRD_AMBIENT_ROBIN.get(),
            AVIARY_ATTACK_TOOLS,
            CustomIngredient.of(Items.FEATHER));

        this.generateMob(cache, NaturalistEntityTypes.VULTURE.get(),
            CustomIngredient.of(Items.ROTTEN_FLESH),
            NaturalistSoundEvents.VULTURE_AMBIENT.get(),
            AVIARY_ATTACK_TOOLS,
            CustomIngredient.of(Items.FEATHER));

        // TODO: Summon area of effect
        // Froglass drops only when a frog kills the dragonfly.
        this.generateMob(cache, NaturalistEntityTypes.DRAGONFLY.get(),
            null,
            null,
            AVIARY_ATTACK_TOOLS,
            CustomIngredient.EMPTY);

        this.generateMob(cache, NaturalistEntityTypes.DUCK.get(),
            CustomIngredient.of(NaturalistTags.ItemTags.DUCK_FOOD_ITEMS),
            NaturalistSoundEvents.DUCK_AMBIENT.get(),
            AVIARY_ATTACK_TOOLS,
            CustomIngredient.of(Items.FEATHER, NaturalistRegistry.DUCK.get(), NaturalistRegistry.COOKED_DUCK.get()));
        this.generateEggs(cache, NaturalistEntityTypes.DUCK.get(), "duck_egg",
            NaturalistRegistry.DUCK_EGG.get());

        // Aquarium
        this.generateFish(cache, NaturalistEntityTypes.CATFISH.get(),
            NaturalistRegistry.CATFISH_BUCKET.get(),
            CustomIngredient.of(NaturalistRegistry.CATFISH.get(), NaturalistRegistry.COOKED_CATFISH.get()));

        this.generateFish(cache, NaturalistEntityTypes.BASS.get(),
            NaturalistRegistry.BASS_BUCKET.get(),
            CustomIngredient.of(NaturalistRegistry.BASS.get(), NaturalistRegistry.COOKED_BASS.get()));
    }


// ---------------------------------------------------------------------
// Section: Mob generators
// ---------------------------------------------------------------------


    private void generateSnail(CachedOutput cache) throws IOException
    {
        EntityType<?> snail = NaturalistEntityTypes.SNAIL.get();

        this.generateInteractionsPerInteractionName(cache, snail, "bucket",
            List.of(this.generateBucketable(Items.BUCKET, NaturalistRegistry.SNAIL_BUCKET.get(), 1)),
            Naturalist.MOD_ID);

        this.generateAttackAndAmbient(cache, snail,
            NaturalistSoundEvents.SNAIL_FORWARD.get(),
            PEN_ATTACK_TOOLS,
            CustomIngredient.of(NaturalistRegistry.SNAIL_SHELL.get(), Items.SLIME_BALL));
    }


    private void generateBear(CachedOutput cache) throws IOException
    {
        EntityType<?> bear = NaturalistEntityTypes.BEAR.get();

        this.generateInteractionsPerInteractionName(cache, bear, "feeding",
            this.generateFood(CustomIngredient.of(NaturalistTags.ItemTags.BEAR_TEMPT_ITEMS)),
            Naturalist.MOD_ID);

        this.generateInteractionsPerInteractionName(cache, bear, "shearing",
            List.of(AnimalInteractionBuilder.create("shearing").
                ingredient(CustomIngredient.merge(CustomIngredient.of(Items.SHEARS),
                    CustomIngredient.of(AnimalPenTags.FORGE_SHEARS),
                    CustomIngredient.of(AnimalPenTags.COMMON_SHEARS))).
                lootEntry(LootEntry.of(new ResourceLocation(Naturalist.MOD_ID, "animal_interactions/shear/bear_fur"), 320, true)).
                consume(new ConsumerEntry.Damage(1)).
                cooldown(new CooldownEntry.Static(1200)).
                sound(SoundEvents.SHEEP_SHEAR.getLocation()).
                redstoneBit(2).
                ordering(ORDER_PRODUCE).
                runFunctions(FunctionKey.of(AnimalPenFunctionRegistry.MOB_SET_SHEARED.get(), null, true)).
                finishFunctions(FunctionKey.of(AnimalPenFunctionRegistry.MOB_SET_SHEARED.get(), null, false)).
                textLines(TextEntry.ready("display.animal_pen.full_ready",
                    CustomIngredient.of(NaturalistRegistry.BEAR_FUR.get()))).
                textLines(TextEntry.cooldown("display.animal_pen.wool_cooldown",
                    CustomIngredient.of(NaturalistRegistry.BEAR_FUR.get()))).
                build()),
            Naturalist.MOD_ID);

        this.generateAttackAndAmbient(cache, bear,
            NaturalistSoundEvents.BEAR_AMBIENT.get(),
            PEN_ATTACK_TOOLS,
            CustomIngredient.EMPTY);
    }


    private void generateFish(CachedOutput cache,
        EntityType<?> entityType,
        Item bucket,
        CustomIngredient attackDrops)
        throws IOException
    {
        this.generateInteractionsPerInteractionName(cache, entityType, "bucket",
            List.of(this.generateBucketable(Items.WATER_BUCKET, bucket, 2)),
            Naturalist.MOD_ID);

        this.generateAttackAndAmbient(cache, entityType,
            SoundEvents.SALMON_AMBIENT,
            AQUARIUM_ATTACK_TOOLS,
            attackDrops);
    }


    /**
     * Egg collection with bucket. Loot tables come from the gift loot provider.
     */
    private void generateEggs(CachedOutput cache, EntityType<?> entityType, String lootTable, ItemLike egg)
        throws IOException
    {
        AnimalInteraction eggs = AnimalInteractionBuilder.create("eggs").
            ingredient(CustomIngredient.of(Items.BUCKET)).
            lootEntry(LootEntry.of(ResourceLocation.tryBuild(Naturalist.MOD_ID, "animal_interactions/bucket/" + lootTable),
                320,
                true)).
            cooldown(new CooldownEntry.Linear(6000, -20, 200)).
            redstoneBit(2).
            ordering(ORDER_PRODUCE).
            textLines(TextEntry.ready("display.animal_pen.full_ready", CustomIngredient.of(egg.asItem()))).
            textLines(TextEntry.cooldown("display.animal_pen.egg_cooldown", CustomIngredient.of(egg.asItem()))).
            build();

        this.generateInteractionsPerInteractionName(cache, entityType, "eggs", List.of(eggs), Naturalist.MOD_ID);
    }


// ---------------------------------------------------------------------
// Section: Helpers
// ---------------------------------------------------------------------


    /**
     * Generates feeding (if food is given), attack and ambient (if sound is given) interaction files.
     */
    private void generateMob(CachedOutput cache,
        EntityType<?> entityType,
        CustomIngredient food,
        SoundEvent ambientSound,
        CustomIngredient attackTools,
        CustomIngredient attackDrops)
        throws IOException
    {
        if (food != null)
        {
            this.generateInteractionsPerInteractionName(cache, entityType, "feeding",
                this.generateFood(food),
                Naturalist.MOD_ID);
        }

        this.generateAttackAndAmbient(cache, entityType, ambientSound, attackTools, attackDrops);
    }


    /**
     * Generates attack and ambient (if sound is given) interaction files.
     */
    private void generateAttackAndAmbient(CachedOutput cache,
        EntityType<?> entityType,
        SoundEvent ambientSound,
        CustomIngredient attackTools,
        CustomIngredient attackDrops)
        throws IOException
    {
        this.generateInteractionsPerInteractionName(cache, entityType, "attack",
            List.of(this.generateAttackTextDisplays(attackTools, attackDrops)),
            Naturalist.MOD_ID);

        if (ambientSound != null)
        {
            this.generateInteractionsPerInteractionName(cache, entityType, "ambient",
                List.of(this.generateAmbientSound(ambientSound)),
                Naturalist.MOD_ID);
        }
    }
}
