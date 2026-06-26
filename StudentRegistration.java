/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.studentregistration;

/**
 *
 * @author lab_services_student
 */
public class StudentRegistration {

    public static void main(String[] args) {
        
        String Studentname = " Sandile";
        int Studentnumber = 10479942;
        double Coursefee = 4500.00;
        boolean isRegisted = true; 
        final double REGISTRATION_FEE = 200.00;
        double total_amount = Coursefee + REGISTRATION_FEE;
        
        //Displaying Output 
        System.out.println("My Studentname :" + Studentname);
        System.out.println("My Studentnumber : ST" + Studentnumber);
        System.out.println("My Coursefee :" + Coursefee);
        System.out.println("My isRegistered :" + isRegisted);
        System.out.println("My REGISTRATION_FEE :" + REGISTRATION_FEE);
        System.out.println("My total_amount :" + total_amount);
        
        
    }
}
