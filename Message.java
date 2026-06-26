import org.json.JSONObject;
import org.json.JSONArray;
import java.io.*;
import java.util.Random;

public class Message {
    private String messageID;
    private int messageNumber;
    private String recipient;
    private String message;
    private String messageHash;

    // Static counter for total messages sent
    private static int totalMessagesSent = 0;
    private static int messageCounter = 0;

    // Storage for all sent messages
    private static java.util.ArrayList<Message> sentMessages = new java.util.ArrayList<>();

    public Message(String recipient, String message) {
        this.messageCounter++;
        this.messageNumber = messageCounter;
        this.messageID = generateMessageID();
        this.recipient = recipient;
        this.message = message;
        this.messageHash = createMessageHash();
    }

    /**
     * Generates a random 10-digit Message ID.
     */
    private String generateMessageID() {
        Random rand = new Random();
        long id = (long)(rand.nextDouble() * 9_000_000_000L) + 1_000_000_000L;
        return String.valueOf(id);
    }

    /**
     * Checks that the message ID is not more than 10 characters.
     * @return true if valid, false otherwise
     */
    public boolean checkMessageID() {
        return messageID != null && messageID.length() <= 10;
    }

    /**
     * Checks that the recipient cell number is no more than 10 characters long
     * and starts with an international code ('+').
     * @return message indicating success or failure
     */
    public String checkRecipientCell() {
        if (recipient != null && recipient.startsWith("+") && recipient.length() <= 10) {
            return "Cell phone number successfully captured.";
        } else {
            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
    }

    /**
     * Creates and returns the Message Hash.
     * Format: first two digits of MessageID : message number : first word LAST WORD
     * All in caps.
     */
    public String createMessageHash() {
        String firstTwo = messageID.substring(0, 2);
        String[] words = message.trim().split("\\s+");
        String firstWord = words[0];
        String lastWord = words[words.length - 1];
        // Remove trailing punctuation from last word
        lastWord = lastWord.replaceAll("[^a-zA-Z0-9]", "");
        return (firstTwo + ":" + messageNumber + ":" + firstWord + lastWord).toUpperCase();
    }

    /**
     * Allows the user to choose whether to Send, Store, or Disregard the message.
     * @return result string based on user choice
     */
    public String SentMessage() {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        System.out.println("\nChoose an option:");
        System.out.println("1) Send Message");
        System.out.println("2) Disregard Message");
        System.out.println("3) Store Message to send later");
        System.out.print("Enter choice: ");

        String choice = scanner.nextLine().trim();

        switch (choice) {
            case "1":
                totalMessagesSent++;
                sentMessages.add(this);
                return "Message successfully sent.";
            case "2":
                return "Press 0 to delete the message.";
            case "3":
                storeMessage();
                return "Message successfully stored.";
            default:
                return "Invalid option selected.";
        }
    }

    /**
     * Returns all the messages sent while the program is running.
     */
    public static String printMessages() {
        if (sentMessages.isEmpty()) {
            return "No messages sent yet.";
        }
        StringBuilder sb = new StringBuilder();
        for (Message m : sentMessages) {
            sb.append("Message ID: ").append(m.messageID).append("\n");
            sb.append("Message Hash: ").append(m.messageHash).append("\n");
            sb.append("Recipient: ").append(m.recipient).append("\n");
            sb.append("Message: ").append(m.message).append("\n");
            sb.append("----------------------------\n");
        }
        return sb.toString();
    }

    /**
     * Returns the total number of messages sent.
     */
    public static int returnTotalMessages() {
        return totalMessagesSent;
    }

    /**
     * Stores the message in a JSON file (Research feature).
     */
    public void storeMessage() {
        try {
            JSONArray jsonArray = new JSONArray();

            // Read existing data if file exists
            File file = new File("stored_messages.json");
            if (file.exists()) {
                BufferedReader reader = new BufferedReader(new FileReader(file));
                StringBuilder content = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    content.append(line);
                }
                reader.close();
                if (!content.toString().isEmpty()) {
                    jsonArray = new JSONArray(content.toString());
                }
            }

            // Add new message
            JSONObject msgObj = new JSONObject();
            msgObj.put("messageID", messageID);
            msgObj.put("messageNumber", messageNumber);
            msgObj.put("recipient", recipient);
            msgObj.put("message", message);
            msgObj.put("messageHash", messageHash);
            jsonArray.put(msgObj);

            // Write back
            FileWriter fw = new FileWriter("stored_messages.json");
            fw.write(jsonArray.toString(2));
            fw.close();

        } catch (Exception e) {
            System.out.println("Error storing message: " + e.getMessage());
        }
    }

    // ---- Getters ----
    public String getMessageID()   { return messageID; }
    public String getRecipient()   { return recipient; }
    public String getMessage()     { return message; }
    public String getMessageHash() { return messageHash; }
    public int getMessageNumber()  { return messageNumber; }

    /**
     * Validates that message does not exceed 250 characters.
     * @return "Message ready to send." or error with overage count
     */
    public static String checkMessageLength(String msg) {
        if (msg.length() <= 250) {
            return "Message ready to send.";
        } else {
            int excess = msg.length() - 250;
            return "Message exceeds 250 characters by " + excess + "; please reduce the size.";
        }
    }

    /**
     * Displays the full message details.
     */
    public String displayMessage() {
        return "Message ID: " + messageID + "\n" +
               "Message Hash: " + messageHash + "\n" +
               "Recipient: " + recipient + "\n" +
               "Message: " + message;
    }

    /**
     * Resets static counters (used for testing).
     */
    public static void resetCounters() {
        totalMessagesSent = 0;
        messageCounter = 0;
        sentMessages.clear();
    }
}
