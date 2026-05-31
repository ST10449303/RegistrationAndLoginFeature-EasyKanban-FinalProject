package com.mycompany.registrationandloginfeature;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LoginTest {

    Login login = new Login();

    // =========================
    // USERNAME TESTS
    // =========================

    @Test
    public void testUserNameCorrectlyFormatted() {

        boolean result = login.checkUserName("kyl_1");

        assertTrue(result);
    }

    @Test
    public void testUserNameIncorrectlyFormatted() {

        boolean result = login.checkUserName("kyle!!!!");

        assertFalse(result);
    }

    // =========================
    // PASSWORD TESTS
    // =========================

    @Test
    public void testPasswordMeetsComplexity() {

        boolean result =
                login.checkPasswordComplexity("Ch&sec@ke99!");

        assertTrue(result);
    }

    @Test
    public void testPasswordDoesNotMeetComplexity() {

        boolean result =
                login.checkPasswordComplexity("password");

        assertFalse(result);
    }

    // =========================
    // REGISTER USER TESTS
    // =========================

    @Test
    public void testRegisterUserSuccess() {

        String result = login.registerUser(
                "kyl_1",
                "Ch&sec@ke99!",
                "Kyle",
                "Smith"
        );

        assertEquals(
                "User successfully registered.",
                result
        );
    }

    @Test
    public void testRegisterUserFailUsername() {

        String result = login.registerUser(
                "kyle!!!!",
                "Ch&sec@ke99!",
                "Kyle",
                "Smith"
        );

        assertEquals(
                "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than 5 characters in length.",
                result
        );
    }

    @Test
    public void testRegisterUserFailPassword() {

        String result = login.registerUser(
                "kyl_1",
                "password",
                "Kyle",
                "Smith"
        );

        assertEquals(
                "Password is not correctly formatted, please ensure that the password contains at least 8 characters, a capital letter, a number and a special character.",
                result
        );
    }

    // =========================
    // LOGIN TESTS
    // =========================

    @Test
    public void testLoginSuccess() {

        login.registerUser(
                "kyl_1",
                "Ch&sec@ke99!",
                "Kyle",
                "Smith"
        );

        boolean result =
                login.loginUser("kyl_1", "Ch&sec@ke99!");

        assertTrue(result);
    }

    @Test
    public void testLoginFail() {

        login.registerUser(
                "kyl_1",
                "Ch&sec@ke99!",
                "Kyle",
                "Smith"
        );

        boolean result =
                login.loginUser("wrongUser", "wrongPass");

        assertFalse(result);
    }

    // =========================
    // LOGIN STATUS TESTS
    // =========================

    @Test
    public void testReturnLoginStatusSuccess() {

        login.registerUser(
                "kyl_1",
                "Ch&sec@ke99!",
                "Kyle",
                "Smith"
        );

        String result =
                login.returnLoginStatus(true);

        assertEquals(
                "Welcome Kyle Smith, it is great to see you again.",
                result
        );
    }

    @Test
    public void testReturnLoginStatusFail() {

        String result =
                login.returnLoginStatus(false);

        assertEquals(
                "Username or password incorrect, please try again.",
                result
        );
    }
}