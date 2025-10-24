package net.qianchuan.examplemod.listener;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.living.LivingEvent;

public class ExampleListener {
    @SubscribeEvent
    public void onLivingJump(LivingEvent.LivingJumpEvent event) {}
}
