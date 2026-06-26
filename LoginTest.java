/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.chatappexample;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author lab_services_student
 */
public class LoginTest {
    
    public LoginTest() {
    }

    /**
     * Test of CheckuserName method, of class Login.
     */
  
    Login login = new Login(); // creating object of Login class 
    
    @Test
    public void testCheckusername(){ //username meet requirments
        
        assertEquals(true,login.checkusernname("joe_"));
        
    }
    
    @Test
    public void testcheckusernameWithoutUnderoore(){
        
        assertEquals(true,login.checkusernname("username"));
    
    }
}
 
