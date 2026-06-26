/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.decisionpractice2;

import javax.swing.JOptionPane;

/**
 *
 * @author lab_services_student
 */
public class DecisionPractice2 {

    public static void main(String[] args) {
        String input = JOptionPane.showInputDialog( " Enter your mark:");
           int mark = Integer.parseInt(input); 
           if( mark >= 50) {
               JOptionPane.showMessageDialog(null," You have passed");
            } 
             else if ( mark < 50){
                JOptionPane.showMessageDialog(null," You have failed");
           }
    }
}

  
         