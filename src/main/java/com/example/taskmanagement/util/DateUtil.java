package com.example.taskmanagement.util;

import java.time.LocalDate;

public class DateUtil {

    private DateUtil() {
    }

    public static boolean isOverdue(LocalDate dueDate) {

        return dueDate != null
                && dueDate.isBefore(LocalDate.now());
    }

    public static long daysRemaining(LocalDate dueDate) {

        if (dueDate == null) {
            return 0;
        }

        return LocalDate.now()
                .until(dueDate)
                .getDays();
    }
}