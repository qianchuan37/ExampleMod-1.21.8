package net.qianchuan.examplemod.loot;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.Getter;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.functions.LootItemConditionalFunction;
import net.minecraft.world.level.storage.loot.functions.LootItemFunctionType;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.qianchuan.examplemod.util.register.ModRegistry;
import org.jetbrains.annotations.NotNull;

import java.util.List;

@Getter
public class ExampleLootFunction extends LootItemConditionalFunction {
    public static final MapCodec<ExampleLootFunction> CODEC = RecordCodecBuilder.mapCodec(builder -> commonFields(builder)
            .and(ItemEnchantments.CODEC.fieldOf("enchantments").forGetter(ExampleLootFunction::getEnchantments))
            .apply(builder, ExampleLootFunction::new));
    private final ItemEnchantments enchantments;
    
    protected ExampleLootFunction(List<LootItemCondition> predicates, ItemEnchantments enchantments) {
        super(predicates);
        this.enchantments = enchantments;
    }
    
    @Override
    public @NotNull LootItemFunctionType<? extends LootItemConditionalFunction> getType() {
        return ModRegistry.EXAMPLE_LOOT_ITEM_FUNCTION.get();
    }
    
    @Override
    protected @NotNull ItemStack run(@NotNull ItemStack itemStack, @NotNull LootContext lootContext) {
        return itemStack;
    }
}
