package com.revhire.service;

import java.util.ArrayList;
import java.util.List;

import com.revhire.model.Notification;

public class NotificationService {

    private static List<Notification> notifications =
            new ArrayList<Notification>();

    public static void addNotification(String email, String message) {
        notifications.add(new Notification(email, message));
    }

    public static void viewNotifications(String email) {

        boolean found = false;

        for (Notification n : notifications) {
            if (n.getEmail().equals(email)) {
                System.out.println("******* Alert ******** " + n.getMessage());
                found = true;
            }
        }

        if (!found) {
            System.out.println("No notifications available.");
        }
    }
}
