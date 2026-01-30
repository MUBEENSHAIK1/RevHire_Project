//package com.revhire.test;
//
//import static org.junit.Assert.*;
//import org.junit.Test;
//
//import com.revhire.model.User;
//
//public class AuthServiceTest {
//
//    @Test
//    public void testUserObject() {
//
//        User user = new User(
//            1, "test@gmail.com", "1234", "JOB_SEEKER");
//
//        assertEquals("JOB_SEEKER", user.getRole());
//    }
//}
package com.revhire.test;

import static org.junit.Assert.*;
import org.junit.Test;

import com.revhire.service.AuthService;

public class AuthServiceTest {

    @Test
    public void testAuthServiceClassLoads() {
        assertNotNull(new AuthService());
    }

    @Test
    public void testLoginMethodExists() {
        try {
            AuthService.class.getMethod(
                "login", String.class, String.class);
            assertTrue(true);
        } catch (NoSuchMethodException e) {
            fail("login method not found");
        }
    }
}
