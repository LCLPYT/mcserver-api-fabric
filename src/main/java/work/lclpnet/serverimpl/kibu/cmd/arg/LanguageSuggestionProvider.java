package work.lclpnet.serverimpl.kibu.cmd.arg;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.minecraft.commands.suggestions.ServerOnlyCustomSuggestion;
import net.minecraft.commands.suggestions.SuggestionContext;
import net.minecraft.server.MinecraftServer;
import work.lclpnet.serverapi.util.ServerCache;

import java.util.concurrent.CompletableFuture;

public class LanguageSuggestionProvider implements ServerOnlyCustomSuggestion {

    private final ServerCache serverCache;

    public LanguageSuggestionProvider(ServerCache serverCache) {
        this.serverCache = serverCache;
    }

    @Override
    public CompletableFuture<Suggestions> generate(MinecraftServer server, CommandContext<? extends SuggestionContext> context, SuggestionsBuilder builder) {
        SuggestionContext.suggest(serverCache.getRegisteredLanguages(), builder);

        return builder.buildFuture();
    }
}
