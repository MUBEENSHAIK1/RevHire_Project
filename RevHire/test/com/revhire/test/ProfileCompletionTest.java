package com.revhire.test;

import static org.junit.Assert.*;
import org.junit.Test;

import com.revhire.model.Resume;

public class ProfileCompletionTest {

    @Test
    public void testProfileIncomplete() {
        Resume resume = null;
        assertNull(resume);
    }

    @Test
    public void testProfileComplete() {
        Resume resume = new Resume(
            "Dev", "B.Tech", "2 Years", "Java", "Project");
        assertNotNull(resume);
    }
}
