package lv.id.bonne.animalpen.expansion.naturalistlite.debug;


import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.StreamSupport;

import lv.id.bonne.animalpen.blocks.entities.AbstractAnimalPenBlockEntity;
import lv.id.bonne.animalpen.data.saveddata.IndividualPenStorage;
import lv.id.bonne.animalpen.interaction.model.AnimalInteraction;
import lv.id.bonne.animalpen.registries.AnimalPenBlockRegistry;
import lv.id.bonne.animalpen.registries.AnimalPenInteractionRegistry;
import lv.id.bonne.animalpen.registries.AnimalPenTags;
import lv.id.bonne.animalpen.registries.AnimalPensItemRegistry;
import lv.id.bonne.animalpen.util.AnimalPenCompoundTags;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v1.CommandRegistrationCallback;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.SignBlock;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.SignBlockEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.tag.TagKey;
import net.minecraft.text.LiteralText;
import net.minecraft.text.Text;
import net.minecraft.util.Clearable;
import net.minecraft.util.SignType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.registry.Registry;


/**
 * Development-only command. Lives in the {@code debug} source set, so it is never packed into the published jar.
 * <p>
 * {@code /naturalist_debug build} places, next to the player, one container per Naturalist animal that Animal Pen
 * can store (pen, aquarium or aviary, chosen by the pickable tags), filled with animals. Each container gets a chest
 * with its storage item, a sword and every item its interactions accept, and a sign with the animal name.
 * {@code /naturalist_debug clear} removes what the last build placed.
 */
public class DebugPenCommand implements ModInitializer
{
    @Override
    public void onInitialize()
    {
        CommandRegistrationCallback.EVENT.register((dispatcher, dedicated) -> register(dispatcher));
    }


    private static void register(CommandDispatcher<ServerCommandSource> dispatcher)
    {
        dispatcher.register(CommandManager.literal("naturalist_debug").
            requires(source -> source.hasPermissionLevel(2)).
            then(CommandManager.literal("build").executes(DebugPenCommand::build)).
            then(CommandManager.literal("clear").executes(DebugPenCommand::clear)));
    }


// ---------------------------------------------------------------------
// Section: Commands
// ---------------------------------------------------------------------


    private static int build(CommandContext<ServerCommandSource> context)
    {
        ServerCommandSource source = context.getSource();
        ServerWorld world = source.getWorld();

        clearPlaced(world);

        // Start two blocks south of the player, so nothing is placed on top of them.
        BlockPos origin = new BlockPos(source.getPosition()).south(2);
        List<String> problems = new ArrayList<>();
        int placed = 0;
        int row = 0;

        for (Kind kind : Kind.values())
        {
            List<EntityType<?>> animals = animalsOf(kind);

            if (animals.isEmpty())
            {
                continue;
            }

            int cell = 0;

            for (EntityType<?> type : animals)
            {
                BlockPos pos = origin.add(cell++ * CELL_WIDTH, 0, row * ROW_DEPTH);

                try
                {
                    buildCell(world, pos, kind, type);
                    placed++;
                }
                catch (RuntimeException exception)
                {
                    problems.add(Registry.ENTITY_TYPE.getId(type) + ": " + exception);
                }
            }

            row++;
        }

        source.sendFeedback(new LiteralText("Placed " + placed + " Naturalist animal containers."), false);
        problems.forEach(problem -> source.sendError(new LiteralText(problem)));

        return placed;
    }


    private static int clear(CommandContext<ServerCommandSource> context)
    {
        int removed = clearPlaced(context.getSource().getWorld());
        context.getSource().sendFeedback(new LiteralText("Removed " + removed + " debug blocks."), false);
        return removed;
    }


// ---------------------------------------------------------------------
// Section: Building
// ---------------------------------------------------------------------


