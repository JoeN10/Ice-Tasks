/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.chatappexample;

/**
 *
 * @author lab_services_student
 */
import java.util.*;//import scanner class 


public class ChatAppExample {

    public static void main(String[] args) {
        
        
        
        Scanner input= new Scanner(System.in); //Creating objects of a type scanner 
        
        Login userlogin = new Login(); //Creating object user Login of type Login
        
        String name; 
        String Surname; 
        String username;
        boolean  isValid;
        
        
        System.out.println("Please enter the name");
        name = input.nextLine(); //this reads whatever the user is going to enter is going to be stored here 
        
        System.out.println("Please enter the surname");
        Surname = input.nextLine(); //this reads whatever the user is going to enter is going to be stored here 
        
     do {
         System.out.println(" Please enter your username");
         username= input.nextLine();
         
         isValid = userlogin.checkusernname(username);
         
         if(isValid){
             System.out.println("Username is not correctly formatted......");
         }
         
     }while(isValid);
        
     System.out.println("Username successfuly captured!!");
    
    }
        
        
        
        
       
        
        
       
    }
  
     
        Scanner input= new Scanner(System.in); //Creating objects of a type scanner 
        Login loginManeger = new Login(); //Creating object LoginManger for type Login
        
        String name;
        String Register; 
        String Login; 
        String Exit;
        String chooseoption;
        boolean  False;
  
        
       
        System.out.println("\n===== Pirates ChatApp =====");
         name = input.nextLine(); //this reads whatever the user is going to enter is going to be stored here 
         
        System.out.println("Please Register");
         Register = input.nextLine(); // this is wher ethe user is goint to register for the app
        
        System.out.println("Please login ");
         Login = input.nextLine(); // this is where the user logs in for the app
         
        System.out.println(" You may Exit");
         Exit = input.nextLine(); //the user may now exit the app
       
        System.out.print("Choose option: ");
        
 //this is where the registered users data is stored 
 

 static boolean loggedIn = False; //focuses on the login for the application
 
 static Message msg = null;//is the single handed message prompted by the user when entering the requirments needed.
   
 loggedIn = true;
    }