/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.piratesapp;

import java.util.Random;
import org.json.JSONObject;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Represents a single message.
 * Uses a static array to store all messages (no collections).
 * Supports the unique 10 - digit ID.
 * It validates  the message length, message hash. 
 * Returns the total number of stored messages. 
 */
public class Message {
    
    //The fields that tract the messages  
    private String messageID;      // 10-digit random number 
    private int messageNumber;     // auto-incremented number (1,2,3...)
    private String recipient;      // the phone number that should include the international code +27
    private String messageText;    // the maximum length of 250 characters for the message
    private String messageHash;    // generated hash
    private String status;         // "sent", "stored", "disregarded" or "created"
    
    // ----- Static array storage -----
    private static Message[] allMessages;   // array to hold all messages
    private static int messageCount = 0;    // it stores all messages and prints 
    private static int totalMessagesSent = 0; // total messages sent (which aren't stored or disregarded)
    
    //---Additions: Static Array for seperate tracking ---
    //these are used by the main page to maintsin lists. 
    public static String[] sentMessages;
    public static String[] disregardedMMessages;
    public static String[] storedMessages;
    public static String[] messageHashes; 
    public static String[] messageIDs;
    public static int sentCount = 0;
    public static int disregardedCount = 0;
    public static int storedCount = 0;
    public static int hashCount = 0;
    public static int idCount = 0; 
    
    //----Initialising the following Arrays----
    public static void initPart3Arrays(int capacity){
        sentMessages = new String[capacity];
        disregardedMMessages = new String[capacity];
        storedMessages = new String[capacity];
        messageHashes = new String [capacity];
        messageIDs = new String[capacity];
        sentCount = 0;
        disregardedCount = 0;
        storedCount = 0; 
        hashCount = 0;
        idCount = 0; 
          
    }
  
    public static void initStorage(int capacity) {
        allMessages = new Message[capacity];
        messageCount = 0;
        totalMessagesSent = 0;
        initPart3Arrays(capacity); //this part initialises the part 3 arrays 
    }
    
   
    public Message(String recipient, String messageText, int messageNumber) {
        this.messageNumber = messageNumber;
        this.recipient = recipient;
        this.messageText = messageText;
        this.messageID = generateMessageID();//the 10 digit random number id 
        this.messageHash = createMessageHash();//the specific Hash 
        this.status = "stored.";
    }
    
    public boolean checkMessageID(){
        return messageID != null && messageID.length() == 10;
    }
    
    public static String[] getStoredMessageArray(){
        String[] result = new String[storedCount];
        for (int i = 0; i < storedCount; i ++){
            result[i] = storedMessages[i];
                    
        }
        return result;
    }
    
    public static String getHashBtID (String messageID){
        for(int i = 0; i < storedCount; i++){
            if(messageIDs[i].equals(messageID)){
                 return  messageHashes[i];
            }  
        }
        return null;
    }
    
