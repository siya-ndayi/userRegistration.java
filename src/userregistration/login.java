/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package userregistration;

/**
 *
 * @author Student
 */
class login {
    
   
    /**
     * Checks if the username contains an underscore and is no more than 5 characters long.
     */
    public boolean checkUserName(String username) {
        return username.contains("_") && username.length() <= 5;
         
    }
    
    public boolean checkPasswordComplexity(String password){
        boolean hasUpper = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;

        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);
            if (Character.isUpperCase(c)) {
                hasUpper = true;
            } else if (Character.isDigit(c)) {
                hasDigit = true;
            } else if (!Character.isLetterOrDigit(c)) {
                hasSpecial = true;
            }
        }

        return hasUpper && hasDigit && hasSpecial;
    }

    /**
     * Orchestrates the registration process and returns the appropriate success or error message.
     */
    public String registerUser(String username, String password) {
        String message = "";

        // Validate Username
        if (checkUserName(username)) {
            message += "Username successfully captured.\n";
        } else {
            message += "Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.\n";
            return message; // Stop if username is wrong
        }

        // Validate Password
        if (checkPasswordComplexity(password)) {
            message += "Password successfully captured.\n";
            message += "The two above conditions have been met and the user has been registered successfully.";
        } else {
            message += "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        }

        return message;
    }
}
    

