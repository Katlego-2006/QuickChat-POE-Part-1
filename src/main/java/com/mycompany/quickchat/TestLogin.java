/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.quickchat;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Student
 */
public class TestLogin {
    
    
  
    @Test
    public void TestUsername(){
        Login s  = new Login();
        boolean expected=true;
        boolean actual=s.checkUserName("kyl_1");
        assertEquals(expected,actual,"Welcome,it is great to see you.");
                }
    @Test
    public void TestUsernameFail(){
        Login s=new Login();
        boolean expected=false;
        boolean actual=s.checkUserName("kyle!!!!!!!");
        assertEquals(expected,actual,"Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.");
        
    }
    @Test
    public void TestPassword(){
        Login s= new Login();
            boolean expected=true;
            boolean actual=s.checkPasswordComplexity("Ch&&sec@ke99!");
            assertEquals(expected,actual);
        }
    @Test
    public void TestPasswordFail(){
        Login s=new Login();
        boolean expected=false;
        boolean actual=s.checkPasswordComplexity("password");
        assertEquals(expected,actual,"Password is not correctly formatted;"
                + "please ensure that the password contains at least eight"
                + "characters, a capital letter, a number and a special character.");
    }
    @Test
    public void TestCellNumber(){
        Login s= new Login();
        boolean expected=false;
        boolean actual=s.checkCellPhoneNumber("+27838968976");
        assertEquals(expected,actual,"Cell number successfully captured.");
        
    }
    @Test
    public void TestCellNumberFail(){
        Login s=new Login();
        boolean expected=false;
        boolean actual=s.checkCellPhoneNumber("083966553");
        assertEquals(expected,actual,"Cell number is incoreectly formatted or does not contain an international code;please correct the number and try again");
    }
    @Test
    public void TestLoginStatus(){
        Login s= new Login();
        s.username="kat_l";
        s.password="P@ssword56";
       String actual= s.returnLoginStatus();
        assertTrue(actual.equals("A successful login"),"The login status should be successful");
        
        
        
    }
    @Test 
    public void TestLoginStatusFail(){
        Login s=new Login();
        s.username ="Katlego";
        s.password="password";
        String actual=s.returnLoginStatus();
        assertTrue(actual.equals("A failed login"),"The login status would have failed");
        
    }
@Test
public void TestUsernameCorrect(){
    Login s=new Login();
    s.username="kyl_g";
    boolean actual=s.checkUserName(s.username);
    assertTrue(actual,"The username is formatted correctly");
}
@Test
public void TestUserNameIncorrect(){
    Login s=new Login();
    s.username="hut";
    boolean actual=s.checkUserName(s.username);
    assertFalse(actual,"The username is  not formatted incorectly");
}
@Test 
public void TestPasswordCorrect(){
    Login s=new Login();
    s.password="P@s3w0rd";
    boolean actual=s.checkPasswordComplexity(s.password);
    assertTrue(actual,"The password is formatted correctly");
}
  @Test 
public void TestPasswordIncorrect(){
    Login s=new Login();
    s.password="xffyrv";
    boolean actual=s.checkPasswordComplexity(s.password);
    assertFalse(actual,"The pasword is incorrectly formatted");
}  
@Test
public void TestCellNumberCorrect(){
    Login s=new Login();
    s.CellNumber="+276312345678";
    boolean actual=s.checkCellPhoneNumber(s.CellNumber);
    assertTrue(actual,"The cellphone number is in the correct format");
}
@Test 
public void TestCellNumberIncorrect(){
    Login s=new Login();
    s.CellNumber="06312345678";
    boolean actual=s.checkCellPhoneNumber(s.CellNumber);
    assertFalse(actual,"The cellphone number is incorrectly formatted.");
}
    }

    
    
    
    
    
    
    

