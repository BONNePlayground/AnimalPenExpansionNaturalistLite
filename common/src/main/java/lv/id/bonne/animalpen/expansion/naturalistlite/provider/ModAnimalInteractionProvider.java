package lv.id.bonne.animalpen.expansion.naturalistlite.provider;


import com.starfish_studios.naturalist.Naturalist;
import com.starfish_studios.naturalist.registry.NaturalistEntityTypes;
import com.starfish_studios.naturalist.registry.NaturalistItems;
import com.starfish_studios.naturalist.registry.NaturalistSoundEvents;
import com.starfish_studios.naturalist.registry.NaturalistTags;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

import lv.id.bonne.animalpen.data.provider.AnimalInteractionProvider;
import lv.id.bonne.animalpen.interaction.cooldown.CooldownEntry;
import lv.id.bonne.animalpen.interaction.function.FunctionKey;
import lv.id.bonne.animalpen.interaction.ingredient.ConsumerEntry;
import lv.id.bonne.animalpen.interaction.ingredient.CustomIngredient;
import lv.id.bonne.animalpen.interaction.loot.LootEntry;
import lv.id.bonne.animalpen.interaction.model.AnimalInteractionBuilder;
import lv.id.bonne.animalpen.interaction.textentry.TextEntry;
import lv.id.bonne.animalpen.registries.AnimalPenFunctionRegistry;
import lv.id.bonne.animalpen.registries.AnimalPenTags;
import net.minecraft.block.Blocks;
import net.minecraft.data.DataCache;
import net.minecraft.data.DataGenerator;
import net.minecraft.entity.EntityType;
import net.minecraft.item.Items;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.tag.ItemTags;
import net.minecraft.util.Identifier;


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
        this.generator = generator;
    }


    @Override
    public void run(DataCache cache) throws IOException
    {
        Path basePath = this.generator.getOutput().resolve("data").
            resolve(Naturalist.MOD_ID).
            resolve("animal_interactions");

        // Animal pen
        this.generateSnail(basePath, cache);
        this.generateBear(basePath, cache);

        this.generateMob(basePath, cache, NaturalistEntityTypes.SNAKE.get(),
            CustomIngredient.of(NaturalistTags.ItemTags.SNAKE_TEMPT_ITEMS),
            NaturalistSoundEvents.SNAKE_HISS.get(),
            PEN_ATTACK_TOOLS,
            CustomIngredient.EMPTY);
        this.generateMob(basePath, cache, NaturalistEntityTypes.CORAL_SNAKE.get(),
            CustomIngredient.of(NaturalistTags.ItemTags.SNAKE_TEMPT_ITEMS),
            NaturalistSoundEvents.SNAKE_HISS.get(),
            PEN_ATTACK_TOOLS,
            CustomIngredient.EMPTY);
        this.generateMob(basePath, cache, NaturalistEntityTypes.RATTLESNAKE.get(),
            CustomIngredient.of(NaturalistTags.ItemTags.SNAKE_TEMPT_ITEMS),
            NaturalistSoundEvents.SNAKE_RATTLE.get(),
            PEN_ATTACK_TOOLS,
            CustomIngredient.EMPTY);

        this.generateMob(basePath, cache, NaturalistEntityTypes.DEER.get(),
            CustomIngredient.of(Items.APPLE),
            NaturalistSoundEvents.DEER_AMBIENT.get(),
            PEN_ATTACK_TOOLS,
            CustomIngredient.of(NaturalistItems.VENISON.get(),
                NaturalistItems.COOKED_VENISON.get(),
                NaturalistItems.ANTLER.get()));

        this.generateMob(basePath, cache, NaturalistEntityTypes.CATERPILLAR.get(),
            CustomIngredient.of(ItemTags.FLOWERS),
            null,
            PEN_ATTACK_TOOLS,
            CustomIngredient.EMPTY);

        this.generateMob(basePath, cache, NaturalistEntityTypes.RHINO.get(),
            null,
            NaturalistSoundEvents.RHINO_AMBIENT.get(),
            PEN_ATTACK_TOOLS,
            CustomIngredient.of(Items.LEATHER));

        this.generateMob(basePath, cache, NaturalistEntityTypes.LION.get(),
            null,
            NaturalistSoundEvents.LION_AMBIENT.get(),
            PEN_ATTACK_TOOLS,
            CustomIngredient.EMPTY);

        this.generateMob(basePath, cache, NaturalistEntityTypes.ELEPHANT.get(),
            null,
            NaturalistSoundEvents.ELEPHANT_AMBIENT.get(),
            PEN_ATTACK_TOOLS,
            CustomIngredient.of(Items.LEATHER));

        this.generateMob(basePath, cache, NaturalistEntityTypes.ZEBRA.get(),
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

        this.generateMob(basePath, cache, NaturalistEntityTypes.GIRAFFE.get(),
            CustomIngredient.of(NaturalistTags.ItemTags.GIRAFFE_FOOD_ITEMS),
            NaturalistSoundEvents.GIRAFFE_AMBIENT.get(),
            PEN_ATTACK_TOOLS,
            CustomIngredient.EMPTY);

        this.generateMob(basePath, cache, NaturalistEntityTypes.HIPPO.get(),
            CustomIngredient.of(Blocks.MELON),
            NaturalistSoundEvents.HIPPO_AMBIENT.get(),
            PEN_ATTACK_TOOLS,
            CustomIngredient.EMPTY);

        this.generateMob(basePath, cache, NaturalistEntityTypes.BOAR.get(),
            CustomIngredient.of(NaturalistTags.ItemTags.BOAR_FOOD_ITEMS),
            SoundEvents.ENTITY_PIG_AMBIENT,
            PEN_ATTACK_TOOLS,
            CustomIngredient.of(Items.PORKCHOP, Items.COOKED_PORKCHOP));

        // Aviary
        this.generateMob(basePath, cache, NaturalistEntityTypes.BUTTERFLY.get(),
            CustomIngredient.of(ItemTags.FLOWERS),
            null,
            AVIARY_ATTACK_TOOLS,
            CustomIngredient.EMPTY);

        this.generateMob(basePath, cache, NaturalistEntityTypes.FIREFLY.get(),
            null,
            null,
            AVIARY_ATTACK_TOOLS,
            CustomIngredient.of(NaturalistItems.GLOW_GOOP.get()));

        this.generateMob(basePath, cache, NaturalistEntityTypes.BLUEJAY.get(),
            CustomIngredient.of(NaturalistTags.ItemTags.BIRD_FOOD_ITEMS),
            NaturalistSoundEvents.BIRD_AMBIENT_BLUEJAY.get(),
            AVIARY_ATTACK_TOOLS,
            CustomIngredient.of(Items.FEATHER));

        this.generateMob(basePath, cache, NaturalistEntityTypes.CANARY.get(),
            CustomIngredient.of(NaturalistTags.ItemTags.BIRD_FOOD_ITEMS),
            NaturalistSoundEvents.BIRD_AMBIENT_CANARY.get(),
            AVIARY_ATTACK_TOOLS,
            CustomIngredient.of(Items.FEATHER));

        this.generateMob(basePath, cache, NaturalistEntityTypes.CARDINAL.get(),
            CustomIngredient.of(NaturalistTags.ItemTags.BIRD_FOOD_ITEMS),
            NaturalistSoundEvents.BIRD_AMBIENT_CARDINAL.get(),
            AVIARY_ATTACK_TOOLS,
            CustomIngredient.of(Items.FEATHER));

        this.generateMob(basePath, cache, NaturalistEntityTypes.ROBIN.get(),
            CustomIngredient.of(NaturalistTags.ItemTags.BIRD_FOOD_ITEMS),
            NaturalistSoundEvents.BIRD_AMBIENT_ROBIN.get(),
            AVIARY_ATTACK_TOOLS,
            CustomIngredient.of(Items.FEATHER));

        this.generateMob(basePath, cache, NaturalistEntityTypes.VULTURE.get(),
            CustomIngredient.of(Items.ROTTEN_FLESH),
            NaturalistSoundEvents.VULTURE_AMBIENT.get(),
            AVIARY_ATTACK_TOOLS,
            CustomIngredient.of(Items.FEATHER));
    }


// ---------------------------------------------------------------------
// Section: Mob generators
// ---------------------------------------------------------------------


    private void generateSnail(Path basePath, DataCache cache) throws IOException
    {
        EntityType<?> snail = NaturalistEntityTypes.SNAIL.get();

        this.generateInteractionsPerInteractionName(basePath, cache, snail, "bucket",
            List.of(this.generateBucketable(Items.BUCKET, NaturalistItems.SNAIL_BUCKET.get(), 1)),
            Naturalist.MOD_ID);

        this.generateAttackAndAmbient(basePath, cache, snail,
            NaturalistSoundEvents.SNAIL_FORWARD.get(),
            PEN_ATTACK_TOOLS,
            CustomIngredient.of(NaturalistItems.SNAIL_SHELL.get()));
    }


    private void generateBear(Path basePath, DataCache cache) throws IOException
    {
        EntityType<?> bear = NaturalistEntityTypes.BEAR.get();

        this.generateInteractionsPerInteractionName(basePath, cache, bear, "feeding",
            this.generateFood(CustomIngredient.of(NaturalistTags.ItemTags.BEAR_TEMPT_ITEMS)),
            Naturalist.MOD_ID);

        this.generateInteractionsPerInteractionName(basePath, cache, bear, "shearing",
            List.of(AnimalInteractionBuilder.create("shearing").
                ingredient(CustomIngredient.merge(CustomIngredient.of(Items.SHEARS),
                    CustomIngredient.of(AnimalPenTags.FORGE_SHEARS),
                    CustomIngredient.of(AnimalPenTags.COMMON_SHEARS))).
                lootEntry(LootEntry.of(new Identifier(Naturalist.MOD_ID, "animal_interactions/shear/bear_fur"), 320, true)).
                consume(new ConsumerEntry.Damage(1)).
                cooldown(new CooldownEntry.Static(1200)).
                sound(SoundEvents.ENTITY_SHEEP_SHEAR.getId()).
                redstoneBit(2).
                ordering(ORDER_PRODUCE).
                runFunctions(FunctionKey.of(AnimalPenFunctionRegistry.MOB_SET_SHEARED.get(), null, true)).
                finishFunctions(FunctionKey.of(AnimalPenFunctionRegistry.MOB_SET_SHEARED.get(), null, false)).
                textLines(TextEntry.ready("display.animal_pen.full_ready",
                    CustomIngredient.of(NaturalistItems.BEAR_FUR.get()))).
                textLines(TextEntry.cooldown("display.animal_pen.wool_cooldown",
                    CustomIngredient.of(NaturalistItems.BEAR_FUR.get()))).
                build()),
            Naturalist.MOD_ID);

        this.generateAttackAndAmbient(basePath, cache, bear,
            NaturalistSoundEvents.BEAR_AMBIENT.get(),
            PEN_ATTACK_TOOLS,
            CustomIngredient.EMPTY);
    }


// ---------------------------------------------------------------------
// Section: Helpers
// ---------------------------------------------------------------------


    /**
     * Generates feeding (if food is given), attack and ambient (if sound is given) interaction files.
     */
    private void generateMob(Path basePath,
        DataCache cache,
        EntityType<?> entityType,
        CustomIngredient food,
        SoundEvent ambientSound,
        CustomIngredient attackTools,
        CustomIngredient attackDrops)
        throws IOException
    {
        if (food != null)
        {
            this.generateInteractionsPerInteractionName(basePath, cache, entityType, "feeding",
                this.generateFood(food),
                Naturalist.MOD_ID);
        }

        this.generateAttackAndAmbient(basePath, cache, entityType, ambientSound, attackTools, attackDrops);
    }


    /**
     * Generates attack and ambient (if sound is given) interaction files.
     */
    private void generateAttackAndAmbient(Path basePath,
        DataCache cache,
        EntityType<?> entityType,
        SoundEvent ambientSound,
        CustomIngredient attackTools,
        CustomIngredient attackDrops)
        throws IOException
    {
        this.generateInteractionsPerInteractionName(basePath, cache, entityType, "attack",
            List.of(this.generateAttackTextDisplays(attackTools, attackDrops)),
            Naturalist.MOD_ID);

        if (ambientSound != null)
        {
            this.generateInteractionsPerInteractionName(basePath, cache, entityType, "ambient",
                List.of(this.generateAmbientSound(ambientSound)),
                Naturalist.MOD_ID);
        }
    }


// ---------------------------------------------------------------------
// Section: Variables
// ---------------------------------------------------------------------


    private final DataGenerator generator;
}
