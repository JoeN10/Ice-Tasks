package com.mycompany.piratesapp;

import java.util.regex.Pattern;

/**
 * Pure validation class – does NOT store user data.
 * All methods are static or work on parameters only.
 */
public class Login {

    // This validates the username 
    public static boolean checkUserName(String username) {
        return username != null && username.contains("_") && username.length() <= 5;
    }

    // This checks the password complexity 
    public static boolean checkPasswordComplexity(String password) {
        if (password == null || password.length() < 8) return false; //print false if short 
        boolean hasUpper = false, hasDigit = false, hasSpecial = false;
        for (char c : password.toCharArray()) { //loops through each character 
            if (Character.isUpperCase(c)) hasUpper = true; //the uppercase found 
            else if (Character.isDigit(c)) hasDigit = true; //the digit found
            else if (!Character.isLetterOrDigit(c)) hasSpecial = true; //the special character 
        }
        return hasUpper && hasDigit && hasSpecial; //it returns all three requirements 
    }

    // Runs through the phone number (static, reusable)
    public static boolean checkCellPhoneNumber(String phone) {
        return phone != null && Pattern.matches("^\\+27[0-9]{9}$", phone);
    }

    //This provides the users login credentials 
    public static boolean loginUser(String storedUsername, String storedPassword, String enteredUsername, String enteredPassword) {
        return storedUsername.equals(enteredUsername) && storedPassword.equals(enteredPassword);
    }

    //If the login in correct or incorrect then this part prints out the message 
    public static String returnLoginStatus(boolean success, String firstName, String lastName) {
        if (success) {
            return "Welcome " + firstName + ", " + lastName + " it is great to see you again.";//if successful then it shall print out success
        } else {
            return "Username or password incorrect, please try again.";//if its unsuccessful then it shall print unsuccessful message 
        }
    }
}