    /**
     * One cell: container at pos, supply chest east of it, sign in front of the container, stone floor below.
     */
    private static void buildCell(ServerWorld world, BlockPos pos, Kind kind, EntityType<?> type)
    {
        for (int x = 0; x < CELL_WIDTH - 1; x++)
        {
            for (int z = 0; z < 2; z++)
            {
                BlockPos column = pos.add(x, 0, z);
                world.setBlockState(column.down(), Blocks.STONE.getDefaultState(), Block.NOTIFY_ALL);

                for (int y = 0; y < 3; y++)
                {
                    world.setBlockState(column.up(y), Blocks.AIR.getDefaultState(), Block.NOTIFY_ALL);
                }
            }
        }

        AbstractAnimalPenBlockEntity pen = placeContainer(world, pos, kind.block().getDefaultState());
        ItemStack storage = createStorage(world, kind, type, ANIMAL_AMOUNT);

        if (storage.isEmpty())
        {
            throw new IllegalStateException("does not create a mob");
        }

        pen.getInventory().setStack(0, ItemStack.EMPTY);
        // Drops cached animal of the previous storage item.
        pen.getStoredAnimal();
        pen.getInventory().setStack(0, storage);
        pen.triggerUpdate();

        supplyChest(world, pos.east(), type, kind);
        sign(world, pos.south(), type.getName(), new LiteralText(kind.id));
    }


    private static AbstractAnimalPenBlockEntity placeContainer(ServerWorld world, BlockPos pos, BlockState state)
    {
        world.setBlockState(pos, state, Block.NOTIFY_ALL);
        PLACED.add(pos);

        if (!(world.getBlockEntity(pos) instanceof AbstractAnimalPenBlockEntity pen))
        {
            throw new IllegalStateException(state.getBlock() + " has no animal pen block entity");
        }

        return pen;
    }


    /**
     * Storage item (cage, container or catcher) holding given amount of given animal.
     */
    private static ItemStack createStorage(ServerWorld world, Kind kind, EntityType<?> type, long amount)
    {
        Entity entity = type.create(world);

        if (!(entity instanceof MobEntity mob))
        {
            if (entity != null)
            {
                entity.discard();
            }

            return ItemStack.EMPTY;
        }

        NbtCompound animalTag = new NbtCompound();
        mob.saveNbt(animalTag);
        animalTag.remove("UUID");
        animalTag.remove("Pos");
        mob.discard();

        NbtCompound animalData = new NbtCompound();
        animalData.putLong(AnimalPenCompoundTags.TAG_AMOUNT, amount);

        ItemStack storage = new ItemStack(kind.storageItem());
        NbtCompound tag = storage.getOrCreateNbt();
        tag.put(AnimalPenCompoundTags.TAG_ANIMAL, animalTag);
        tag.put(AnimalPenCompoundTags.TAG_ANIMAL_DATA, animalData);

        return storage;
    }


    /**
     * Chest with the empty storage item, a sword and every item the animal's interactions accept.
     */
    private static void supplyChest(ServerWorld world, BlockPos pos, EntityType<?> type, Kind kind)
    {
        List<ItemStack> items = new ArrayList<>();
        items.add(new ItemStack(kind.storageItem()));
        items.add(new ItemStack(Items.IRON_SWORD));

        List<AnimalInteraction> interactions = AnimalPenInteractionRegistry.get(type);

        if (interactions != null)
        {
            for (AnimalInteraction interaction : interactions)
            {
                for (ItemStack candidate : interaction.ingredient().getItems())
                {
                    if (items.stream().noneMatch(stack -> ItemStack.canCombine(stack, candidate)))
                    {
                        ItemStack stack = candidate.copy();
                        stack.setCount(stack.getMaxCount());
                        items.add(stack);
                    }
                }
            }
        }

        world.setBlockState(pos, Blocks.CHEST.getDefaultState(), Block.NOTIFY_ALL);
        PLACED.add(pos);

        if (world.getBlockEntity(pos) instanceof Inventory chest)
        {
            for (int i = 0; i < items.size() && i < chest.size(); i++)
            {
                chest.setStack(i, items.get(i));
            }
        }
    }


