/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.poepart1;

import java.util.Scanner;

/**
 *
 * @author Huggies
 */
public class POEPART1 {
        
    public static void main(String[] args) {
        //object calling
        Login log = new Login();
        //Scanner object
        Scanner scan = new Scanner(System.in);
        //displaying the message
        System.out.println("====WELCOME USER KINDLY ENTER THE FOLLOWING DETAILS TO REGISTER====");
        
        //asking the user for the input
        System.out.print("ENTER YOUR FIRSTNAME:");
        String firstName = scan.nextLine();
        log.setName(firstName);
        
        
        System.out.print("ENTER YOUR LASTNAME:");
        String LastName = scan.nextLine();
        log.setLastname(LastName);
        
        System.out.print("ENTER YOUR USERNAME:");
        String UserName = scan.nextLine();
        log.setUsername(UserName);
        //using conditional statements to check if the username meets the conditions
        if(log.checkUsernameComplexity(UserName)){
            System.out.println("USERNAME SUCCESSFULLY CAPTURED");
        }else{
            System.out.println("USERNAME IS NOT CORRECTLY FORMATTED ,ENSURE USERNAME CONTAINS AN UNDERSCORE IS NOT LONGER THAN FIVE CHARACTERS IN LENGTH");
        }
        
        System.out.print("ENTER YOUR PASSWORD:");
        String Password = scan.nextLine();
        log.setPassword(Password);
         //using conditional statements to check if the password meets the conditions
        if(log.CheckPasswordComplexity(Password)){
            System.out.println("PASSWORD SUCCESSFULLY CAPTURED"); 
        }else{
            System.out.println("PASSWORD IS NOT COTTECTLY FORMATTED,ENSURE PASSWORD CONTAINS AT LEAST EIGHT CHARCTERS,A CAPITAL LETTER,A NUMBER AND A SPECIAL CHARACTER");
        }
        
        System.out.print("ENTER YOUR PHONE NUMBER:");
        String phoneNumber = scan.nextLine();
        log.setPhoneNumber(phoneNumber);
        //using conditional statements to check if the phonenumber meets the conditions
        if(log.CheckPhoneNumberComplexity(phoneNumber)){
            System.out.println("CELL PHONE NUMBER SUCCESSFULLY ADDED");
        }else{
            System.out.println("CELL PHONE NUMBER INCORRECTLY FORMATTED OR DOES NOT CONTAIN INTERNATIONAL CODE");
        }
        
       
        //register the user
        String registration= log.RegisterUser(UserName,Password);
        System.out.println("REGISTRATION: "+ registration);
        
        System.out.println("====LOGIN====");
        //login user
        System.out.print("ENTER USERNAME TO LOGIN:");
        String Secondusername=scan.next();
        System.out.print("ENTER PASSWORD TO LOGIN:");
        String Secondpassword=scan.next();
         //dispaly  login Status
        boolean loginSuccessful= log.LoginUser(Secondusername,Secondpassword);
       String loginMessage=log.ReturnLoginStatus(loginSuccessful);
      
       //checking if the user has logged in successfully
       if(loginSuccessful){
           System.out.println(loginMessage);
       } else{
           System.out.println("PASSWORD OR USERNAME IS NOT CORRECT,PLEASE TRY AGAIN");
       }
       

    }
}
    

