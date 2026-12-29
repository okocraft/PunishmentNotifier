package net.okocraft.punishmentnotifier.webhook;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import org.jspecify.annotations.NullMarked;

import java.time.Instant;

@NullMarked
public sealed interface WebhookMessage {

    String toJson();

    private static JsonObject allowedMentions(boolean mentionHere) {
        JsonArray parse = new JsonArray();
        if (mentionHere) {
            parse.add("everyone");
        }
        JsonObject allowed = new JsonObject();
        allowed.add("parse", parse);
        return allowed;
    }

    record Text(String content) implements WebhookMessage {
        @Override
        public String toJson() {
            JsonObject obj = new JsonObject();
            obj.addProperty("content", this.content);
            obj.add("allowed_mentions", allowedMentions(false));
            return obj.toString();
        }
    }

    record Embed(boolean mentionHere,
                 int color,
                 Instant timestamp,
                 String title,
                 String description) implements WebhookMessage {
        @Override
        public String toJson() {
            JsonObject embed = new JsonObject();
            embed.addProperty("color", this.color);
            embed.addProperty("timestamp", this.timestamp.toString());
            embed.addProperty("title", this.title);
            embed.addProperty("description", this.description);

            JsonArray embeds = new JsonArray();
            embeds.add(embed);

            JsonObject root = new JsonObject();
            if (this.mentionHere) {
                root.addProperty("content", "@here");
            }
            root.add("allowed_mentions", allowedMentions(this.mentionHere));
            root.add("embeds", embeds);
            return root.toString();
        }
    }
}
