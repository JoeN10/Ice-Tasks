/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sumopositivenumbers;

/**
 *
 * @author lab_services_student
 */
import java.util.*; //Import scanner class 
public class SumOPositiveNumbers {

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        int sum =0;
        int number;
        
        System.out.println("Enter postive numbers (enter a negative number to stop):");
        
        while(true){
            
            System.out.print("Enter a number:");
            number = scanner.nextInt();
            
            if(number<0){
                break;//exits the loop from the negative input 
            }else {
                sum += number;//Adds the postive number to the total 
            }
        }
        
        
        System.out.println("Sum of all postive numbers entered:" + sum);
        scanner.close();
        
        
        
       
    }
}
