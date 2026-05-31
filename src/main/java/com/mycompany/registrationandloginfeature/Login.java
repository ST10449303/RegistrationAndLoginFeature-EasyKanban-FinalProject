/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.registrationandloginfeature;


public class Login {

    private String username;
    private String password;
    private String firstName;
    private String lastName;

    // Username validation
    public boolean checkUserName(String username) {
        return username.contains("_") && username.length() <= 5;
    }

    // Password validation
    public boolean checkPasswordComplexity(String password) {

        boolean hasCapital = false;
        boolean hasNumber = false;
        boolean hasSpecial = false;

        if (password.length() >= 8) {

            for (int i = 0; i < password.length(); i++) {

                char ch = password.charAt(i);

                if (Character.isUpperCase(ch)) {
                    hasCapital = true;
                }

                if (Character.isDigit(ch)) {
                    hasNumber = true;
                }

                if (!Character.isLetterOrDigit(ch)) {
                    hasSpecial = true;
                }
            }
        }

        return hasCapital && hasNumber && hasSpecial;
    }

    // Register user
    public String registerUser(String username, String password,
                               String firstName, String lastName) {

        if (!checkUserName(username)) {
            return "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than 5 characters in length.";
        }

        if (!checkPasswordComplexity(password)) {
            return "Password is not correctly formatted, please ensure that the password contains at least 8 characters, a capital letter, a number and a special character.";
        }

        this.username = username;
        this.password = password;
        this.firstName = firstName;
        this.lastName = lastName;

        return "User successfully registered.";
    }

    // Login validation
    public boolean loginUser(String username, String password) {

        return this.username.equals(username)
                && this.password.equals(password);
    }

    // Login status message
    public String returnLoginStatus(boolean loginSuccess) {

        if (loginSuccess) {
            return "Welcome " + firstName + " " + lastName +
                   ", it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }
}
