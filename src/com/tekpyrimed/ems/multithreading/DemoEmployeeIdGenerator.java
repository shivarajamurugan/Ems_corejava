package com.tekpyrimed.ems.multithreading;

public class DemoEmployeeIdGenerator {

    private static int nextId = 1;

    public static synchronized String generateId() {

        return "EMP" + nextId++;
    }
}