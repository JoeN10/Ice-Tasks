/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.decisionpractice3;

import javax.swing.JOptionPane;

/**
 *
 * @author lab_services_student
 */
public class DecisionPractice3 {

    public static void main(String[] args) {
       
           String input = JOptionPane.showInputDialog(" Enter your age");
         int age = Integer.parseInt(input); 
         if( age >= 18) {
            JOptionPane.showMessageDialog(null," You are eligible to vote");
             JOptionPane.showMessageDialog(null," Please proceed to registration");
             JOptionPane.showMessageDialog(null," Bring your ID document");
           }
         
    }
}
