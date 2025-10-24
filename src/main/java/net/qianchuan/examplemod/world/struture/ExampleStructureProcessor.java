package net.qianchuan.examplemod.world.struture;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.Getter;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorType;
import net.qianchuan.examplemod.util.register.ModRegistry;
import org.jetbrains.annotations.NotNull;

@Getter
public class ExampleStructureProcessor extends StructureProcessor {
    public static final MapCodec<ExampleStructureProcessor> CODEC = RecordCodecBuilder.mapCodec(builder -> builder
            .group(StructureProcessorType.SINGLE_CODEC.fieldOf("delegate").forGetter(ExampleStructureProcessor::getDelegate),
                    IntProvider.POSITIVE_CODEC.fieldOf("limit").forGetter(ExampleStructureProcessor::getLimit))
            .apply(builder, ExampleStructureProcessor::new));
    private final StructureProcessor delegate;
    private final IntProvider limit;
    
    public ExampleStructureProcessor(StructureProcessor delegate, IntProvider limit) {
        this.delegate = delegate;
        this.limit = limit;
    }
    
    @Override
    protected @NotNull StructureProcessorType<?> getType() {
        return ModRegistry.EXAMPLE_STRUCTURE_PROCESSOR.get();
    }
}
