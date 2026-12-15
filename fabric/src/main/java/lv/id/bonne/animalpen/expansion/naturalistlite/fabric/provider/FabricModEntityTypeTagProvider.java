package lv.id.bonne.animalpen.expansion.naturalistlite.fabric.provider;


import java.util.concurrent.CompletableFuture;

import lv.id.bonne.animalpen.data.helper.SimpleTagAppender;
import lv.id.bonne.animalpen.expansion.naturalistlite.provider.ModEntityTypeTagsProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;


public class FabricModEntityTypeTagProvider extends FabricTagProvider.EntityTypeTagProvider
    implements ModEntityTypeTagsProvider
{
    public FabricModEntityTypeTagProvider(FabricDataOutput output,
        CompletableFuture<HolderLookup.Provider> completableFuture)
    {
        super(output, completableFuture);
    }


    @Override
    protected void addTags(HolderLookup.Provider provider)
    {
        this.addModTags();
    }


    @Override
    public SimpleTagAppender<EntityType<?>> modTag(TagKey<EntityType<?>> tag)
    {
        var builder = this.getOrCreateTagBuilder(tag);

        return new SimpleTagAppender<>()
        {
            @Override
            public SimpleTagAppender<EntityType<?>> add(EntityType<?> value)
            {
                // Optional, same as the old Forge provider, so a missing entity does not break the tag.
                builder.addOptional(value.builtInRegistryHolder().key().location());
                return this;
            }
        };
    }
}
