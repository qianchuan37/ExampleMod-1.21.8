package net.qianchuan.examplemod.client.render;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.qianchuan.examplemod.client.model.ExampleMonsterModel;
import net.qianchuan.examplemod.entity.monster.ExampleMonster;
import software.bernie.geckolib.renderer.GeoEntityRenderer;
import software.bernie.geckolib.renderer.base.GeoRenderState;

public class ExampleMonsterRenderer<R extends LivingEntityRenderState & GeoRenderState> extends GeoEntityRenderer<ExampleMonster, R> {
    public ExampleMonsterRenderer(EntityRendererProvider.Context context) {
        super(context, new ExampleMonsterModel());
    }
}
