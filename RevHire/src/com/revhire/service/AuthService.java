


package com.revhire.service;

import org.apache.log4j.Logger;

import com.revhire.dao.AuthDAO;
import com.revhire.model.User;

public class AuthService {

    // Logger MUST be inside the class
    private static final Logger logger =
            Logger.getLogger(AuthService.class);

    // ---------------- REGISTER ----------------
    public static void register(String email, String password, String role,
                                String question, String answer) {

        logger.info("Register attempt for email: " + email);

        User user = new User(0, email, password, role);
        user.setSecurityQuestion(question);
        user.setSecurityAnswer(answer);

        boolean success = AuthDAO.registerUser(user);

        if (success) {
            logger.info("Registration successful for email: " + email);
            System.out.println("Registration successful!");
        } else {
            logger.error("Registration failed for email: " + email);
            System.out.println("Registration failed!");
        }
    }

    // ---------------- LOGIN ----------------
    public static User login(String email, String password) {

        logger.info("Login attempt for email: " + email);

        User user = AuthDAO.loginUser(email, password);

        if (user != null) {
            logger.info("Login successful for email: " + email);
        } else {
            logger.warn("Login failed for email: " + email);
        }

        return user;
    }

    // ---------------- CHANGE PASSWORD ----------------
    public static void changePassword(
            String email, String oldPassword, String newPassword) {

        logger.info("Change password attempt for email: " + email);

        boolean success =
                AuthDAO.changePassword(email, oldPassword, newPassword);

        if (success) {
            logger.info("Password changed successfully for email: " + email);
            System.out.println("Password changed successfully.");
        } else {
            logger.warn("Invalid current password for email: " + email);
            System.out.println("Invalid current password.");
        }
    }

    // ---------------- FORGOT PASSWORD ----------------
    public static void forgotPassword(
            String email, String answer, String newPassword) {

        logger.info("Forgot password attempt for email: " + email);

        boolean success =
                AuthDAO.forgotPassword(email, answer, newPassword);

        if (success) {
            logger.info("Password reset successful for email: " + email);
            System.out.println("Password reset successful.");
        } else {
            logger.warn("Security answer incorrect for email: " + email);
            System.out.println("Security answer incorrect.");
        }
    }

    // ---------------- PROFILE COMPLETION CHECK ----------------
    public static boolean isProfileComplete(User user, Object profileData) {

        logger.debug("Checking profile completion for email: "
                + user.getEmail());

        if (profileData == null) {
            logger.warn("Profile incomplete for email: "
                    + user.getEmail());
            return false;
        }

        logger.info("Profile complete for email: "
                + user.getEmail());
        return true;
    }
    
 

}

