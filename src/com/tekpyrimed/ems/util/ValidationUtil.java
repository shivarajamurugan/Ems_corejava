package com.tekpyrimed.ems.util;

public class ValidationUtil {

    public static boolean isValidAge(int age) {
        return age >= 18 && age <= 60;
    }

    public static boolean isValidEmail(String email) {
        return email.contains("@") && email.contains(".");
    }

    public static boolean isValidSalary(double salary) {
        return salary > 0;
    }

    public static boolean isValidName(String name) {
        return name.matches("[a-zA-Z ]+");
    }
}
