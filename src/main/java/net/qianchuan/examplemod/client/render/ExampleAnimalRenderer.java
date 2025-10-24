package net.qianchuan.examplemod.client.render;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.qianchuan.examplemod.client.model.ExampleAnimalModel;
import net.qianchuan.examplemod.entity.animal.ExampleAnimal;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoEntityRenderer;
import software.bernie.geckolib.renderer.base.GeoRenderState;

public class ExampleAnimalRenderer<R extends LivingEntityRenderState & GeoRenderState> extends GeoEntityRenderer<ExampleAnimal, R> {
    public ExampleAnimalRenderer(EntityRendererProvider.Context context, GeoModel<ExampleAnimal> model) {
        super(context, new ExampleAnimalModel());
    }
}
