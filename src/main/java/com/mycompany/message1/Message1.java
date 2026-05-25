/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
 ////////////
package com.mycompany.message1;

/**
 *
 * @author Student
 */
import java.util.Random;        // 2. Imports must follow the package

// 3. Everything else MUST be wrapped inside this class block
public class Message1 {

    // --- Instance Variables (State fields) ---
    private String messageID;
    private int messageNumber;
    private String recipientCell;
    private String messageBody;
    private String messageHash;
    private String deliveryStatus;

    /**
     * STAGE 1 OF LIFECYCLE: OBJECT BIRTH (Constructor) This initializes the
     * object's initial state in memory.
     */
    public Message1(int messageNumber) {
        this.messageNumber = messageNumber;
        this.messageID = generateRandomID();
        this.deliveryStatus = "Unknown";
    }

    /**
     * Internal helper method where your Random logic is safely encapsulated.
     */
    private String generateRandomID() {
        Random random = new Random(); // Fixed: Lives safely inside a method block
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            sb.append(random.nextInt(10));
        }
        return sb.toString();
    }

    // --- STAGE 2 OF LIFECYCLE: MUTATION & VALIDATION ---
    public boolean checkMessageID() {
        return this.messageID != null && this.messageID.length() <= 10;
    }

    public String checkRecipientCell(String cellNumber) {
        if (cellNumber != null && cellNumber.length() >= 10 && cellNumber.length() <= 15 && cellNumber.startsWith("+")) {
            this.recipientCell = cellNumber;
            return "Valid Recipient";
        } else {
            return "Invalid Recipient: Must start with (+) and be between 10-15 characters.";
        }
    }

    public String validateAndSetMessage(String body) {
        if (body == null || body.trim().isEmpty() || body.length() > 250) {
            return "Please enter a message of less than 250 characters.";
        }
        this.messageBody = body;
        return "Message sent";
    }

    // --- STAGE 3 OF LIFECYCLE: OPERATIONAL PROCESSING ---
    public String createMessageHash() {
        if (this.messageID == null || this.messageBody == null || this.messageBody.trim().isEmpty()) {
            this.messageHash = "00:" + this.messageNumber + ":UNKNOWN";
            return this.messageHash;
        }

        String firstTwoDigits = this.messageID.substring(0, 2);
        String cleanBody = this.messageBody.trim();
        String[] words = cleanBody.split("\\s+");

        String firstWord = words[0];
        String lastWord = words[words.length - 1];

        String rawHash = firstTwoDigits + ":" + this.messageNumber + ":" + firstWord + lastWord;
        this.messageHash = rawHash.toUpperCase();
        return this.messageHash;
    }

    public String sentMessage(int menuChoice) {
        switch (menuChoice) {
            case 1:
                this.deliveryStatus = "Sent";
                return "Message successfully sent";
            case 2:
                this.deliveryStatus = "Disregarded";
                return "Message disregarded";
            case 3:
                this.deliveryStatus = "Stored";
                return "Message successfully stored";
            default:
                this.deliveryStatus = "Unknown";
                return "Invalid processing selection choice.";
        }
    }

    // --- STAGE 4 OF LIFECYCLE: SERIALIZATION & OUTPUT ---
    public String printMessages() {
        return "----------------------------------------\n"
                + "Message ID:    " + this.messageID + "\n"
                + "Message Hash:  " + (this.messageHash != null ? this.messageHash : "N/A") + "\n"
                + "Recipient:     " + (this.recipientCell != null ? this.recipientCell : "N/A") + "\n"
                + "Message:       " + (this.messageBody != null ? this.messageBody : "N/A") + "\n"
                + "Status:        " + this.deliveryStatus + "\n"
                + "----------------------------------------";
    }

    public String storeMessageAsJSON() {
        String safeBody = (this.messageBody != null) ? this.messageBody.replace("\"", "\\\"") : "";
        return "{\n"
                + "  \"messageID\": \"" + this.messageID + "\",\n"
                + "  \"messageNumber\": " + this.messageNumber + ",\n"
                + "  \"recipientCell\": \"" + (this.recipientCell != null ? this.recipientCell : "") + "\",\n"
                + "  \"messageBody\": \"" + safeBody + "\",\n"
                + "  \"messageHash\": \"" + (this.messageHash != null ? this.messageHash : "") + "\",\n"
                + "  \"deliveryStatus\": \"" + this.deliveryStatus + "\"\n"
                + "}";
    }

    // --- System Accessor Getters ---
    public String getMessageID() {
        return messageID;
    }

    public String getMessageHash() {
        return messageHash;
    }

    public String getDeliveryStatus() {
        return deliveryStatus;
    }

    // --- APPLICATION ENTRY EXECUTION POINT ---
    public static void main(String[] args) {
        System.out.println("=== Running Message1 Application Lifecycle Demo ===\n");

        // 1. Birth: Instantiate object
        Message1 testMessage = new Message1(1);

        // 2. Growth: Set data properties via validation
        testMessage.checkRecipientCell("+27821234567");
        testMessage.validateAndSetMessage("Welcome to the final submission program workflow!");

        // 3. Maturity: Process business rules
        testMessage.createMessageHash();
        testMessage.sentMessage(1);

        // 4. End-of-Life: Print reports before object is discarded from RAM
        System.out.println(testMessage.printMessages());
    }
} // This closing bracket must be the absolute last line of code in the file
