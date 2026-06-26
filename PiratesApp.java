/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.piratesapp;

import java.util.Scanner;
import org.json.JSONObject;
import org.json.JSONArray;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.io.IOException;


/**
 * This is the main branch of the application.
 * This main branch is the combination of registration,login, messaging, and stores message management. 
 * Based on registration, login and user inputting messages for the application.
 * This concludes by storing data and display task report 
 */
public class PiratesApp {

    private static Scanner input = new Scanner(System.in);   // global scanner
    // ---- user data stored locally (moved from Login) ----
    private static String registeredFirstName; //Users firstname 
    private static String registeredLastName; //Users lastname
    private static String registeredUsername; //the name chosen by the user
    private static String registeredPassword; //The users chosen password 
    private static String registeredPhone; //Users cell phone number 
    
    //---- Arrays added with (no hard coding)----
    private static String[] sentMessages; //this contains the total amount of messages sent 
    private static String[] disregardedMessages; //this contains total disregarded messages 
    private static String[] storedMessages; //contains all stored messages from (JSON file)
    private static String[] messageHashes; //consists of the message hashes 
    private static String[] messageIDs; //consists of the message IDs 
    private static int sentCount = 0;//Counts the number of sent messages 
    private static int disregardedCount = 0;//counts the numbers of diregarded messages
    private static int storedCount = 0;//counts for the number of stored messages 
    private static int hashCount = 0;//counts for the number of hashs
    private static int idCount = 0;//counts for the number of message IDs
    
    
    
    //---Additions:Test data for unit tests ---
    private static final String[] TEST_RECIPIENTS = {//Array of test recipient phone numbers 
        "+27834557896", //valid recipient 
        "+27838884567",// valid recipient 
        "+27834484567",//valid recipient
        "0838884567",//invalid recipient (missing +27)
        "+27838884567"//same as message 2 recipient 
    };
    private static final String[] TEST_MESSAGES = {//Array of test message texts
        "Did you get the cake?", //Message 1 content 
        "Where are you? You are late! I have asked you to be on time.",//Messages counter 2
        "Yohoooo, I am at your gate.",//Message counter 3
        "It is dinner time !",//Message counter 4
        "ok, I am leaving without you."//Message counter 5
    };
    public static final String[] TEST_FLAGS ={//Array of test flags (Action from each message)
        "Sent", //1st message sent
        "Stored",//2nd message stored
        "Disregard",//3rd message disregarded
        "Sent",//4th message sent
        "Stored"//5th message stored 
    };

