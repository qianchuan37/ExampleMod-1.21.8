package net.qianchuan.examplemod.loot;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.context.ContextKey;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.providers.nbt.LootNbtProviderType;
import net.minecraft.world.level.storage.loot.providers.nbt.NbtProvider;
import net.qianchuan.examplemod.util.register.ModRegistry;
import org.jetbrains.annotations.NotNull;

import java.util.Set;

public record ExampleLootNbtProvider(ResourceLocation id) implements NbtProvider {
    public static final MapCodec<ExampleLootNbtProvider> CODEC = RecordCodecBuilder.mapCodec(builder -> builder
            .group(ResourceLocation.CODEC.fieldOf("source").forGetter(ExampleLootNbtProvider::id))
            .apply(builder, ExampleLootNbtProvider::new));
    
    @Override
    public Tag get(@NotNull LootContext lootContext) {
        return lootContext.getLevel().getServer().getCommandStorage().get(this.id);
    }
    
    @Override
    public @NotNull Set<ContextKey<?>> getReferencedContextParams() {
        return Set.of();
    }
    
    @Override
    public @NotNull LootNbtProviderType getType() {
        return ModRegistry.EXAMPLE_LOOT_NBT_PROVIDER.get();
    }
}
