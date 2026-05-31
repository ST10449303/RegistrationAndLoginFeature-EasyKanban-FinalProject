package com.mycompany.registrationandloginfeature;

import javax.swing.JOptionPane;

public class RegistrationAndLoginFeature {

    public static void main(String[] args) {

        Login login = new Login();

        // =========================
        // REGISTER
        // =========================

        String firstName =
                JOptionPane.showInputDialog(
                        "Enter First Name:"
                );

        String lastName =
                JOptionPane.showInputDialog(
                        "Enter Last Name:"
                );

        String username =
                JOptionPane.showInputDialog(
                        "Enter Username:"
                );

        String password =
                JOptionPane.showInputDialog(
                        "Enter Password:"
                );

        String registerMessage =
                login.registerUser(
                        username,
                        password,
                        firstName,
                        lastName
                );

        JOptionPane.showMessageDialog(
                null,
                registerMessage
        );

        // =========================
        // LOGIN
        // =========================

        String loginUser =
                JOptionPane.showInputDialog(
                        "Enter Username:"
                );

        String loginPass =
                JOptionPane.showInputDialog(
                        "Enter Password:"
                );

        boolean loginSuccess =
                login.loginUser(
                        loginUser,
                        loginPass
                );

        JOptionPane.showMessageDialog(
                null,
                login.returnLoginStatus(loginSuccess)
        );

        // =========================
        // EASYKANBAN
        // =========================

        if (loginSuccess) {

            JOptionPane.showMessageDialog(
                    null,
                    "Welcome to EasyKanban"
            );

            int totalHours = 0;

            int option;

            do {

                option = Integer.parseInt(
                        JOptionPane.showInputDialog(
                                """
                                Choose an option:
                                
                                1) Add Tasks
                                2) Show Report
                                3) Quit
                                """
                        )
                );

                switch (option) {

                    // =========================
                    // ADD TASKS
                    // =========================

                    case 1 -> {

                        int numTasks =
                                Integer.parseInt(
                                        JOptionPane.showInputDialog(
                                                "How many tasks would you like to enter?"
                                        )
                                );

                        for (int i = 0; i < numTasks; i++) {

                            // =========================
                            // TASK NAME
                            // =========================

                            String taskName =
                                    JOptionPane.showInputDialog(
                                            "Enter Task Name:"
                                    );

                            // =========================
                            // TASK DESCRIPTION
                            // =========================

                            String taskDescription =
                                    JOptionPane.showInputDialog(
                                            "Enter Task Description:"
                                    );

                            // Validate description
                            if (taskDescription.length() > 50) {

                                JOptionPane.showMessageDialog(
                                        null,
                                        "Please enter a task description of less than 50 characters"
                                );

                                continue;
                            }

                            JOptionPane.showMessageDialog(
                                    null,
                                    "Task successfully captured"
                            );

                            // =========================
                            // DEVELOPER DETAILS
                            // =========================

                            String developer =
                                    JOptionPane.showInputDialog(
                                            "Enter Developer Details:"
                                    );

                            // =========================
                            // TASK DURATION
                            // =========================

                            int duration =
                                    Integer.parseInt(
                                            JOptionPane.showInputDialog(
                                                    "Enter Task Duration:"
                                            )
                                    );

                            // =========================
                            // TASK STATUS
                            // =========================

                            int statusChoice =
                                    Integer.parseInt(
                                            JOptionPane.showInputDialog(
                                                    """
                                                    Select Task Status:
                                                    
                                                    1) To Do
                                                    2) Done
                                                    3) Doing
                                                    """
                                            )
                                    );

                            String status = "";

                            switch (statusChoice) {

                                case 1 -> status = "To Do";

                                case 2 -> status = "Done";

                                case 3 -> status = "Doing";

                                default -> status = "To Do";
                            }

                            // =========================
                            // CREATE TASK
                            // =========================

                            Task task = new Task(
                                    taskName,
                                    i,
                                    taskDescription,
                                    developer,
                                    duration,
                                    status
                            );

                            // =========================
                            // ACCUMULATE HOURS
                            // =========================

                            totalHours =
                                    task.returnTotalHours(
                                            totalHours,
                                            duration
                                    );

                            // =========================
                            // DISPLAY TASK DETAILS
                            // =========================

                            JOptionPane.showMessageDialog(
                                    null,
                                    task.printTaskDetails()
                            );
                        }

                        // =========================
                        // DISPLAY TOTAL HOURS
                        // =========================

                        JOptionPane.showMessageDialog(
                                null,
                                "Total hours captured: "
                                + totalHours
                        );
                    }

                    // =========================
                    // SHOW REPORT
                    // =========================

                    case 2 -> JOptionPane.showMessageDialog(
                            null,
                            "Coming Soon"
                    );

                    // =========================
                    // QUIT
                    // =========================

                    case 3 -> JOptionPane.showMessageDialog(
                            null,
                            "Goodbye!"
                    );

                    // =========================
                    // INVALID OPTION
                    // =========================

                    default -> JOptionPane.showMessageDialog(
                            null,
                            "Invalid option selected"
                    );
                }

            } while (option != 3);
        }
    }
}