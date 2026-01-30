package com.revhire.test;

import static org.junit.Assert.*;
import org.junit.Test;

import com.revhire.service.ApplicationService;

public class ApplicationServiceTest {

    @Test
    public void testApplyMethodExists() {
        try {
            ApplicationService.class.getMethod(
                "applyForJob", int.class, String.class);
            assertTrue(true);
        } catch (NoSuchMethodException e) {
            fail("applyForJob method missing");
        }
    }
}
