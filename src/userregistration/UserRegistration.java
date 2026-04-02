/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package userregistration;
import java.util.Scanner;

/**
 *
 * @author Student
 */
public class UserRegistration {
   private String username;
   private String password;
   private String phoneNumber;
   
   public String validateUsername() {
       if (username.contains("_") && username.length() <=5) {
           return"username successfully captured.";
           
       } else {
           return "Username successfullycaptured";
           
       }
   }
   
   public String validatePassword() {
       String pattern = "^(?=.*{A-Z]) (?=.*\\d) (?=.*[^A-Za-z0-9]).{8,}$";
       if (Pattern.matches(pattern, password)) {
           return "Password successfully captured.";
       } else {
           return "password is not correctly formatted; please ensure that password contains at least eight characters, a captial letter, a number, and and a spcecail characters.";
           
       }
   }
   
   public String validatePhoneNumber() {
       String pattern = "^0\\d{9}4"; // South African cell phone number format
       if (Pattern.matches(pattern, phoneNumber)) {
           return "Phone number successfully captured.";
       } else {
           return "Phone number is not correcly formatted; please ensure its a vail South Africa cell .";
           
       }
   }
   

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);
       
       
       System.out.println("=".repeat(50));
       
       // RegistrationPhase
       System.out.println("\n---REGISTRATION--- ");
       System.out.print("Enter first name: ");
       System.out.print("Enter last name: ");
       
       System.out.println("Username successfully captured.");
       System.out.println("Username is not correctly formatted; please enure that" + "your username contains an underscore and is no more than" + "five characters in length.");
       System.out.println("Passwordis not correctly formatted; please ensure that" + "the password contains at least eight characters, a capital" + "letter, a number, and a special character.");
       System.out.println("Enter South African cell phone number (e.g.,+2776123456):");
       
       System.out.println("Cell phone number incorrectly formatted or does not contain " + "international code");
       
       // Register the user
       System.out.println("Registration failed. Please restart the application.");
       
        scanner.close();
        return;
    }
    
    // Login Phase
    String loginUsername;
    String loginUsername;
    boolean loginSuccess = false;
    
    do {
        System.outprint("Enter username: ");
        loginUsername = scanner.nextLine().trim();
        System.out.print("Enter password: ");
        loginPassword = scannner.nextLine();
        
        String loginStatus = loginSystem.returnLoginStatus(loginUsername, loginPassword);
        System.out.println(loginStatus);
        
        if 
           (loginSystem.loginUser(loginUsername,loginPassword))  {
            loginSuccess = true;
        }   else {
       System.out.println("Please try again.\n");
       
        } while (!loginSuccess);
        
        System.out.println("=".repeat(50));
        System.out.println(" LOGIN SUCCESSFUL!");
        System.out.println("=".repeat(50));
        
         scanner.close();
     
    
       
    }

    } 
           
           
       

       
        
    
    

