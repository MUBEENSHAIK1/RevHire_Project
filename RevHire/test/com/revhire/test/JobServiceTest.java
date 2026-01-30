package com.revhire.test;

import static org.junit.Assert.*;
import org.junit.Test;

import com.revhire.service.JobService;

public class JobServiceTest {

    @Test
    public void testCreateJobMethodExists() {
        try {
            JobService.class.getMethod(
                "createJob",
                String.class, String.class,
                String.class, String.class,
                int.class, String.class
            );
            assertTrue(true);
        } catch (NoSuchMethodException e) {
            fail("createJob method missing");
        }
    }
}
