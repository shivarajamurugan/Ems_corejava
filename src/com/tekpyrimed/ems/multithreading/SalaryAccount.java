package com.tekpyrimed.ems.multithreading;

public class SalaryAccount {

    private int salary;

    public SalaryAccount() {
        this.salary = 50000;
    }

    public SalaryAccount(int salary) {
        this.salary = salary;
    }

    public int getSalary() {
        return salary;
    }

    // Used for Race Condition Demo (NOT synchronized)
    public void incrementSalary() {
        salary = salary + 1;
    }

    // Used for Synchronized Method Demo
    public synchronized void incrementSalarySynchronized() {
        salary = salary + 1;
    }

    // Used for Synchronized Block Demo
    public void incrementSalaryWithBlock() {

        synchronized (this) {
            salary = salary + 1;
        }
    }
}