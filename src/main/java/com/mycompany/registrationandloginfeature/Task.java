package com.mycompany.registrationandloginfeature;

public class Task {

    // =========================
    // VARIABLES
    // =========================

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

        // If no description supplied
        if (taskDescription == null) {
            this.taskDescription = "";
        } else {
            this.taskDescription = taskDescription;
        }

        this.developerDetails = developerDetails;
        this.taskDuration = taskDuration;
        this.taskStatus = taskStatus;

        // Auto-generate task ID
        this.taskID = createTaskID();
    }

    // =========================
    // CHECK TASK DESCRIPTION
    // =========================

    public boolean checkTaskDescription(
            String description
    ) {

        return description.length() <= 50;
    }

    // =========================
    // CREATE TASK ID
    // =========================

    public String createTaskID() {

        // First 2 letters of task name
        String initials =
                taskName.substring(0, 2)
                        .toUpperCase();

        // Split developer name
        String[] names =
                developerDetails.split(" ");

        // Get surname
        String surname =
                names[names.length - 1]
                        .toUpperCase();

        // Last 3 letters of surname
        String lastThree =
                surname.substring(
                        Math.max(
                                0,
                                surname.length() - 3
                        )
                );

        // Return formatted ID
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
               Task ID: %s
               Duration: %d hours
               
               """.formatted(
                taskStatus,
                developerDetails,
                taskNumber,
                taskName,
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

    // =========================
    // SETTERS
    // =========================

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public void setTaskNumber(int taskNumber) {
        this.taskNumber = taskNumber;
    }

    public void setTaskDescription(String taskDescription) {
        this.taskDescription = taskDescription;
    }

    public void setDeveloperDetails(String developerDetails) {
        this.developerDetails = developerDetails;
    }

    public void setTaskDuration(int taskDuration) {
        this.taskDuration = taskDuration;
    }

    public void setTaskStatus(String taskStatus) {
        this.taskStatus = taskStatus;
    }
}