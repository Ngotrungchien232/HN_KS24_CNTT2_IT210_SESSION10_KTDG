package org.example.project_base_spring_mvc.validation;

import java.time.LocalDate;

public class TasksValidation {
    // tiến hành validation

// title - không được để trống, tối thiểu 5 ký tự
    public static boolean validateTitle(String title) {
        return title != null && title.trim().length() >= 5;
    }

// deadline - phải là ngày hợp lệ, không được trước ngày hiện tại
    public static boolean validateDeadline(String deadline) {
        try {
            LocalDate date = LocalDate.parse(deadline);
            return !date.isBefore(LocalDate.now());
        } catch (Exception e) {
            return false;
        }
    }

    // priority - phải là một trong các giá trị "Cao", "Trung bình", "Thấp"
    public static boolean validatePriority(String priority) {
        return "Cao".equalsIgnoreCase(priority) ||
                "Trung bình".equalsIgnoreCase(priority) ||
                "Thấp".equalsIgnoreCase(priority);
    }
}
