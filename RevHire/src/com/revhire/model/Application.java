package com.revhire.model;

public class Application {

    private int applicationId;
    private int jobId;
    private String applicantEmail;
    private String status;

    // JDBC CONSTRUCTOR
    public Application(int applicationId, int jobId,
                       String applicantEmail, String status) {

        this.applicationId = applicationId;
        this.jobId = jobId;
        this.applicantEmail = applicantEmail;
        this.status = status;
    }

    // -------- GETTERS --------
    public int getApplicationId() {
        return applicationId;
    }

    public int getJobId() {
        return jobId;
    }

    public String getApplicantEmail() {
        return applicantEmail;
    }

    public String getStatus() {
        return status;
    }

    // -------- SETTER --------
    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Application ID: " + applicationId +
               " | Job ID: " + jobId +
               " | Applicant: " + applicantEmail +
               " | Status: " + status;
    }
}
