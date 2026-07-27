package com.tekpyrimed.ems.service;

import com.tekpyrimed.ems.model.User;

import java.util.Scanner;

public class LoginService {

    private User[] users;
    private int[] countRef;

    public LoginService(User[] users, int[] countRef) {
        this.users = users;
        this.countRef = countRef;
    }

    public boolean login() {

        Scanner sc = new Scanner(System.in);

        System.out.println("\n===== LOGIN =====");

        System.out.print("Enter Username : ");
        String username = sc.nextLine();

        System.out.print("Enter Password : ");
        String password = sc.nextLine();

        for (int i = 0; i < countRef[0]; i++) {

            if (users[i].getUsername().equals(username)
                    && users[i].getPassword().equals(password)) {

                return true;
            }
        }

        return false;
    }
}