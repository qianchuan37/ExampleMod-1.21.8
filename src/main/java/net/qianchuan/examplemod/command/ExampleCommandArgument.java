package net.qianchuan.examplemod.command;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import lombok.Getter;
import net.minecraft.network.chat.Component;
import net.qianchuan.examplemod.util.ExampleRegistry;

import java.util.Arrays;
import java.util.Collection;
import java.util.concurrent.CompletableFuture;

@Getter
public class ExampleCommandArgument implements ArgumentType<ExampleRegistry> {
    private static final Collection<String> EXAMPLES = Arrays.asList("Player", "0123", "@e", "@e[type=foo]", "dd12be42-52a9-4a91-a8a1-11c01849e498");
    private static final DynamicCommandExceptionType UNKNOWN_SKILL_ERROR = new DynamicCommandExceptionType(input ->
            Component.translatable("argument.examplemod.example_registry.notFound"));

    public static ExampleCommandArgument example() {
        return new ExampleCommandArgument();
    }
    
    @Override
    public ExampleRegistry parse(StringReader reader) {
        return null;
    }

    @Override
    public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) {
        return null;
    }
}
