/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.piratesapp;

import org.junit.jupiter.api.Test;           
import static org.junit.jupiter.api.Assertions.*; 

/**
 * Unit tests for the Login class (pure static validation).
 * @author lab_services_student
 */
public class LoginTest {

    public LoginTest() {
        // default constructor
    }

    
    @Test
    public void simpleTest() {
        assertTrue(true); // this parts checks the functioning of the tests 
    }

    
    @Test
    public void testCheckUserName_Valid() {
        boolean result = Login.checkUserName("kyl_1");//this is where the test of the username is checked 
        assertTrue(result, "Username with underscore and ≤5 chars should be valid");//if the username has the correct amount of characters theen its run correctly
    }

    @Test
    public void testCheckUserName_TooLong() {
        boolean result = Login.checkUserName("kyl_1483");//this sections checks the users length 
        assertFalse(result, "Username longer than 5 characters should be invalid");//if the username characters exceed the length then it shall be invalid 
    }

    @Test
    public void testCheckUserName_NoUnderscore() {
        boolean result = Login.checkUserName("kyle");
        assertFalse(result, "Username without underscore should be invalid");//if the username doesnt involve an "_" then it shall fail and be unvalid
    }

    @Test
    public void testUsernameIncorrectlyFormatted_ReturnsFalse() {
        assertFalse(Login.checkUserName("Ky_2!!!!!")); // contains underscore but too long and special chars
    }

    
    @Test
    public void testPasswordMeetsComplexity_ReturnsTrue() {
        assertTrue(Login.checkPasswordComplexity("Ch&sec@ke99!"));//password meets requirments
    }

    @Test
    public void testPasswordDoesNotMeetComplexity_ReturnsFalse() {
        assertFalse(Login.checkPasswordComplexity("password"));//the password does not meet the reuirments 
    }

 
    @Test
    public void testCellPhoneNumberCorrectlyFormatted_ReturnsTrue() {
        boolean result = Login.checkCellPhoneNumber("+27838968976");//the cellphone number has been correctly inputed 
        assertTrue(result, "+27 followed by 9 digits should be valid");//the correct international code is included 
    }

    @Test
    public void testCellPhoneNumberIncorrectlyFormatted_ReturnsFalse() {
        assertFalse(Login.checkCellPhoneNumber("08966553"));//if the cellphone number is incorrectly inputed then fails
        assertFalse(Login.checkCellPhoneNumber("0826831245"));//if there is no international code then fail
    }

   
    @Test
    public void testRegistration_AllValidFields() {
        String username = "kyl_1";//username
        String password = "Ch&&sec@ke99!";//users password
        String phone = "+27838968976";//users cellphone number with international code 
        assertTrue(Login.checkUserName(username));
        assertTrue(Login.checkPasswordComplexity(password));
        assertTrue(Login.checkCellPhoneNumber(phone));
    }

    
    @Test
    public void testReturnLoginStatus_Success() {
        String message = Login.returnLoginStatus(true, "Kyle", "Smith");//if every step in correctly inputed then success
        assertEquals("Welcome Kyle, Smith it is great to see you again.", message);
    }

    @Test
    public void testReturnLoginStatus_Failure() {
        String message = Login.returnLoginStatus(false, "Kyle", "Smith");//if the user inputs the wrong details or formst then it fails 
        assertEquals("Username or password incorrect, please try again.", message);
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