    private static void sign(ServerWorld world, BlockPos pos, Text firstLine, Text secondLine)
    {
        // Rotation 0 faces south, towards the player standing in front of the row.
        world.setBlockState(pos, Blocks.OAK_SIGN.getDefaultState().with(SignBlock.ROTATION, 0), Block.NOTIFY_ALL);
        PLACED.add(pos);

        if (world.getBlockEntity(pos) instanceof SignBlockEntity sign)
        {
            sign.setTextOnRow(0, firstLine);
            sign.setTextOnRow(1, secondLine);
            sign.markDirty();
            world.updateListeners(pos, sign.getCachedState(), sign.getCachedState(), Block.NOTIFY_ALL);
        }
    }


    /**
     * Removes every block the last build placed. Pen variant storage files are deleted too.
     */
    private static int clearPlaced(ServerWorld world)
    {
        int removed = 0;

        // Signs and chests first, so nothing pops off as an item when its support goes away.
        for (int i = PLACED.size() - 1; i >= 0; i--)
        {
            BlockPos pos = PLACED.get(i);
            BlockEntity blockEntity = world.getBlockEntity(pos);

            if (blockEntity instanceof AbstractAnimalPenBlockEntity pen)
            {
                NbtCompound tag = pen.getInventory().getStack(0).getNbt();

                if (tag != null && tag.containsUuid(AnimalPenCompoundTags.TAG_STORAGE_ID))
                {
                    IndividualPenStorage.delete(world, tag.getUuid(AnimalPenCompoundTags.TAG_STORAGE_ID));
                }

                pen.getInventory().clear();
            }
            else
            {
                Clearable.clear(blockEntity);
            }

            if (!world.getBlockState(pos).isAir())
            {
                world.setBlockState(pos, Blocks.AIR.getDefaultState(), Block.NOTIFY_ALL);
                removed++;
            }
        }

        PLACED.clear();
        return removed;
    }


// ---------------------------------------------------------------------
// Section: Lookups
// ---------------------------------------------------------------------


    /**
     * Naturalist entity types this container kind can store, sorted by id.
     */
    private static List<EntityType<?>> animalsOf(Kind kind)
    {
        return StreamSupport.stream(Registry.ENTITY_TYPE.spliterator(), false).
            filter(type -> NATURALIST.equals(Registry.ENTITY_TYPE.getId(type).getNamespace())).
            filter(type -> type.isIn(kind.pickableTag)).
            sorted(Comparator.comparing(type -> Registry.ENTITY_TYPE.getId(type).toString())).
            toList();
    }


    private enum Kind
    {
        PEN("pen", AnimalPenTags.ANIMAL_CAGE_PICKABLE),
        AQUARIUM("aquarium", AnimalPenTags.WATER_MOB_CONTAINER_PICKABLE),
        AVIARY("aviary", AnimalPenTags.BIRD_CATCHER_PICKABLE);


        Kind(String id, TagKey<EntityType<?>> pickableTag)
        {
            this.id = id;
            this.pickableTag = pickableTag;
        }


        Block block()
        {
            return switch (this)
            {
                case PEN -> AnimalPenBlockRegistry.ANIMAL_PENS.get(SignType.OAK).get();
                case AQUARIUM -> AnimalPenBlockRegistry.AQUARIUM.get();
                case AVIARY -> AnimalPenBlockRegistry.AVIARY.get();
            };
        }


        Item storageItem()
        {
            return switch (this)
            {
                case PEN -> AnimalPensItemRegistry.ANIMAL_CAGE.get();
                case AQUARIUM -> AnimalPensItemRegistry.ANIMAL_CONTAINER.get();
                case AVIARY -> AnimalPensItemRegistry.BIRD_CATCHER.get();
            };
        }


        private final String id;

        private final TagKey<EntityType<?>> pickableTag;
    }


// ---------------------------------------------------------------------
// Section: Variables
// ---------------------------------------------------------------------


    private static final String NATURALIST = "naturalist";

    private static final long ANIMAL_AMOUNT = 4;

    /**
     * Container, chest and one block gap.
     */
    private static final int CELL_WIDTH = 3;

    /**
     * Container row, sign row and two block path.
     */
    private static final int ROW_DEPTH = 4;

    /**
     * Blocks placed by the last build, so clear removes only those.
     */
    private static final List<BlockPos> PLACED = new ArrayList<>();
}
