/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.dialogbox2;

import javax.swing.JOptionPane;

/**
 *
 * @author lab_services_student
 */
public class DialogBox2 {

    public static void main(String[] args) {
         
        
        JOptionPane.showMessageDialog(null, "Before pressing ok think of a number between 1 to 10");
        JOptionPane.showMessageDialog(null, "the number is " + (1+ (int)(Math.random()*10)));
    }
}
