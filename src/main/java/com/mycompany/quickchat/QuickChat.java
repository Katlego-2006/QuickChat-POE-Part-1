/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.quickchat;
import java.util.Scanner;
/**
 *
 * @author Student
 */
class Login{
    String Storeusername;
    String Storepassword;
    String StoreCellNumber;
    String StorefirstName;
    String StorelastName;
            Scanner inputuser=new Scanner(System.in);

    boolean checkUserName(String username){
    if(username.contains("_") && username.length()<=5){
         System.out.println("Username is successfully captured");
        return true;
       
    } else {
        System.out.println("Username is not correctly formatted;please ensure"+
                "that your username contains an underscore and is no more than five characters in length");
          return false;      
    } 
    
    }  
    boolean checkPasswordComplexity(String password){
       
        if(password.length()>=8 && password.chars().anyMatch(c ->Character.isUpperCase(c))
            && password.chars().anyMatch(c -> Character.isDigit(c))&& password.matches(".*[A-Za-z0-9].*")){
                       System.out.println("Password sucessfully captured.");
            return true;
        }else{
            System.out.println("Password incorrectly formatted;please ensure"
                    + "that the password contains at least eight characters, a capital letter, a number and a special character.");
            return false;
        }
                                 
       
        }
    boolean checkCellPhoneNumber(String CellPhone){
        if (CellPhone.startsWith("+27") && CellPhone.length()==13 && CellPhone.matches("\\+27\\d{10}")){
            System.out.println("Cellphone successfully added.");
            return true;
        }else{
            System.out.println("Cellphone is incorrectly formatted or does not contain international code.");
            return false;
        }
    }
      String registerUser(){
          System.out.println("\n=====REGISTRATION PORTAL=====");
       System.out.println("Enter your name.");
       StorefirstName=inputuser.nextLine();
        System.out.println("Enter your surname.");
        StorelastName=inputuser.nextLine();
        System.out.println("Enter your phone number");
        StoreCellNumber=inputuser.nextLine();
        System.out.println("Enter your username");
        Storeusername=inputuser.nextLine();
        System.out.println("Enter your password");
        Storepassword=inputuser.nextLine();
        
        if(checkUserName(Storeusername)&& checkPasswordComplexity(Storepassword)&& checkCellPhoneNumber(StoreCellNumber)){
            System.out.println("You have been registered successfully.");
            
        }else{
            System.out.println("The username is incorrectly formatted.The password does not meet the complexity requirements.");
            
        }
        return null;
      }
       
      boolean loginUser() {
          if(checkUserName(Storeusername) && checkPasswordComplexity(Storepassword)){
              System.out.println("Welcome"+" "+StorefirstName+" "+StorelastName+"It is great to see you again.");
              return true;
          }else{
              System.out.println("Username or password is incorrect, pleasee try again.");
              return false;
          }
    }
      String returnLoginStatus(){
          if(checkUserName(Storeusername)&& checkPasswordComplexity(Storepassword)){
              System.out.println("A successful login");
          }else{
              System.out.println("A failed login");
          }
        return null;
      }
    
           
    
        
   
      
          
            }
    
    


public class QuickChat {

    public static void main(String[] args) {
        System.out.println("Hello World!");
    }
}
