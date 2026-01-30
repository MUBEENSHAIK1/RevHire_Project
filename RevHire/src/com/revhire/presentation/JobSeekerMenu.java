package com.revhire.presentation;

import java.util.Scanner;

import com.revhire.model.Resume;
import com.revhire.model.User;
import com.revhire.service.ApplicationService;
import com.revhire.service.AuthService;
import com.revhire.service.JobService;
import com.revhire.service.NotificationService;

public class JobSeekerMenu {

    private static Scanner sc = new Scanner(System.in);
    private static Resume resume = null;

    public static void show(User user) {
    	
    	System.out.println("Profile Status: "
    	        + (resume == null ? "INCOMPLETE" : "COMPLETE"));

        while (true) {
        	System.out.println("1. Create Resume");
        	System.out.println("2. View Resume");
        	System.out.println("3. Edit Resume");
        	System.out.println("4. View All Jobs");
        	System.out.println("5. Search Jobs");
        	System.out.println("6. Apply for Job");
        	System.out.println("7. View My Applications");
        	System.out.println("8. Withdraw Application");
        	System.out.println("9. View Notifications");
        	System.out.println("10. Change Password");
        	System.out.println("11. Logout");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {

            case 1:
                createResume();
                break;
                
            case 2:
                if (resume == null) {
                    System.out.println("No resume found. Please create resume first.");
                } else {
                    System.out.println(resume);
                }
                break;

            case 3:
                if (resume == null) {
                    System.out.println("No resume found. Please create resume first.");
                    break;
                }

                System.out.print("Objective: ");
                resume.setObjective(sc.nextLine());

                System.out.print("Education: ");
                resume.setEducation(sc.nextLine());

                System.out.print("Experience: ");
                resume.setExperience(sc.nextLine());

                System.out.print("Skills: ");
                resume.setSkills(sc.nextLine());

                System.out.print("Projects: ");
                resume.setProjects(sc.nextLine());

                System.out.println("Resume updated successfully!");
                break;

                
                case 4:
                    JobService.viewAllJobs();
                    break;

                case 5:
                    System.out.print("Enter job title or location keyword: ");
                    String keyword = sc.nextLine();
                    JobService.searchJobs(keyword);
                    break;

                case 6:
                    if (resume == null) {
                        System.out.println(" Please create resume first");
                        break;
                    }

                    System.out.print("Enter Job ID to apply: ");
                    int jobId = sc.nextInt();
                    sc.nextLine();

                    ApplicationService.applyForJob(jobId, user.getEmail());

                    break;

                case 7:
                    ApplicationService.viewApplicationsByUser(
                            user.getEmail());
                    break;

               
               
                case 8:
                    System.out.print("Enter Application ID to withdraw: ");
                    int appId = sc.nextInt();
                    sc.nextLine();
                    ApplicationService.withdrawApplication(appId);
                    break;



                case 9:
                    NotificationService.viewNotifications(
                            user.getEmail());
                    break;

                case 10:
                    System.out.print("Enter current password: ");
                    String oldPwd = sc.nextLine();

                    System.out.print("Enter new password: ");
                    String newPwd = sc.nextLine();

                    AuthService.changePassword(
                            user.getEmail(), oldPwd, newPwd);
                    break;

                case 11:
                    System.out.println("Logged out successfully");
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void createResume() {

        System.out.print("Objective: ");
        String objective = sc.nextLine();

        System.out.print("Education: ");
        String education = sc.nextLine();

        System.out.print("Experience: ");
        String experience = sc.nextLine();

        System.out.print("Skills: ");
        String skills = sc.nextLine();

        System.out.print("Projects: ");
        String projects = sc.nextLine();

        resume = new Resume(
                objective, education, experience, skills, projects);

        System.out.println(" Resume created successfully");
        System.out.println(resume);
    }
}
