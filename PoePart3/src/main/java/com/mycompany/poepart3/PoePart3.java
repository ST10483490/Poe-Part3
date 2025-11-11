
package com.mycompany.poepart3;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class PoePart3 {

    public static void main(String[] args) {
        // Initialize empty arrays
        List<String> sentMessages = new ArrayList<>();
        List<String> senders = new ArrayList<>();
        List<String> recipients = new ArrayList<>();
        List<String> messageIds = new ArrayList<>();
        List<String> messageHashes = new ArrayList<>();

        // Load JSON using Gson
        try (FileReader reader = new FileReader("storedMessages.json")) {
            JsonObject obj = JsonParser.parseReader(reader).getAsJsonObject();
            JsonArray stored = obj.getAsJsonArray("storedMessages");

            for (int i = 0; i < stored.size(); i++) {
                JsonObject msg = stored.get(i).getAsJsonObject();

                sentMessages.add(msg.get("content").getAsString());
                senders.add(msg.get("sender").getAsString());
                recipients.add(msg.get("recipient").getAsString());
                messageIds.add(msg.get("id").getAsString());
                messageHashes.add(msg.get("hash").getAsString());
            }

            System.out.println("Messages loaded: " + sentMessages.size());
        } catch (Exception e) {
            System.out.println("Error loading JSON: " + e.getMessage());
        }

        // Create MessageReport and display
        MessageReport report = new MessageReport(sentMessages, senders, recipients, messageIds, messageHashes);
        report.displayFullReport();
    }
}
