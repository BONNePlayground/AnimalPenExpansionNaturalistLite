package lv.id.bonne.animalpen.expansion.naturalistlite.functions;


import com.crispytwig.naturalist.world.entity.animal.snail.Snail;

import lv.id.bonne.animalpen.interaction.value.Value;
import lv.id.bonne.animalpen.processing.function.api.EntityFunction;
import lv.id.bonne.animalpen.util.AnimalPenCompoundTags;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.DyeItem;
import net.minecraft.world.item.ItemStack;


/**
 * Changes the shell color of a stored snail to the color of the used dye.
 */
public class SnailChangeColor implements EntityFunction
{
    @Override
    public boolean interactPlayer(ServerPlayer player,
        InteractionHand interactionHand,
        ItemStack itemConsumed,
        int amount,
        Mob mob,
        CompoundTag mobNBT,
        BlockPos blockPos,
        String dataKey,
        Value dataValue)
    {
        return this.changeSnailColor(itemConsumed, mob, mobNBT);
    }


    @Override
    public boolean interactDispenser(ServerLevel serverLevel,
        Container container,
        int index,
        ItemStack itemConsumed,
        int amount,
        Mob mob,
        CompoundTag mobNBT,
        BlockPos blockPos,
        String dataKey,
        Value dataValue)
    {
        return this.changeSnailColor(itemConsumed, mob, mobNBT);
    }


    private boolean changeSnailColor(ItemStack itemConsumed, Mob mob, CompoundTag mobNBT)
    {
        if (mob instanceof Snail snail && itemConsumed.getItem() instanceof DyeItem dye)
        {
            snail.setColor(dye.getDyeColor());

            CompoundTag animalTag = new CompoundTag();
            mob.save(animalTag);
            mobNBT.put(AnimalPenCompoundTags.TAG_ANIMAL, animalTag);
            return true;
        }

        return false;
    }
}
