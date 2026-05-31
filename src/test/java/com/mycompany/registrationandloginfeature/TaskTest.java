package com.mycompany.registrationandloginfeature;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TaskTest {

    // =========================
    // TASK DESCRIPTION TESTS
    // =========================

    @Test
    public void testTaskDescriptionSuccess() {

        Task task = new Task(
                "Login Feature",
                0,
                "Create Login to authenticate users",
                "Robyn Harrison",
                8,
                "To Do"
        );

        boolean result =
                task.checkTaskDescription(
                        "Create Login to authenticate users"
                );

        assertTrue(result);
    }

    @Test
    public void testTaskDescriptionFailure() {

        Task task = new Task(
                "Login Feature",
                0,
                "This task description is definitely longer than fifty characters",
                "Robyn Harrison",
                8,
                "To Do"
        );

        boolean result =
                task.checkTaskDescription(
                        "This task description is definitely longer than fifty characters"
                );

        assertFalse(result);
    }

    // =========================
    // TASK ID TEST
    // =========================

    @Test
    public void testCreateTaskID() {

        Task task = new Task(
                "Add Task Feature",
                1,
                "Create Add Task feature to add task users",
                "Mike Smith",
                10,
                "Doing"
        );

        String result =
                task.createTaskID();

        assertEquals(
                "AD:1:ITH",
                result
        );
    }

    // =========================
    // TOTAL HOURS TEST
    // =========================

    @Test
    public void testReturnTotalHours() {

        int[] durations = {8, 10};

        int total = 0;

        Task task = new Task(
                "Temp",
                0,
                "Temp Description",
                "Temp User",
                0,
                "To Do"
        );

        for (int duration : durations) {

            total =
                    task.returnTotalHours(
                            total,
                            duration
                    );
        }

        assertEquals(18, total);
    }

    @Test
    public void testReturnTotalHoursAdditionalData() {

        int[] durations = {10, 12, 55, 11, 1};

        int total = 0;

        Task task = new Task(
                "Temp",
                0,
                "Temp Description",
                "Temp User",
                0,
                "To Do"
        );

        for (int duration : durations) {

            total =
                    task.returnTotalHours(
                            total,
                            duration
                    );
        }

        assertEquals(89, total);
    }
}