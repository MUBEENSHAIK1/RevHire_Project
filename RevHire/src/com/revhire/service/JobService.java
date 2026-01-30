package com.revhire.service;

import java.util.List;

import com.revhire.dao.JobDAO;
import com.revhire.model.Job;

public class JobService {

    // ---------------- CREATE JOB ----------------
    public static void createJob(String title, String company,
                                 String location, String jobType,
                                 int experience, String employerEmail) {

        Job job = new Job(
                0, title, company, location,
                jobType, experience, employerEmail);

        boolean success = JobDAO.createJob(job);

        if (success) {
            System.out.println("Job posted successfully!");
        } else {
            System.out.println("Job posting failed!");
        }
    }

    // ---------------- VIEW ALL JOBS ----------------
    public static void viewAllJobs() {

        List<Job> jobs = JobDAO.getAllJobs();

        if (jobs.isEmpty()) {
            System.out.println("No jobs available.");
            return;
        }

        for (Job job : jobs) {
            System.out.println(job);
        }
    }

    // ---------------- SEARCH JOBS ----------------
    public static void searchJobs(String keyword) {

        List<Job> jobs = JobDAO.searchJobs(keyword);

        if (jobs.isEmpty()) {
            System.out.println("No matching jobs found.");
            return;
        }

        for (Job job : jobs) {
            System.out.println(job);
        }
    }
}
