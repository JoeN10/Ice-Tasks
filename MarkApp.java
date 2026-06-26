/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.markapp;

/**
 *
 * @author lab_services_student
 */
import javax.swing.*;

public class MarkApp {

    public static void main(String[] args) {
        
        String input = JOptionPane.showInputDialog("Enter your marks");
        int mark = Integer.parseInt(input); //Convert string into an integer 
        
        if(mark  >=50){ 
            JOptionPane.showMessageDialog(null, "Invalid");
        }
        if(mark  > 100 || mark <=0){ 
            JOptionPane.showMessageDialog(null, "You passed");
       
        }
        else JOptionPane.showMessageDialog(null, "Failed:");
        
}
    
}