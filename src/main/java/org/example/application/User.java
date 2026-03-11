package org.example.application;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Scanner;

import static org.example.application.Product.showProduct;

public class User {

    public static boolean login() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter username : ");
        String username = sc.nextLine();
        System.out.println("Enter password : ");
        String password = sc.nextLine();

        boolean check = false;

        try {
            BufferedReader br = new BufferedReader(new FileReader("users.txt"));

            String line;

            String[] data = br.readLine().split(",");

            while ((line = br.readLine()) != null) {

                String usernames = data[0];
                String passwords = data[1];

                if (usernames.equals(username) && passwords.equals(password)) {
                    check = true;
                    break;
                }
            }

        } catch (Exception e) {
            System.out.println(e);
        }


        return check;
    }
}