   public static boolean deleteByHash(String hash){
       for (int i = 0; i < hashCount; i++){
           if(messageHashes[i].equals(hash)){
               //Delete from storedMessages array
               for(int j = i; j < storedCount - 1; j++){
                   storedMessages[j] = storedMessages[j + 1];
                }
               storedMessages[storedCount - 1] = null;
               storedCount--;
               
               //Delete from messageHashes array
               for(int j = i; j < hashCount - 1; j++){
                   messageHashes[j] = messageHashes[j + 1];
                }
                messageHashes[hashCount - 1] = null;
                hashCount--;
                
                // Delete from messageIDs array
                for(int j = i; j <idCount - 1; j++){
                    messageIDs[j] = messageIDs[j + 1];
                }
                messageIDs[idCount - 1] = null;
                idCount--;
                
                // Also delete from allMessages array (if stored)
                for(int j = 0; j < messageCount; j++){
                    if(allMessages[j] != null && allMessages[j].getMessageHash().equals(hash)){
                        for(int k = j; k < messageCount - 1; k++){
                            allMessages[k] = allMessages[k + 1];
                        }
                        allMessages[messageCount - 1] = null;
                        messageCount--;
                        break;
                    }
                }
                return true;
           }
       }
       return false;
   }
   
    
    public String checkRecipientCell() { //this validates the recipient cell phone number
        if (recipient == null) { //this part prints out success or error based on return message
            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
        if (Login.checkCellPhoneNumber(recipient)) {   // static method from Login
            return "Cell phone number successfully captured.";
        } else {
            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
    }
    
  
    public String createMessageHash() {
        // Extract first two digits of message ID
        String firstTwo = messageID.substring(0, 2);
        
        // Split message into words (by whitespace)
        String[] words = messageText.trim().split("\\s+");
        String firstWord = words.length > 0 ? words[0] : "";
        String lastWord = words.length > 1 ? words[words.length - 1] : firstWord;
        
        // Remove non-alphabetic characters from words (keep only letters)
        firstWord = firstWord.replaceAll("[^a-zA-Z]", "");
        lastWord = lastWord.replaceAll("[^a-zA-Z]", "");
        
        // Combine and convert to uppercase
        return (firstTwo + ":" + messageNumber + ":" + firstWord + lastWord).toUpperCase();
    }
    
    public String sentMessage(int choice){
        switch (choice){
            case 1: //send
                status = "sent"; //global counter
                totalMessagesSent++; //stores in static array
                addToStorage(); 
                return "Message successfully sent.";
            case 2: //Disregard
                status = "disregarded";
                return "Press 0 to delete the message.";
            case 3: //store
                status = "stored";
                addToStorage(); //store in static array
                storeMessageToJSON(); //Also save to Json File
                return "Message successfully stored. ";
            default:
                return "Invalid option.";
        }
    }
  
    private void addToStorage() { //It stores the message to the static array
        if (allMessages != null && messageCount < allMessages.length) {
            allMessages[messageCount] = this;
            messageCount++;
        }
    }
    
   
    public static String printMessages() { //formatted string of all stored message is returned
        if (allMessages == null || messageCount == 0) {
            return "No messages available.";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < messageCount; i++) {
            sb.append(allMessages[i].toString()).append("\n");
        }
        return sb.toString();
    }
    
    public static int returnTotalMessages() { //returns the totsl number of messages sent 
        return totalMessagesSent; //returns totsl  sent count 
    }
    
    private void storeMessageToJSON(){
        JSONObject jsonMsg = new JSONObject();  //Create a Json Object
        jsonMsg.put("messageID",messageID);
        jsonMsg.put("messageNumber",messageNumber);
        jsonMsg.put("recipient", recipient);
        jsonMsg.put("messageText",messageText);
        jsonMsg.put("messageHash",messageHash);
        jsonMsg.put("status",status);
        //Append to file (true = append mode)
        try (FileWriter file = new FileWriter("messages,json", true)){
            file.write(jsonMsg.toString() + "\n");
        } catch (IOException e){
            System.err.println("Error storing message: " + e.getMessage());
        }
    }
   
   
    private String generateMessageID() { //Generates the 10-digit number a string 
        Random rand = new Random();
        long id = 1_000_000_000L + (long)(rand.nextDouble() * 9_000_000_000L); //Generates a number between 1_000_000_000L and 9,999,999,999
        return String.valueOf(id);
    }
    
    @Override
    public String toString() {
        return "Message ID: " + messageID +
               "\nMessage Hash: " + messageHash +
               "\nRecipient: " + recipient +
               "\nMessage: " + messageText +
               "\nStatus: " + status;
    }
    
    public static int getStoredCount(){
        return storedCount;
    }
    
    
    // ----- Getters for testing -----
    public String getMessageID() { return messageID; }
    public String getMessageHash() { return messageHash; }
    public String getRecipient() { return recipient; }
    public String getMessageText() { return messageText; }
    public String getStatus() { return status; }
}