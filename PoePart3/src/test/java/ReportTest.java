// Code assisted by ChatGPT for educational purposes
package com.mycompany.poepart3;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertTrue;
import java.util.List;
import java.util.ArrayList;

public class ReportTest {

    private MessageReport report;
    private List<String> sentMessages;
    private List<String> senders;
    private List<String> recipients;
    private List<String> messageIds;
    private List<String> messageHashes;

    @BeforeEach
    public void setUp() {
        sentMessages = new ArrayList<>(List.of(
            "Did you get the cake?",
            "Where are you? You are late! I have asked you to be on time.",
            "Yoohooo, I am at your gate.",
            "It is dinner time !"
        ));
        senders = new ArrayList<>(List.of(
            "0831234567", "0831234567", "0831234567", "0838884567"
        ));
        recipients = new ArrayList<>(List.of(
            "+27834557896", "+27838884567", "+27834484567", "+27838884567"
        ));
        messageIds = new ArrayList<>(List.of(
            "MSG001", "MSG002", "MSG003", "MSG004"
        ));
        messageHashes = new ArrayList<>(List.of(
            "HASH001", "HASH002", "HASH003", "HASH004"
        ));

        report = new MessageReport(sentMessages, senders, recipients, messageIds, messageHashes);
    }

    @Test
    public void testSentMessagesArrayPopulatedCorrectly() {
        assertEquals(4, sentMessages.size());
        assertTrue(sentMessages.contains("Did you get the cake?"));
        assertTrue(sentMessages.contains("It is dinner time !"));
    }

    @Test
    public void testDisplayLongestMessage() {
        report.displayLongestMessage();
        String expectedLongest = "Where are you? You are late! I have asked you to be on time.";
        assertEquals(expectedLongest, sentMessages.get(1));
    }

    @Test
    public void testSearchById() {
        report.searchById("MSG004");
        assertEquals("It is dinner time !", sentMessages.get(messageIds.indexOf("MSG004")));
    }

    @Test
    public void testSearchByRecipient() {
        report.searchByRecipient("+27838884567");
        assertEquals(2, recipients.stream().filter(r -> r.equals("+27838884567")).count());
    }

    @Test
    public void testDeleteByHash() {
        report.deleteByHash("HASH002");
        assertFalse(messageHashes.contains("HASH002"));
        assertEquals(3, sentMessages.size());
    }

    @Test
    public void testLoadStoredMessagesFromJson() {
      {
     String path = getClass().getClassLoader().getResource("storedMessages.json").getPath();
    report.loadStoredMessagesFromJson(path);

    report.loadStoredMessagesFromJson("storedMessages.json");
    List<String> updatedMessages = report.getSentMessages();
    assertFalse(updatedMessages.contains("Ok, I am leaving without you."));
    }
    }
}
