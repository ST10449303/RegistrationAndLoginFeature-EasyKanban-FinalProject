package com.mycompany.registrationandloginfeature;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TaskTest {

    // =========================
    // TEST DATA
    // =========================

    String[] developers = {
        "Mike Smith",
        "Edward Harrison",
        "Samantha Paulson",
        "Glenda Oberholzer"
    };

    String[] taskNames = {
        "Create Login",
        "Create Add Features",
        "Create Reports",
        "Add Arrays"
    };

    int[] taskDurations = {
        5,
        8,
        2,
        11
    };

    String[] taskStatuses = {
        "To Do",
        "Doing",
        "Done",
        "To Do"
    };

    // =========================
    // DEVELOPER ARRAY TEST
    // =========================

    @Test
    public void testDeveloperArrayPopulated() {

        assertEquals(
                "Mike Smith",
                developers[0]
        );

        assertEquals(
                "Edward Harrison",
                developers[1]
        );

        assertEquals(
                "Samantha Paulson",
                developers[2]
        );

        assertEquals(
                "Glenda Oberholzer",
                developers[3]
        );
    }

    // =========================
    // LONGEST DURATION TEST
    // =========================

    @Test
    public void testLongestDuration() {

        int longest = 0;
        int index = 0;

        for (int i = 0; i < taskDurations.length; i++) {

            if (taskDurations[i] > longest) {

                longest = taskDurations[i];
                index = i;
            }
        }

        String result =
                developers[index] + ", " +
                taskDurations[index];

        assertEquals(
                "Glenda Oberholzer, 11",
                result
        );
    }

    // =========================
    // SEARCH TASK TEST
    // =========================

    @Test
    public void testSearchTask() {

        String searchTask = "Create Login";

        String result = "";

        for (int i = 0; i < taskNames.length; i++) {

            if (taskNames[i].equals(searchTask)) {

                result =
                        developers[i] + ", " +
                        taskNames[i];
            }
        }

        assertEquals(
                "Mike Smith, Create Login",
                result
        );
    }

    // =========================
    // SEARCH BY DEVELOPER TEST
    // =========================

    @Test
    public void testSearchByDeveloper() {

        String developerSearch =
                "Samantha Paulson";

        String result = "";

        for (int i = 0; i < developers.length; i++) {

            if (developers[i].equals(developerSearch)) {

                result = taskNames[i];
            }
        }

        assertEquals(
                "Create Reports",
                result
        );
    }

    // =========================
    // DELETE TASK TEST
    // =========================

    @Test
    public void testDeleteTask() {

        String deleteTask =
                "Create Reports";

        boolean deleted = false;

        for (int i = 0; i < taskNames.length; i++) {

            if (taskNames[i].equals(deleteTask)) {

                taskNames[i] = null;

                deleted = true;
            }
        }

        assertTrue(deleted);
    }

    // =========================
    // TASK ID TEST
    // =========================

    @Test
    public void testTaskID() {

        Task task = new Task(
                "Create Login",
                0,
                "",
                "Mike Smith",
                5,
                "To Do"
        );

        assertEquals(
                "CR:0:ITH",
                task.getTaskID()
        );
    }

    // =========================
    // TOTAL HOURS TEST
    // =========================

    @Test
    public void testTotalHours() {

        int total = 0;

        Task task = new Task(
                "Temp",
                0,
                "",
                "Temp User",
                0,
                "To Do"
        );

        for (int duration : taskDurations) {

            total =
                    task.returnTotalHours(
                            total,
                            duration
                    );
        }

        assertEquals(
                26,
                total
        );
    }
}