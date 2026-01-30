package com.revhire.test;

import static org.junit.Assert.*;
import org.junit.Test;

import com.revhire.model.User;

public class UserTest {

    @Test
    public void testUserCreation() {
        User user = new User(
            1, "test@gmail.com", "1234", "JOB_SEEKER");

        assertEquals("test@gmail.com", user.getEmail());
        assertEquals("JOB_SEEKER", user.getRole());
    }

    @Test
    public void testPasswordChange() {
        User user = new User(
            2, "emp@gmail.com", "old", "EMPLOYER");

        user.setPassword("new");
        assertEquals("new", user.getPassword());
    }
}
