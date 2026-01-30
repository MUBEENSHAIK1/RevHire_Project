package com.revhire.util;

public class InputUtil {

    public static boolean isValidEmail(String email) {

        if (email == null) {
            return false;
        }

        email = email.trim().toLowerCase();

        // No spaces
        if (email.contains(" ")) {
            return false;
        }

        // Must end with @gmail.com
        if (!email.endsWith("@gmail.com")) {
            return false;
        }

        // Must have something before @
        int atIndex = email.indexOf("@");
        if (atIndex <= 0) {
            return false;
        }

        return true;
    }
}
