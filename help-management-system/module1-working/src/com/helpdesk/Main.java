package com.helpdesk;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("============================================");
        System.out.println("    HELP & MANAGEMENT SYSTEM");
        System.out.println("    Module 1 — Working");
        System.out.println("============================================");
        System.out.println("  Which computer is this?");
        System.out.println();
        System.out.println("  [1] Front Desk   (Computer 1 — takes visitor info)");
        System.out.println("  [2] Back Office  (Computer 2 — displays visitor info)");
        System.out.println("  [0] Exit");
        System.out.println("============================================");
        System.out.print("  Enter choice: ");

        String choice = scanner.nextLine().trim();

        switch (choice) {
            case "1":

                FrontDeskApp.main(new String[]{});
                break;

            case "2":

                BackOfficeApp.main(new String[]{});
                break;

            case "0":
                System.out.println("\n  Goodbye!\n");
                break;

            default:
                System.out.println("\n  Invalid choice. Please run again.\n");
        }

        scanner.close();
    }
}
