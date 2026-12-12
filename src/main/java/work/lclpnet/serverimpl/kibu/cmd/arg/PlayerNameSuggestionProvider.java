package work.lclpnet.serverimpl.kibu.cmd.arg;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.minecraft.commands.suggestions.ServerOnlyCustomSuggestion;
import net.minecraft.commands.suggestions.SuggestionContext;
import net.minecraft.server.MinecraftServer;

import java.util.concurrent.CompletableFuture;

public class PlayerNameSuggestionProvider implements ServerOnlyCustomSuggestion {

    protected PlayerNameSuggestionProvider() {}

    @Override
    public CompletableFuture<Suggestions> generate(MinecraftServer server, CommandContext<? extends SuggestionContext> context, SuggestionsBuilder builder) {
        SuggestionContext.suggest(server.getPlayerList().getPlayerNamesArray(), builder);

        return builder.buildFuture();
    }

    public static PlayerNameSuggestionProvider getInstance() {
        return Holder.instance;
    }

    private static class Holder {
        private static final PlayerNameSuggestionProvider instance = new PlayerNameSuggestionProvider();
    }
}
