package net.qianchuan.examplemod.client.model;

import net.minecraft.resources.ResourceLocation;
import net.qianchuan.examplemod.ExampleMod;
import net.qianchuan.examplemod.entity.monster.ExampleMonster;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;

public class ExampleMonsterModel extends DefaultedEntityGeoModel<ExampleMonster> {
    public ExampleMonsterModel() {
        super(ResourceLocation.fromNamespaceAndPath(ExampleMod.MOD_ID, "example_monster"));
    }
}