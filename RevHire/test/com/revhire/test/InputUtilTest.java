package com.revhire.test;

import static org.junit.Assert.*;
import org.junit.Test;

import com.revhire.util.InputUtil;

public class InputUtilTest {

    @Test
    public void testValidGmail() {
        assertTrue(InputUtil.isValidEmail("test@gmail.com"));
    }

    @Test
    public void testInvalidEmail() {
        assertFalse(InputUtil.isValidEmail("test@gmaail.com"));
    }

    @Test
    public void testNullEmail() {
        assertFalse(InputUtil.isValidEmail(null));
    }
    
    @Test
    public void testEmailWithSpaces() {
        assertFalse(InputUtil.isValidEmail("test @gmail.com"));
    }

    @Test
    public void testEmailWithoutAt() {
        assertFalse(InputUtil.isValidEmail("testgmail.com"));
    }

    @Test
    public void testEmailWithoutName() {
        assertFalse(InputUtil.isValidEmail("@gmail.com"));
    }

    @Test
    public void testEmailUpperCase() {
        assertTrue(InputUtil.isValidEmail("TEST@GMAIL.COM"));
    }

}