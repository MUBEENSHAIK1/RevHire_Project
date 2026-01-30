package com.revhire.presentation;

import java.util.Scanner;

import com.revhire.model.User;
import com.revhire.service.AuthService;
import com.revhire.util.InputUtil;

public class MainMenu {

    private static Scanner sc = new Scanner(System.in);

    public static void show() {

        while (true) {
        	System.out.println("\nMain Menu");
        	System.out.println("1. Register");
        	System.out.println("2. Login");
        	System.out.println("3. Forgot Password");
        	System.out.println("4. Exit");
        	System.out.print("Enter your choice: ");


            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {

                // ---------------- REGISTER ----------------
                case 1:
                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    if (!InputUtil.isValidEmail(email)) {
                        System.out.println(
                                " Invalid email format. Example: name123@gmail.com");
                        break;
                    }

                    System.out.print("Enter Password: ");
                    String password = sc.nextLine();

//                    System.out.print("Enter Role (JOB_SEEKER / EMPLOYER): ");
//                    String role = sc.nextLine();
                    
                    System.out.print("Enter Role (JOB_SEEKER / EMPLOYER): ");
                    String role = sc.nextLine().trim().toUpperCase();

                    if (!role.equals("JOB_SEEKER") && !role.equals("EMPLOYER")) {
                        System.out.println("Invalid role. Please enter JOB_SEEKER or EMPLOYER.");
                        break;
                    }


                    System.out.print("Enter Security Question (e.g. Your pet name?): ");
                    String question = sc.nextLine();

                    System.out.print("Enter Security Answer: ");
                    String answer = sc.nextLine();

                    AuthService.register(
                            email, password, role, question, answer);
                    break;

                // ---------------- LOGIN ----------------
                case 2:
                    System.out.print("Enter Email: ");
                    String loginEmail = sc.nextLine();

                    if (!InputUtil.isValidEmail(loginEmail)) {
                        System.out.println("Invalid email format.");
                        break;
                    }

                    System.out.print("Enter Password: ");
                    String loginPassword = sc.nextLine();

                    User loggedInUser =
                            AuthService.login(loginEmail, loginPassword);

                    if (loggedInUser != null) {
                        System.out.println("Login successful!");

                        if ("JOB_SEEKER".equals(loggedInUser.getRole())) {
                            JobSeekerMenu.show(loggedInUser);
                        } else {
                            EmployerMenu.show(loggedInUser);
                        }
                    } else {
                        System.out.println(" Invalid credentials!");
                    }
                    break;

                // ---------------- EXIT ----------------
                case 3:
                    System.out.print("Enter Email: ");
                    String fpEmail = sc.nextLine();

                    System.out.print("Enter Security Answer: ");
                    String answer1 = sc.nextLine();

                    System.out.print("Enter New Password: ");
                    String newPwd = sc.nextLine();

                    AuthService.forgotPassword(fpEmail, answer1, newPwd);
                    break;
                    
                case 4:
                    System.out.println("Exiting RevHire... Goodbye!");
                    System.exit(0);


                default:
                    System.out.println("Invalid choice. Please try again....");
            }
        }
    }
}
