package com.revhire.presentation;

import java.util.Scanner;

import com.revhire.model.Company;
import com.revhire.model.User;
import com.revhire.model.Application;

import com.revhire.service.ApplicationService;
import com.revhire.service.CompanyService;
import com.revhire.service.JobService;
import com.revhire.service.NotificationService;

public class EmployerMenu {

	private static Scanner sc = new Scanner(System.in);
	public static void show(User user) {
		
		 //  REGISTER COMPANY ONCE (after login)
	    System.out.println("---- Company Registration ----");


	    System.out.print("Company Name: ");
	    String name = sc.nextLine();

	    System.out.print("Industry: ");
	    String industry = sc.nextLine();

	    System.out.print("Company Size: ");
	    String size = sc.nextLine();

	    System.out.print("Description: ");
	    String description = sc.nextLine();

	    System.out.print("Website: ");
	    String website = sc.nextLine();

	    System.out.print("Location: ");
	    String location = sc.nextLine();

	    Company company = new Company(
	        user.getEmail(), name, industry, size,
	        description, website, location
	    );

	   // CompanyService.registerCompany(company);
		
	    boolean success = CompanyService.registerCompany(company);

	    if (success) {
	        System.out.println("Profile Status: COMPLETE");
	    } else {
	        System.out.println("Profile Status: INCOMPLETE");
	    }

		
		
		while (true) {
            System.out.println("\n--- Employer Dashboard ---");
            System.out.println("1. Post Job");
            System.out.println("2. View Applications");
            System.out.println("3. Update Application Status");
            System.out.println("4. Logout");
            System.out.println("5. View Notifications");


            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {

                case 1:
                    System.out.print("Job Title: ");
                    String title = sc.nextLine();

                    System.out.print("Company Name: ");
                    String company1 = sc.nextLine();

                    System.out.print("Location: ");
                    String location1 = sc.nextLine();

                    System.out.print("Job Type (FULL_TIME / PART_TIME): ");
                    String jobType = sc.nextLine();

                    System.out.print("Experience Required (years): ");
                    int experience = sc.nextInt();
                    sc.nextLine();

                    JobService.createJob(
                    	    title, company1, location1, jobType, experience, user.getEmail());


                    break;

                case 2:
                    for (Application app : ApplicationService.getApplications()) {
                        System.out.println(app);
                    }
                    break;

                case 3:
                    System.out.print("Enter Application ID: ");
                    int appId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Status (SHORTLISTED / REJECTED): ");
                    String status = sc.nextLine();

                    ApplicationService.updateApplicationStatus(appId, status);
                    break;

                case 4:
                    System.out.println("Logged out successfully");
                    return;

                case 5:
                    NotificationService.viewNotifications(user.getEmail());
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
		
	}

}




 