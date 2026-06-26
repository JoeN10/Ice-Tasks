/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.showcollege_icetask4;

/**
 *
 * @author lab_services_student
 */
public class ShowCollege_ICETASK4 {
    
   public static void showCollege_ICETASK4(){
     System.out.println("IIE Emeris RUIMSIG");
   }

   public static int calculateSum( int num1, int num2){
     return (num1 + num2);
   }
   
   public static int multiplyNumbers( int a, int b){
     return (a + b );

    }
    public static void main(){ 
      showCollege_ICETASK4();  
    
        int sum = calculateSum(5,6);
        
        System.out.println("Answer is:" + sum);
        
        int multi = multiplyNumbers(4,5);
                System.out.println(multi);
}
}