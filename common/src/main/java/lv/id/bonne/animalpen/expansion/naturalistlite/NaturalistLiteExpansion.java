package lv.id.bonne.animalpen.expansion.naturalistlite;


import java.util.function.Supplier;

import lv.id.bonne.animalpen.expansion.naturalistlite.functions.SnailChangeColor;
import lv.id.bonne.animalpen.processing.function.wrapper.EntityFunctionEntry;
import net.minecraft.resources.Identifier;


public final class NaturalistLiteExpansion
{
    /**
     * Common setup. Entity functions are registered by each loader, which then calls this.
     *
     * @param snailChangeColor Registered snail colour change function.
     */
    public static void init(Supplier<EntityFunctionEntry> snailChangeColor)
    {
        NaturalistLiteExpansion.SNAIL_CHANGE_COLOR = snailChangeColor;
    }


    public static Identifier resourceOf(String key)
    {
        return Identifier.fromNamespaceAndPath(NaturalistLiteExpansion.MOD_ID, key);
    }


    /**
     * Creates the snail colour change function entry for loader registration.
     */
    public static EntityFunctionEntry createSnailChangeColor()
    {
        return new EntityFunctionEntry(new SnailChangeColor());
    }


    public static final String SNAIL_CHANGE_COLOR_NAME = "snail_change_color";

    public static Supplier<EntityFunctionEntry> SNAIL_CHANGE_COLOR;

    public static final String MOD_ID = "animal_pen_expansion_naturalist_lite";
}
