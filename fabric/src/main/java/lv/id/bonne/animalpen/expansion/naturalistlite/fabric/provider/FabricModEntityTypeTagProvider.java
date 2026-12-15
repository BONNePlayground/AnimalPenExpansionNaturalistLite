package lv.id.bonne.animalpen.expansion.naturalistlite.fabric.provider;


import lv.id.bonne.animalpen.data.helper.SimpleTagAppender;
import lv.id.bonne.animalpen.expansion.naturalistlite.provider.ModEntityTypeTagsProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.entity.EntityType;
import net.minecraft.tag.TagKey;


public class FabricModEntityTypeTagProvider extends FabricTagProvider.EntityTypeTagProvider
    implements ModEntityTypeTagsProvider
{
    public FabricModEntityTypeTagProvider(FabricDataGenerator dataGenerator)
    {
        super(dataGenerator);
    }


    @Override
    protected void generateTags()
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
                // Optional, same as the Forge provider, so a missing entity does not break the tag.
                builder.addOptional(value.getRegistryEntry().registryKey().getValue());
                return this;
            }
        };
    }
}
