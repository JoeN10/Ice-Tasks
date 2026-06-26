/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.arrays;

/**
 *
 * @author lab_services_student
 */
public class Arrays {

    public static void main(String[] args) {
        //1. it declares and initializes the array/variable 
          int[] myintegers = {10,20,30,40,50};
          
        //2. Print all the elemnts in the array
          System.out.println("Array elements: ");
          for(int i = 0; i < myintegers.length; i++){
              System.out.print(myintegers[ i ] + " ");
              
          }
          
          System.out.println();
          
        //3. Calculate and print the sum of all the elements in an array 
          int sum = 0; 
           for(int i = 0; i < myintegers.length; i++){
               sum +=myintegers[i];//same as sum = sum + myinteger[i]
              
           }
           System.out.println("Sum of all elements : "+ sum);
           
      
          
    }
       
    }

