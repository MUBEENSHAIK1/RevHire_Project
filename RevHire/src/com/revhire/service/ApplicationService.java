package com.revhire.service;

import java.util.List;

import com.revhire.dao.ApplicationDAO;
import com.revhire.model.Application;
import com.revhire.service.NotificationService;

public class ApplicationService {

    // ---------------- APPLY FOR JOB ----------------
//    public static void applyForJob(int jobId, String email) {
//
//        boolean success = ApplicationDAO.applyForJob(jobId, email);
//
//        if (success) {
//            System.out.println("Application submitted successfully!");
//            NotificationService.addNotification(
//                email,
//                "You applied for Job ID: " + jobId
//            );
//        } else {
//            System.out.println("Application failed!");
//        }
//    }
	
	public ApplicationService(ApplicationDAO applicationDAO,
			NotificationService notificationService) {
		// TODO Auto-generated constructor stub
	}


	public static void applyForJob(int jobId, String email) {

	    //  Prevent duplicate application
	    if (ApplicationDAO.hasAlreadyApplied(jobId, email)) {
	        System.out.println("You have already applied for this job.");
	        return;
	    }

	    boolean success = ApplicationDAO.applyForJob(jobId, email);

	    if (success) {
	        System.out.println("Application submitted successfully!");
	        NotificationService.addNotification(
	                email,
	                "You applied for Job ID: " + jobId
	        );
	    } else {
	        System.out.println("Application failed.");
	    }
	}


    // ---------------- VIEW APPLICATIONS BY USER ----------------
    public static void viewApplicationsByUser(String email) {

        List<Application> apps =
                ApplicationDAO.getApplicationsByEmail(email);

        if (apps.isEmpty()) {
            System.out.println("No applications found.");
            return;
        }

        for (Application app : apps) {
            System.out.println(app);
        }
    }

    // ---------------- VIEW ALL APPLICATIONS (EMPLOYER) ----------------
    public static List<Application> getApplications() {
        return ApplicationDAO.getAllApplications();
    }

    // ---------------- UPDATE STATUS ----------------
    public static void updateApplicationStatus(int applicationId, String status) {

        boolean success =
                ApplicationDAO.updateApplicationStatus(applicationId, status);

        if (success) {
            System.out.println(
                "Application status updated to " + status);
        } else {
            System.out.println("Application not found.");
        }
    }
    
    
 // ---------------- WITHDRAW APPLICATION ----------------
    public static void withdrawApplication(int applicationId) {

        boolean success =
                ApplicationDAO.withdrawApplication(applicationId);

        if (success) {
            System.out.println("Application withdrawn successfully.");
        } else {
            System.out.println("Application not found.");
        }
    }

}
