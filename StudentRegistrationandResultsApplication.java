/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.studentregistrationandresultsapplication;

/**
 *
 * @author lab_services_student
 */
import javax.swing.*;

public class StudentRegistrationandResultsApplication {

    public static void main(String[] args) {
        
        String name; //Declare the variable name as a string
        name = JOptionPane.showInputDialog(" Enter your name :");
        JOptionPane.showMessageDialog(null, "Hello " + name);
        
        String input = JOptionPane.showInputDialog("Enter your marks");
        int mark = Integer.parseInt(input); //Convert  the string into an integer 
        
        if(mark >=50){ 
            JOptionPane.showMessageDialog(null, "Invalid");
        }
        else if(mark  > 100 || mark <=0){ 
            JOptionPane.showMessageDialog(null, "You passed");
       
        }
        else if(mark < 50){ 
            JOptionPane.showMessageDialog(null, "Failed:");
        }
       
    }
}
