/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.companyname;

/**
 *
 * @author lab_services_student
 */
/*
How to create the blueprint class
step 1:  create the class --> blueprint 
       (contains ALL variables  the object should have  + all methods the object  can use )
step 2: add Instance variables  --> belong to each object created  from the class 
       (each object will have  its's own unique value)
step 3: add static variables (if you have any) -->  variables that belong  to the class 
       ( same value for every  object)
step 4: add methods 
*/
public class CompanyName {
    
    private String  empName;
    private int empNum;  
    //static variable, only 1 copy exits for every object 
    static String CompanyName; 
    
    //set methods to allow us to change values
    //remove STATIC from method name if the method belong to an object 
    
    public void setName( String eName){
        empName = eName; //adds eName data to the colum empName which is the ionstance variable 
    }
    
    public void setID(int empID){
        empNum = empID; //add empID data to the colum empNum
    }
    
    //get methods allow us to retrieve/ read values 
    //remove Static from methos name if the method belong to an object 
    public String getName(){
        return empName; 
        
    }
    
    public int getID(){
        return empNum; 
    
    }
    
    
    
    
    
    
    
    public static void main(String[] args) {
        System.out.println("Hello World!");
    }
}
