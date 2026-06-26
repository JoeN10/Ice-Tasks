/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.shoppingcalculator;

/**
 *
 * @author lab_services_student
 */

import java.util.Scanner; // allows us to take in input from a user 
import javax.swing.JOptionPane;

public class ShoppingCalculator {
//contains values that dont change 
    public static void main(String[] args) {
        //creating an object that allows us to take input 
        Scanner myKeyboard = new Scanner(System.in); //myKeyBoard is a variable name 
       
       String item_name ;
       double item_price;
       int Quantity_purchased;
       /*
       //asking user for inputs, 
       System.out.println("Enter the item name youwant to purchase");
       item_name = myKeyboard.nextLine();//asking the user to input and storin g it in a variable 
       
       System.out.println("Enter the item peice");
       item_price = myKeyboard.nextDouble();
       
       System.out.println("Enter the quantity purchased");
       Quantity_purchased = myKeyboard.nextInt();
       
       //JOptionPane.showMessageDialog(null,item_name + item_price + Quantity_purchased);
       
       //ISSUE TO SOLVE 
       System.out.println("Enter a String");
       String myS = myKeyboard.nextLine();
       
       System.out.println("Enter an int");
       int myInt = myKeyboard.nextInt();//GETTING RID OF THE ENTER KEY  BEFORE I ASK FOR THE STRING
       
       System.out.println("Enter a string");
       String myS2 = myKeyboard.nextLine();
       */
      
       //accepting input from a dialog box 
       String name = JOptionPane.showInputDialog(null,"Enter your name");
       
        
  
         
}
     
}


