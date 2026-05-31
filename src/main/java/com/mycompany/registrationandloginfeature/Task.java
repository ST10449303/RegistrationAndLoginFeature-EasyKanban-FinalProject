package com.mycompany.registrationandloginfeature;

public class Task {

    private String taskName;
    private int taskNumber;
    private String taskDescription;
    private String developerDetails;
    private int taskDuration;
    private String taskStatus;
    private String taskID;

    // =========================
    // CONSTRUCTOR
    // =========================

    public Task(
            String taskName,
            int taskNumber,
            String taskDescription,
            String developerDetails,
            int taskDuration,
            String taskStatus
    ) {

        this.taskName = taskName;
        this.taskNumber = taskNumber;
        this.taskDescription = taskDescription;
        this.developerDetails = developerDetails;
        this.taskDuration = taskDuration;
        this.taskStatus = taskStatus;

        // Automatically generate Task ID
        this.taskID = createTaskID();
    }

    // =========================
    // CHECK TASK DESCRIPTION
    // =========================

    public boolean checkTaskDescription(String description) {

        return description.length() <= 50;
    }

    // =========================
    // CREATE TASK ID
    // =========================

    public String createTaskID() {

        // First 2 letters of task name
        String initials =
                taskName.substring(0, 2).toUpperCase();

        // Split developer full name
        String[] names =
                developerDetails.split(" ");

        // Get surname
        String surname =
                names[names.length - 1].toUpperCase();

        // Get last 3 letters of surname
        String lastThree =
                surname.substring(
                        Math.max(0, surname.length() - 3)
                );

        // Generate ID
        return initials + ":" +
               taskNumber + ":" +
               lastThree;
    }

    // =========================
    // PRINT TASK DETAILS
    // =========================

    public String printTaskDetails() {

        return """
               Task Status: %s
               Developer Details: %s
               Task Number: %d
               Task Name: %s
               Task Description: %s
               Task ID: %s
               Duration: %d hours
               """.formatted(
                taskStatus,
                developerDetails,
                taskNumber,
                taskName,
                taskDescription,
                taskID,
                taskDuration
        );
    }

    // =========================
    // RETURN TOTAL HOURS
    // =========================

    public int returnTotalHours(
            int totalHours,
            int taskDuration
    ) {

        return totalHours + taskDuration;
    }

    // =========================
    // GETTERS
    // =========================

    public String getTaskName() {
        return taskName;
    }

    public int getTaskNumber() {
        return taskNumber;
    }

    public String getTaskDescription() {
        return taskDescription;
    }

    public String getDeveloperDetails() {
        return developerDetails;
    }

    public int getTaskDuration() {
        return taskDuration;
    }

    public String getTaskStatus() {
        return taskStatus;
    }

    public String getTaskID() {
        return taskID;
    }
}