    public static void main(String[] args) {
        // ---- Registration and Login ----
        registerAndLogin();

        // if login failed, exit
        if (!isLoggedIn()) {
            System.out.println("Exiting application.");
            input.close();
            return;
        }

        // ---- Welcome message (already printed in login) ----
        System.out.println("\nWelcome to PiratesApp.");

        // ---- Ask how many messages the user wants to send ----
        System.out.print("\nHow many messages would you like to send? ");
        int numMessages = input.nextInt();
        input.nextLine(); // consume newline

        // ---- Initialise static array in Message class ----
        Message.initStorage(numMessages);
        initialiseArrays(numMessages);
        
        //---Part 3 Additions: Populates arrays with test data ---
        populateTestData();
        
        //---Part 3 Addition: Reads the stored messages from the JSON file ---
        readStoredMessagesFromJSON();

       
        // ---- Main Menu Loop ----
        boolean running = true; //Flag to control the menu loop
        while (running) {//Continue until user chooses to quit 
            System.out.println("\n--- Menu ---");//Displays menu header 
            System.out.println("1) Send Messages");//user can send new messages 
            System.out.println("2) Show recently sent messages (Coming Soon)");//placeholder 
            System.out.println("3) Quit");//user can exit the app
            System.out.println("4) Stored Messages (Managed stored messages)");//the new added line 
            System.out.print("Choose an option: ");//Asks user for to choose 
            String choice = input.nextLine().trim();

            switch (choice) {
                case "1":// Send Messages
                    sendMessages(numMessages);
                    break;
                case "2"://Shows recently sent messages 
                    System.out.println("Coming Soon");
                    break;
                case "3"://this is where the user exit or quit
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                case "4":
                    storedMessageMenu(); //new
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
        input.close(); //Closes scanner when the program closes 
    }

    //----Part 3 Additions: Initialising all of the Arrays----
    private static void initialiseArrays(int capacity){
        sentMessages = new String[capacity]; //Creates a new array for sent messages 
        disregardedMessages = new String[capacity]; //Creates new array for disregarded messages 
        storedMessages = new String[capacity];//Creates a new array for stored messages  
        messageHashes = new String[capacity];//Creates a new array formessage hashes  
        messageIDs = new String[capacity];//Creates a new array for messageIds 
        sentCount = 0;//Resets Sent counter
        disregardedCount = 0;//Resets Disregarded count
        storedCount = 0;//Resets Stored count 
        hashCount = 0;//Resets Hash count
        idCount = 0;//Resets ID  count
        
    }
    
    //---Part 3 Additions: Populate test data ----
    private static void populateTestData(){
        System.out.println("\n--- Populating test data ---"); //Display status message
        for(int i = 0; i < TEST_RECIPIENTS.length; i++){ //Loop through each test message
            String recipient = TEST_RECIPIENTS[i]; //Get recipient for current  
            String messageText = TEST_MESSAGES[i];
            String flag = TEST_FLAGS[i];
            
            Message msg = new Message(recipient, messageText, i + 1); //Creates 
            
            if(flag.equalsIgnoreCase("Sent")){
                msg.sentMessage(1);
                addToSentArray(msg);
            } else if (flag.equalsIgnoreCase("Stored")){
                msg.sentMessage(3);
                addToStoredArray(msg);
            } else if (flag.equalsIgnoreCase("Disregard")){
                msg.sentMessage(2);
                addToDisregardedArray(msg);
            }
            
            addToHashArray(msg.getMessageHash());
            addToIDArray(msg.getMessageID());
        }
        System.out.println("Test data populated successfully.");
    }
    
    private static void addToSentArray(Message msg){
        if (sentCount < sentMessages.length){ //Check if there is a space in the array
            sentMessages[sentCount] = "Recipient: " + msg.getRecipient() + 
                                      "| Message: " + msg.getMessageText() +
                                      "| Hash: " + msg.createMessageHash();
            sentCount++;
        }
    }
    
    private static void addToDisregardedArray(Message msg){ //Check if there is space
        if (disregardedCount < disregardedMessages.length){
            disregardedMessages[disregardedCount] = "Recipient: " + msg.getRecipient()+
                                                    "| Message: " + msg.getMessageText();
            disregardedCount++;
        }
    }
    
      private static void addToStoredArray(Message msg){ //Check if there id space
        if(storedCount < storedMessages.length){
            storedMessages[storedCount] = "Recipient: " + msg.getRecipient() +
                                          "| Message: " + msg.getMessageText() +
                                          "| Hash: " + msg.getMessageHash();
            storedCount++;
        }
    }
    private static void addToHashArray(String hash){ 
        if(hashCount < messageHashes.length){ //Check if there is space
            messageHashes[hashCount] = hash; //Add the hash to the array
            hashCount++; //Increment the hash counter 
        }
    }
    
    private static void addToIDArray(String id){
        if (idCount < messageIDs.length){ //Check if there is space
            messageIDs[idCount] = id; //Add the ID to array
            idCount++; //Increment to the ID number 
        }
    }
    
    //---Addition : Stored Messages Menu ---
    private static void storedMessageMenu(){
        boolean back = false; 
        while (!back){
            System.out.println("\n--- Stored Messages Menu---"); //Displays menu header
            System.out.println("a) Display sender and recipient of all stored messages"); //Option A
            System.out.println("b) Display the longest stored message"); //Option B
            System.out.println("c) Search for a message ID and display recipient + message"); //Option C
            System.out.println("d) Search all messages for a particular recipient"); //Option D
            System.out.println("e) Delete a message using the message hash"); //Option E
            System.out.println("f) Display a full report of all stored messages"); //Option F
            System.out.println("g) Back to main menu"); //Option G
            System.out.print("Choose an option: "); //Prompt user
            String option = input.nextLine().trim().toLowerCase(); //Read and convert to lowercase
            
            switch (option){ //Handle each option
              case "a": //Display sender and recipient
                  displaySenderAndRecipient();
                  break;
              case "b": //Display longest message
                  displayLongestMessage();
                  break;
              case "c": //Search by nessage ID
                  searchByMessageID();
                  break;
              case "d": //Search by recipient
                  searchByRecipient();
                  break;
              case "e": //Delete by hash
                  deleteByHash();
                  break;
              case "f": //Display full report 
                  displayFullReport();
                  break;
              case "g": //Back to main menu
                  back = true;
                  break;
              default: //Invalid option
                  System.out.println("Invalid option. Try again.");
                  
            }
            
        }
    }
    
    /**
     * Displays the sender and recipient of all stored messages 
     */
    private static void displaySenderAndRecipient(){ //display header
        System.out.println("\n--- Sender and Recipient of Stored Messages---");
        if(storedCount == 0 ){ //Check if there are no stored messages
            System.out.println("No Stored Messages.");
            return;
        }
        for (int i = 0; i < storedCount;  i++){
            System.out.println((i + 1) + " ." + storedMessages[i]);
        }
    }
    
    private static void  displayLongestMessage(){ 
        System.out.println("\n--- Longest Stored Message ---"); //Display header
        if(storedCount == 0){ //Check if there are no stored messages 
            System.out.println("No stored messages.");
            return; //Exit method 
        }
        String longest = ""; //Variable to track the longest message 
        for (int i = 0; i < storedCount; i++){ //Loops through the stores messages 
            String msg = storedMessages[i]; //the string message
            int start = msg.indexOf("Message: ") + 9; //Find where "Message:" starts (9 characters after)
            int end = msg.indexOf("| Hash:"); //Find where "Hash:" starts
            if (end > start){ //If both indicates are valid
                String messageText = msg.substring(start, end); //Extract the message text
                if(messageText.length()> longest.length()){ //If this message is longer
                    longest = messageText; //Store is at the longest 
                }
            }
        }
        System.out.println("Longest message: \"" + longest +"\""); //Display the longest message 
    }
    
    private static void searchByMessageID(){
        System.out.print("\nEnter Message ID to sarch: "); //Enter user for ID 
        String searchID = input.nextLine().trim();
        boolean found = false;
        for(int i = 0; i < idCount; i++){
            if(messageIDs[i].equals(searchID)){
                System.out.println("Recipient:" + extractRecipient(storedMessages[i]));
                System.out.println("Message: " + extractMessage(storedMessages[i]));
                
                found = true;
                break;
                
            }
        }
        if(!found){
            System.out.println("Message ID not found.");
        }
    }
    
    private static void searchByRecipient(){
        System.out.print("\nEnter recipient phone number: ");
        String searchRecipient = input.nextLine().trim();
        boolean found = false;
        System.out.println("\n--- Messages for" + searchRecipient + "---");
        for(int i = 2; i < storedCount; i++){
            if(storedMessages[i].contains(searchRecipient)){
                System.out.println(storedMessages[i]);
                found = true;
            }
        }
        if(!found){
            System.out.println("No messages found for this recipient.");
        }
    }
    
    private static void deleteByHash(){ 
        System.out.print("\nEnter Message Hash to delete: "); //ASK user for hash
        String searchHash = input.nextLine().trim();
        boolean found = false; //Flag  to track if found 
        for(int i = 0; i < hashCount; i++){
            if(messageHashes[i].equals(searchHash)){
                String deletedMessage = storedMessages[i];
                //shifts array elemets to the left 
                for(int j = i; j < storedCount - 1; j++){
                    storedMessages[j] = storedMessages[j + 1];
                }
                storedMessages[storedCount - 1] = null;
                storedCount--;
                System.out.println("Message: \"" + extractMessage(deletedMessage)+ "\" successfuly deleted."); //Display success
                found = true; //Set found flag 
                break; //Exit loop
            }
        }
        if(!found){ //If not found 
            System.out.println("Message hash not found."); //Display message 
        }      
    }
    
    /**
     * Display a full report for the stored messages with hash, recipient, and message.
     */
    private static void displayFullReport(){
        System.out.println("\n--- Full Report of stored Messages ---");
        if(storedCount ==0){
            System.out.println("No stored messages.");
            return;
        }
        System.out.println("Message Hash | Recipient | Message");
        System.out.println("------------------------------------");
        for(int i =0; i < storedCount; i++){
            String hash = extractHash(storedMessages[i]);
            String recipient = extractRecipient(storedMessages[i]);
            String message = extractMessage(storedMessages[i]);
            System.out.println(hash + " | " + recipient + " | " + message);
        
        }
    } 
    
    private static String extractRecipient(String msg){
        int start = msg.indexOf("Recipient: " + 11); //Find start or recipient 
        int end = msg.indexOf(" |Message:"); //Find end of recipient 
        return msg.substring(start,end); //Extract and return recipient 
    }
    
    private static String extractMessage(String msg){
        int start = msg.indexOf("Messaget: " + 11); //Find start of message
        int end = msg.indexOf(" | Hash:"); //Find end of message
        return msg.substring(start,end); //Extract and return message
    }
    
     private static String extractHash(String msg){
        int start = msg.indexOf("Hash: ") + 6; //Find start of hash
        return msg.substring(start); //Extract and return hash
    }
     
    private static void readStoredMessagesFromJSON(){
        try{ 
            String content = new String(Files.readAllBytes(Paths.get("messages.json"))); //Read entire file content 
            String[] lines = content.split("\n"); //Split content into lines 
            int jsonCount = 0;
            for(String line : lines){ //Loop through each line 
                if(line.trim().isEmpty())continue; //Skip empty line 
                JSONObject json = new JSONObject(line); //Parse JSON file 
                String recipient = json.getString("recipient");
                String messageText = json.getString("messageText");
                String messageHash = json.getString("messageHash");
                String messageID = json.getString("messageID");
                
                if(storedCount < storedMessages.length){ //Check if there is space
                    storedMessages[storedCount] = "Recipient: " + recipient +
                                                  " | Message: " + messageText + 
                                                  " | Hash: " + messageHash;
                    storedCount++;
                } 
                //Add to IDs array
                if (hashCount < messageHashes.length){
                    messageHashes[hashCount] = messageHash;
                    hashCount++;
                }
                if (idCount < messageIDs.length){
                    messageIDs[idCount] = messageID;
                    idCount++;
            }
            jsonCount++;
        }
        System.out.println("Loaded" + jsonCount + " stored messages from JSON files.");
        
     } catch (IOException e){ //Display success
        System.out.println("NO JSON file found or error reading it."); //Display error
       }
    }
    
    private static void sendMessages(int numMessages){
        int sent = 0;
        while (sent < numMessages){
          System.out.println("\n-- Message" + (sent + 1) + " of " + numMessages + " ---");
          String recipient;
          boolean validRecipient;
          do{ 
              System.out.print("Enter recipient cell number (+ 27 followed by 9 digits): ");
              recipient = input.nextLine();
              validRecipient = Login.checkCellPhoneNumber(recipient);
              if(!validRecipient){
                  System.out.println("Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.");
                  
              }
          } while (!validRecipient);
          
          String messageText;
          do{
              System.out.print("Enter your message (max 250 characters): ");
              messageText = input.nextLine();
              if(messageText.length() > 250){
                  int excess = messageText.length() - 250;
                  System.out.println("Message exceeds 250 characters by " + excess + "; please reduce the size.");
               } else {
                  System.out.println("Message ready to send.");
                  break;
              }
          }while (true);
          
          Message msg = new Message(recipient, messageText, sent + 1);
          
          System.out.println("\nWhat would you like to do?");
          System.out.println("1. Send Message"); //Option 1
          System.out.println("2. Disregard Message"); //Option 2
          System.out.println("3. Store Message to send later"); //Option 3
          System.out.print("Choice: "); //Allow user to choose option 
          int action = input.nextInt(); //Read action choice 
          input.nextLine();
          
          String result = msg.sentMessage(action);
          System.out.println(result);
          
          if(action == 1){
              addToSentArray(msg);
              
          } else if (action == 2){
              addToDisregardedArray(msg);
              
          } else if (action == 3) {
              addToStoredArray(msg);
          }
          addToHashArray(msg.getMessageHash());
          addToIDArray(msg.getMessageID());
          
          if(action == 1 || action == 3){
              System.out.println("\n--- Message Details ---");
              System.out.println(msg);
          }
          sent++;
        }
        System.out.println("\nTotal numbr of messages sent:" + Message.returnTotalMessages());
    }
    private static void registerAndLogin() {
        // ---- Registration Phase ----
        System.out.println("=== Registration ===");
        System.out.print("First name: ");
        registeredFirstName = input.nextLine(); //this part stores the first name
        System.out.print("Last name: ");
        registeredLastName = input.nextLine(); // this Stores the last name 

        String username, password, phone;
        boolean isValid;

        // Username validation
        do {
            System.out.print("Username (underscore, max 5): ");
            username = input.nextLine();
            isValid = Login.checkUserName(username); //calls the static validation method 
            if (!isValid) { //this phase prints the error message from the assignment 
                System.out.println("Username is not correctly formatted. Please ensure that the username contains an underscore (_) and is no more than five characters in length.");
            }
        } while (!isValid);
        registeredUsername = username;
        System.out.println("Username successfully captured");

        // Password validation
        do {
            System.out.print("Password (min 8 chars, 1 capital, 1 digit, 1 special): ");
            password = input.nextLine();
            isValid = Login.checkPasswordComplexity(password);
            if (!isValid) {
                System.out.println("Password is not correctly formatted. Please ensure that the password contains at least eight characters, a capital letter, a digit, and a special character.");
            }
        } while (!isValid);
        registeredPassword = password;
        System.out.println("Password successfully captured!");

        // Phone validation
        do {
            System.out.print("Cell phone number (+27 followed by 9 digits): ");
            phone = input.nextLine();
            isValid = Login.checkCellPhoneNumber(phone);
            if (!isValid) {
                System.out.println("Cell phone number incorrectly formatted or does not contain international code.");
            }
        } while (!isValid);
        registeredPhone = phone;
        System.out.println("Cell phone number successfully added!");
        System.out.println("User successfully registered.");

        // ---- Login Phase ----
        System.out.println("\n-- Login --");
        String loginUser, loginPass;
        boolean loginSuccess;
        do {
            System.out.print("Username: ");
            loginUser = input.nextLine();
            System.out.print("Password: ");
            loginPass = input.nextLine();
            loginSuccess = registeredUsername.equals(loginUser) && registeredPassword.equals(loginPass); //Compare entered credentials with the stored ones 
            if (!loginSuccess) {
                System.out.println("Username or password incorrect, please try again.");
            }
        } while (!loginSuccess);
        System.out.println(Login.returnLoginStatus(true, registeredFirstName, registeredLastName));
    }

    // helper to know if login succeeded
    private static boolean isLoggedIn() {
        // after successful login, we know the user is logged in
        // we could use a flag, but simply checking that we have a stored username works
        return registeredUsername != null && !registeredUsername.isEmpty();
    }

}