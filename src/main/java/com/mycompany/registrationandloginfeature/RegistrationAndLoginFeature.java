package com.mycompany.registrationandloginfeature;

import javax.swing.JOptionPane;

public class RegistrationAndLoginFeature {

    public static void main(String[] args) {

        Login login = new Login();

        // =========================
        // ARRAYS
        // =========================

        String[] developers = new String[100];
        String[] taskNames = new String[100];
        String[] taskIDs = new String[100];
        String[] taskStatuses = new String[100];
        int[] taskDurations = new int[100];

        int taskCount = 0;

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
                                3) Display Done Tasks
                                4) Display Longest Task
                                5) Search Task By Name
                                6) Search Tasks By Developer
                                7) Delete Task
                                8) Quit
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
                            // DEVELOPER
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
                                    taskCount,
                                    "",
                                    developer,
                                    duration,
                                    status
                            );

                            // =========================
                            // STORE IN ARRAYS
                            // =========================

                            developers[taskCount] = developer;
                            taskNames[taskCount] = taskName;
                            taskIDs[taskCount] = task.getTaskID();
                            taskStatuses[taskCount] = status;
                            taskDurations[taskCount] = duration;

                            taskCount++;

                            // =========================
                            // TOTAL HOURS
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

                    case 2 -> {

                        String report = "";

                        for (int i = 0; i < taskCount; i++) {

                            if (taskNames[i] != null) {

                                report +=
                                        "Developer: " + developers[i] +
                                        "\nTask Name: " + taskNames[i] +
                                        "\nTask ID: " + taskIDs[i] +
                                        "\nTask Duration: " + taskDurations[i] +
                                        "\nTask Status: " + taskStatuses[i] +
                                        "\n\n";
                            }
                        }

                        JOptionPane.showMessageDialog(
                                null,
                                report
                        );
                    }

                    // =========================
                    // DISPLAY DONE TASKS
                    // =========================

                    case 3 -> {

                        String output = "";

                        for (int i = 0; i < taskCount; i++) {

                            if (taskStatuses[i] != null &&
                                    taskStatuses[i].equalsIgnoreCase("Done")) {

                                output +=
                                        "Developer: " + developers[i] +
                                        "\nTask Name: " + taskNames[i] +
                                        "\nTask Duration: " + taskDurations[i] +
                                        "\n\n";
                            }
                        }

                        JOptionPane.showMessageDialog(
                                null,
                                output
                        );
                    }

                    // =========================
                    // DISPLAY LONGEST TASK
                    // =========================

                    case 4 -> {

                        int longest = 0;
                        int index = 0;

                        for (int i = 0; i < taskCount; i++) {

                            if (taskDurations[i] > longest) {

                                longest = taskDurations[i];
                                index = i;
                            }
                        }

                        JOptionPane.showMessageDialog(
                                null,
                                "Developer: " + developers[index] +
                                "\nDuration: " + taskDurations[index]
                        );
                    }

                    // =========================
                    // SEARCH TASK BY NAME
                    // =========================

                    case 5 -> {

                        String searchName =
                                JOptionPane.showInputDialog(
                                        "Enter Task Name:"
                                );

                        boolean found = false;

                        for (int i = 0; i < taskCount; i++) {

                            if (taskNames[i] != null &&
                                    taskNames[i].equalsIgnoreCase(searchName)) {

                                JOptionPane.showMessageDialog(
                                        null,
                                        "Task Name: " + taskNames[i] +
                                        "\nDeveloper: " + developers[i] +
                                        "\nTask Status: " + taskStatuses[i]
                                );

                                found = true;
                            }
                        }

                        if (!found) {

                            JOptionPane.showMessageDialog(
                                    null,
                                    "Task not found"
                            );
                        }
                    }

                    // =========================
                    // SEARCH TASKS BY DEVELOPER
                    // =========================

                    
                    case 6 -> {

                        String developerSearch =
                                JOptionPane.showInputDialog(
                                        "Enter Developer Name:"
                                );

                        String output = "";

                        for (int i = 0; i < taskCount; i++) {

                            if (developers[i] != null &&
                                    developers[i].equalsIgnoreCase(developerSearch)) {

                                output +=
                                        "Task Name: " + taskNames[i] +
                                        "\nTask Status: " + taskStatuses[i] +
                                        "\n\n";
                            }
                        }

                        JOptionPane.showMessageDialog(
                                null,
                                output
                        );
                    }

                    // =========================
                    // DELETE TASK
                    // =========================

                    case 7 -> {

                        String deleteTask =
                                JOptionPane.showInputDialog(
                                        "Enter Task Name to Delete:"
                                );

                        boolean deleted = false;

                        for (int i = 0; i < taskCount; i++) {

                            if (taskNames[i] != null &&
                                    taskNames[i].equalsIgnoreCase(deleteTask)) {

                                taskNames[i] = null;
                                developers[i] = null;
                                taskIDs[i] = null;
                                taskStatuses[i] = null;
                                taskDurations[i] = 0;

                                deleted = true;

                                JOptionPane.showMessageDialog(
                                        null,
                                        "Task successfully deleted"
                                );
                            }
                        }

                        if (!deleted) {

                            JOptionPane.showMessageDialog(
                                    null,
                                    "Task not found"
                            );
                        }
                    }

                    // =========================
                    // QUIT
                    // =========================

                    case 8 -> JOptionPane.showMessageDialog(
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

            } while (option != 8);
        }
    }
}