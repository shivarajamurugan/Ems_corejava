package com.tekpyrimed.ems.util;

public class EmployeeIdGenerator {

    private static int counter = 1000;

    private EmployeeIdGenerator() {
    }

    public static String generateEmployeeId() {

        return "EMP" + (++counter);
    }
}