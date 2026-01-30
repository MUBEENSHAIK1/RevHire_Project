package com.revhire.test;

import static org.junit.Assert.*;
import org.junit.Test;

import com.revhire.model.Resume;

public class ResumeTest {

    @Test
    public void testResumeCreation() {

        Resume resume = new Resume(
            "Java Developer",
            "B.Tech",
            "2 Years",
            "Java, SQL",
            "Job Portal"
        );

        assertEquals("Java Developer", resume.getObjective());
        assertEquals("Java, SQL", resume.getSkills());
    }
    
    
    @Test
    public void testResumeUpdate() {

        Resume resume = new Resume(
            "Developer", "B.Tech", "1 Year", "Java", "Portal");

        resume.setSkills("Java, SQL");

        assertEquals("Java, SQL", resume.getSkills());
    }

    @Test
    public void testResumeNotNull() {
        Resume resume = new Resume(
            "Tester", "MCA", "2 Years", "Testing", "QA Tool");
        assertNotNull(resume);
    }

}
