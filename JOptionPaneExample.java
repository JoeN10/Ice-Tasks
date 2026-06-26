/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.joptionpaneexample;


/**
 *
 * @author lab_services_student
 */
import javax.swing.*;  //import javax.swing.package to use JOptionPane class
public class JOptionPaneExample {

    public static void main(String[] args) {
       
        String name; //Declaring variable name as a string
        
        name = JOptionPane.showInputDialog(" Enter your name :");
        
        JOptionPane.showMessageDialog(null, "Hello " + name);
    }
}
