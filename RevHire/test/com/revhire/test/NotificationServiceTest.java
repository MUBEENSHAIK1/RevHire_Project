package com.revhire.test;

import static org.junit.Assert.*;
import org.junit.Test;

import com.revhire.service.NotificationService;

public class NotificationServiceTest {

    @Test
    public void testAddNotification() {
        NotificationService.addNotification(
            "test@gmail.com", "Test message");
        assertTrue(true); // no exception = pass
    }
}
