package com.tekpyrimed.ems.util;

public class ValidationUtil {

    private ValidationUtil() {
    }

    public static boolean isValidName(String name) {

        return name != null
                && !name.trim().isEmpty()
                && name.matches("[a-zA-Z ]+");
    }

    public static boolean isValidAge(int age) {

        return age >= 18 && age <= 60;
    }

    public static boolean isValidEmail(String email) {

        return email != null
                && email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
    }

    public static boolean isValidMobile(String mobile) {

        return mobile != null
                && mobile.matches("[0-9]{10}");
    }

    public static boolean isValidSalary(double salary) {

        return salary > 0;
    }

    public static boolean isValidUsername(String username) {

        return username != null
                && !username.trim().isEmpty();
    }

    public static boolean isValidPassword(String password) {

        return password != null
                && password.length() >= 4;
    }
}