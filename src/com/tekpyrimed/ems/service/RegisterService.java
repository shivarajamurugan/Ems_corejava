package com.tekpyrimed.ems.service;

import com.tekpyrimed.ems.model.User;

import java.util.Scanner;

public class RegisterService {

    private User[] users;
    private int[] countRef;

    public RegisterService(User[] users, int[] countRef) {
        this.users = users;
        this.countRef = countRef;
    }

    public void register() {

        Scanner sc = new Scanner(System.in);

        System.out.println("\n===== REGISTER =====");

        System.out.print("Enter Username : ");
        String username = sc.nextLine();

        System.out.print("Enter Password : ");
        String password = sc.nextLine();

        users[countRef[0]] = new User(username, password);

        countRef[0]++;

        System.out.println("Registration Successful");
    }
}