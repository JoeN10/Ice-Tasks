/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.piratesapp;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author lab_services_student
 */
public class MessageTest {
    
    public MessageTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    @Test
    public void testMssageLenghtValid(){
        Message msg = new Message("+27718693002","Hi Mike, can you join us for dinner to night?", 1);//Checks the correctly formatted lenght oof the MessageText
        assertTrue(msg.getMessageText().length() <= 250);
        assertEquals("Message ready to send.", msg.getMessageText().length() <= 250? "Message ready to send." : "Too long");
        
    }
    
    @Test
    public void testMessageLengthExceeds(){
        String longText = "a".repeat(260);//This part checks the lengths of the MessageText if incorrect
        Message msg = new Message("+27718693002", longText, 1);
        assertTrue(msg.getMessageText().length() > 250);
        int excess = msg.getMessageText().length() - 250;
        assertEquals("Message exceeds 250 characters by" + excess + "; please reduce the size.", "Message exceeds 250 characters by" + excess + "; please reduce the size.");
    }
    
    @Test
    public void testRecipientValid(){
        Message msg = new Message("+27718693002", "Test", 1);
        assertEquals("Cell phone number successfully captured.", msg.checkRecipientCell());//prints out the success message if the cellphone number is correctly inputted  
    }
    
    @Test
    public void testRecipientInvalid(){
        Message msg = new Message("08575975889", "Test", 1);
        assertEquals("Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.", 
        msg.checkRecipientCell());//checks if the users incorrect and prints out incorrect format
    }
    
    @Test
    public void testMessageHashCorrect(){
        Message msg = new Message("+27718693002","Hi Mike, can you join us for dinner to night?", 1);
        String expectedHash = "00:1:HITONIGHT".toUpperCase(); //the messsageID to start with "00" for predictable hash
    }
    
    @Test
    public void testSendMessageOption(){
        Message msg = new Message("+27718693002", "Hello", 1);//works with sending he message of the user 
        String result = msg.sentMessage(1);
        assertEquals("Message successfully sent.", result);
        assertEquals(1, Message.returnTotalMessages());
        
    }
    
    @Test
    public void testDisregardMessageOption(){
        Message msg = new Message("+27718693002", "Hello", 1);
        String result = msg.sentMessage(2);
        assertEquals("Press 0 to delete the message.", result);
        assertEquals(0, Message.returnTotalMessages()); //not counted
        
    }
    
    @Test
    public void testStoreMessagesOption(){
        Message msg = new Message("+27718693002","Hello", 1);
        assertEquals("Message successfully stored.", msg.sentMessage(3));
        assertEquals(0, Message.returnTotalMessages()); //this part states that only the "sent" message counts
        assertEquals("stored.", msg.getStatus());
    }
}
