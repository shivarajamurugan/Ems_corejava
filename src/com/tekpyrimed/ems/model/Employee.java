package com.tekpyrimed.ems.model;

public class Employee {

    private String employeeId;
    private String employeeName;
    private int age;
    private String gender;
    private String email;
    private String mobileNumber;

    private Department department;
    private EmployeeType employeeType;
    private EmployeeStatus employeeStatus;

    private double salary;
    private String joiningDate;

    public Employee() {
    }

    public Employee(String employeeId,
                    String employeeName,
                    int age,
                    String gender,
                    String email,
                    String mobileNumber,
                    Department department,
                    EmployeeType employeeType,
                    EmployeeStatus employeeStatus,
                    double salary,
                    String joiningDate) {

        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.age = age;
        this.gender = gender;
        this.email = email;
        this.mobileNumber = mobileNumber;
        this.department = department;
        this.employeeType = employeeType;
        this.employeeStatus = employeeStatus;
        this.salary = salary;
        this.joiningDate = joiningDate;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public EmployeeType getEmployeeType() {
        return employeeType;
    }

    public void setEmployeeType(EmployeeType employeeType) {
        this.employeeType = employeeType;
    }

    public EmployeeStatus getEmployeeStatus() {
        return employeeStatus;
    }

    public void setEmployeeStatus(EmployeeStatus employeeStatus) {
        this.employeeStatus = employeeStatus;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getJoiningDate() {
        return joiningDate;
    }

    public void setJoiningDate(String joiningDate) {
        this.joiningDate = joiningDate;
    }

    @Override
    public String toString() {
        return "\nEmployee ID : " + employeeId +
                "\nName : " + employeeName +
                "\nAge : " + age +
                "\nGender : " + gender +
                "\nEmail : " + email +
                "\nMobile : " + mobileNumber +
                "\nDepartment : " + department +
                "\nEmployee Type : " + employeeType +
                "\nSalary : " + salary +
                "\nJoining Date : " + joiningDate +
                "\nStatus : " + employeeStatus;
    }
}