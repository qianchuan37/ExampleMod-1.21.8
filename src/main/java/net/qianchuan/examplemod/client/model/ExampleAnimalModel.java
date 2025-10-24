package net.qianchuan.examplemod.client.model;

import net.minecraft.resources.ResourceLocation;
import net.qianchuan.examplemod.ExampleMod;
import net.qianchuan.examplemod.entity.animal.ExampleAnimal;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;

public class ExampleAnimalModel extends DefaultedEntityGeoModel<ExampleAnimal> {
    public ExampleAnimalModel() {
        super(ResourceLocation.fromNamespaceAndPath(ExampleMod.MOD_ID, "example_animal"));
    }
}
