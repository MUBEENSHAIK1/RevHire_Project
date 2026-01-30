package com.revhire.model;

public class Job {

    private int jobId;
    private String title;
    private String company;
    private String location;
    private String jobType;
    private int experience;
    private String employerEmail;

    //  JDBC CONSTRUCTOR (MANDATORY)
    public Job(int jobId, String title, String company,
               String location, String jobType,
               int experience, String employerEmail) {

        this.jobId = jobId;
        this.title = title;
        this.company = company;
        this.location = location;
        this.jobType = jobType;
        this.experience = experience;
        this.employerEmail = employerEmail;
    }

    // -------- GETTERS --------
    public int getJobId() {
        return jobId;
    }

    public String getTitle() {
        return title;
    }

    public String getCompany() {
        return company;
    }

    public String getLocation() {
        return location;
    }

    public String getJobType() {
        return jobType;
    }

    public int getExperience() {
        return experience;
    }

    public String getEmployerEmail() {
        return employerEmail;
    }

    @Override
    public String toString() {
        return "Job ID: " + jobId +
               " | Title: " + title +
               " | Company: " + company +
               " | Location: " + location +
               " | Type: " + jobType +
               " | Experience: " + experience + " yrs";
    }
}
