
package com.mycompany.poepart3;

import java.util.List;
import java.util.ArrayList;
import java.io.FileReader;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
public class MessageReport {
  
    // Parallel arrays holding message data
    private List<String> sentMessages;
    private List<String> senders;
    private List<String> recipients;
    private List<String> messageIds;
    private List<String> messageHashes;

    // Constructor
    public MessageReport(List<String> sentMessages, List<String> senders,
                         List<String> recipients, List<String> messageIds,
                         List<String> messageHashes) {
        this.sentMessages = sentMessages;
        this.senders = senders;
        this.recipients = recipients;
        this.messageIds = messageIds;
        this.messageHashes = messageHashes;
    }

    // Display full report
    public void displayFullReport() {
        System.out.println("\n=== FULL MESSAGE REPORT ===");
        for (int i = 0; i < sentMessages.size(); i++) {
            System.out.println("\nMessage #" + (i + 1));
            System.out.println("ID       : " + messageIds.get(i));
            System.out.println("Hash     : " + messageHashes.get(i));
            System.out.println("Sender   : " + senders.get(i));
            System.out.println("Recipient: " + recipients.get(i));
            System.out.println("Content  : " + sentMessages.get(i));
        }
        System.out.println("\n=== END OF REPORT ===\n");
    }

    // Search by ID
    public void searchById(String searchId) {
        System.out.println("\nSearching for Message ID: " + searchId);
        int index = messageIds.indexOf(searchId);
        if (index != -1) {
            System.out.println("\nMessage Found:");
            System.out.println("ID       : " + messageIds.get(index));
            System.out.println("Hash     : " + messageHashes.get(index));
            System.out.println("Sender   : " + senders.get(index));
            System.out.println("Recipient: " + recipients.get(index));
            System.out.println("Content  : " + sentMessages.get(index));
        } else {
            System.out.println("Message ID not found.");
        }
    }

    // Search by recipient
    public void searchByRecipient(String recipientName) {
        System.out.println("\nMessages sent to: " + recipientName);
        boolean found = false;
        for (int i = 0; i < recipients.size(); i++) {
            if (recipients.get(i).equalsIgnoreCase(recipientName)) {
                found = true;
                System.out.println("\nMessage #" + (i + 1));
                System.out.println("ID       : " + messageIds.get(i));
                System.out.println("Hash     : " + messageHashes.get(i));
                System.out.println("Sender   : " + senders.get(i));
                System.out.println("Content  : " + sentMessages.get(i));
            }
        }
        if (!found) {
            System.out.println("No messages found for this recipient.");
        }
    }

    // Display longest message
    public void displayLongestMessage() {
        if (sentMessages.isEmpty()) {
            System.out.println("No messages available.");
            return;
        }
        int longestIndex = 0;
        for (int i = 1; i < sentMessages.size(); i++) {
            if (sentMessages.get(i).length() > sentMessages.get(longestIndex).length()) {
                longestIndex = i;
            }
        }
        System.out.println("\n=== LONGEST MESSAGE ===");
        System.out.println("ID       : " + messageIds.get(longestIndex));
        System.out.println("Hash     : " + messageHashes.get(longestIndex));
        System.out.println("Sender   : " + senders.get(longestIndex));
        System.out.println("Recipient: " + recipients.get(longestIndex));
        System.out.println("Content  : " + sentMessages.get(longestIndex));
        System.out.println("========================\n");
    }
         // NEW: Delete message by hash
    public void deleteByHash(String hash) {
        int index = messageHashes.indexOf(hash);
        if (index != -1) {
            sentMessages.remove(index);
            senders.remove(index);
            recipients.remove(index);
            messageIds.remove(index);
            messageHashes.remove(index);
            System.out.println("Message with hash " + hash + " deleted successfully.");
        } else {
            System.out.println("No message found with hash: " + hash);
        }
    }

    // NEW: Load stored messages from JSON
   public void loadStoredMessagesFromJson(String jsonFilePath) {
    try (FileReader reader = new FileReader(jsonFilePath)) {
        JsonObject obj = JsonParser.parseReader(reader).getAsJsonObject();
        JsonArray stored = obj.getAsJsonArray("storedMessages");

        for (int i = 0; i < stored.size(); i++) {
            JsonObject msg = stored.get(i).getAsJsonObject();

            // Extract and add each field to its respective array
            sentMessages.add(msg.get("content").getAsString());
            senders.add(msg.get("sender").getAsString());
            recipients.add(msg.get("recipient").getAsString());
            messageIds.add(msg.get("id").getAsString());
            messageHashes.add(msg.get("hash").getAsString());
        }

        System.out.println("All message data loaded successfully from JSON.");
    } catch (Exception e) {
        System.out.println("Error loading JSON: " + e.getMessage());
    }
}

    public List<String> getSentMessages() {
    return sentMessages;
    }
}



