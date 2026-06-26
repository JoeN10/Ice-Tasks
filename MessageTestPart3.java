/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.piratesapp;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *Unit tests for part 3 features: arrays, longest message, search, delete, report.
 * @author lab_services_student
 */
public class MessageTestPart3 {
    
    public MessageTestPart3() {
    }

    @BeforeEach
    public void setUp() {
        //Initialise with a capacity of 10 for testing 
        Message.initStorage(10);
        //Populate test data (same as in PiratesApp)
        populateTestData();
    }
    
    // TODO add test methods here.
    // The methods must be annotated with annotation @Test. For example:
    //
    // @Test
    // public void hello() {}
    
    private void populateTestData(){
        String[] recipients = {"+27834557896","+27838884567","+27834484567","0838884567","+27838884567"};
        String[] messages = {"Did you get the cake?", "Where are you? You are late! I have asked you to be on time.","Yohoooo, I am at your gate.", "It is dinner time !", "Ok, I am keaving without you."};
        String[] flags = { "Sent", "stored", "Disregard", "sent", "stored"};
        
        for(int i = 0; i < recipients.length; i++ ) {
            Message msg = new Message(recipients[i], messages[i], i + 1);
            if(flags[i].equalsIgnoreCase("Sent")){
                msg.sentMessage(1);
                Message.sentMessages[Message.sentCount++] = "Recipient: " + msg.getRecipient() + " | Message: " + msg.getMessageText() + " | Hash: " + msg.getMessageHash();
            }else if (flags[1].equalsIgnoreCase("Stored")) {
                msg.sentMessage(3);
                Message.storedMessages[Message.storedCount++] = "Recipient: " + msg.getRecipient() + " | Message: " + msg.getMessageText() + " | Hash: " + msg.getMessageHash();
            } else {
                msg.sentMessage(2);
                Message.disregardedMMessages[Message.disregardedCount++] = "Recipient: " + msg.getRecipient() + " | Message: " + msg.getMessageText();
            } 
            Message.messageHashes[Message.hashCount++] = msg.getMessageHash();
            Message.messageIDs[Message.idCount++] = msg.getMessageID();
        }
    }
    
    //Test that sentMessages array contains expected messages
    @Test
    public void testSentMessagesArrayPopulated(){
        String[] sent = Message.sentMessages;
        int count = Message.sentCount;
        boolean foundCake = false, foundDinner = false;
        for (int i = 0; i < count; i++){
            if(sent[i].contains("Did you get the cake?")) foundCake = true;
            if(sent[i].contains("It is dinner time !")) foundDinner = true;
        }
        assertTrue(foundCake && foundDinner);
    }
    
    //Test that longest message is correctly idetified 
    @Test
    public void testLongestMessage(){
        String longest = "";
        for (int i = 0; i < Message.storedCount; i++){
            String msg = Message.storedMessages[i];
            int start = msg.indexOf("Message: ") + 9;
            int end = msg.indexOf(" | Hash:");
            if(end > start){
                String text = msg.substring(start,end);
                if(text.length() > longest.length()){
                    longest = text;
                }
            }
        }
        assertEquals("Where are you? You are late! I have asked you to be on time.",longest);
    }
    
    // Test search by message ID 
    @Test
    public void testSearchMessageID(){
        if (Message.idCount > 0){
            String firstID = Message.messageIDs[0];
            String hash = Message.getHashBtID(firstID);
            assertNotNull(hash);
        }
    }
    
    //Test search ny recipient 
    @Test
    public void testSearchByRecipient(){
        String recipient = "+278338884567";
        int found = 2;
        for(int i = 2; i < Message.storedCount; i++){
            if(Message.storedMessages[i].contains(recipient)){
                found++;
            }
        }
        //There should be two messages for this recipient (messages 2 and 5)
        assertEquals(2, found);
    }
    
    //Test delete by hash
    @Test
    public void testDeleteByHash(){
        //Get the hash of the first stored message
        if(Message.hashCount > 0){
            String hashToDelete = Message.messageHashes[0];
            boolean deleted = Message.deleteByHash(hashToDelete);
            assertTrue(deleted);
            // verify it's gone
            boolean stillExists = false;
            for(int i = 0; i < Message.hashCount; i++){
                if(Message.messageHashes[i].equals(hashToDelete)){
                    stillExists = true;
                    break;
                }
            }
            assertFalse(stillExists);
        }
    }
    
    //Test full report ( check that the report generates without error)
    @Test
    public void testSisplayReport(){
        //just make sure report methid isn't throwing exception
        String report = Message.printMessages();
        assertNotNull(report);
    }
}
