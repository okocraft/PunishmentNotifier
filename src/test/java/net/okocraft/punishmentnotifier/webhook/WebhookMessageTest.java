package net.okocraft.punishmentnotifier.webhook;

import com.google.gson.JsonArray;
import com.google.gson.JsonParser;
import org.junit.jupiter.api.Test;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class WebhookMessageTest {

    @Test
    void textNeverParsesMentionsFromTheReason() {
        String log = "Reason: <@123> <@&456> @everyone @here";
        var payload = JsonParser.parseString(new WebhookMessage.Text(log).toJson()).getAsJsonObject();

        assertEquals(log, payload.get("content").getAsString());
        assertEquals(new JsonArray(), payload.getAsJsonObject("allowed_mentions").getAsJsonArray("parse"));
    }

    @Test
    void weakAltDoesNotMentionAnyone() {
        var message = new WebhookMessage.Embed(false, 0, Instant.EPOCH, "Alts", "@here");
        var payload = JsonParser.parseString(message.toJson()).getAsJsonObject();

        assertFalse(payload.has("content"));
        assertEquals(new JsonArray(), payload.getAsJsonObject("allowed_mentions").getAsJsonArray("parse"));
    }

    @Test
    void strongBannedAltAllowsOnlyTheHereAlert() {
        var message = new WebhookMessage.Embed(true, 0xFF0000, Instant.EPOCH, "Alts", "Banned");
        var payload = JsonParser.parseString(message.toJson()).getAsJsonObject();

        assertEquals("@here", payload.get("content").getAsString());
        var expected = new JsonArray();
        expected.add("everyone");
        assertEquals(expected, payload.getAsJsonObject("allowed_mentions").getAsJsonArray("parse"));
    }
}
