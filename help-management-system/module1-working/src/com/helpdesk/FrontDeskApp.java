package com.helpdesk;

import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.Scanner;


public class FrontDeskApp {


    private static final String BACK_OFFICE_IP = "localhost";


    private static final int PORT = 5000;


    private static int tokenCounter = 1;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("============================================");
        System.out.println("   HELP & MANAGEMENT SYSTEM — FRONT DESK");
        System.out.println("============================================");
        System.out.println("  Sending data to Back Office at: " + BACK_OFFICE_IP + ":" + PORT);
        System.out.println("  (Make sure BackOfficeApp is running first!)");
        System.out.println("============================================\n");


        while (true) {

            System.out.println("--- New Visitor Registration (type \'exit\' in name to quit) ---");


            System.out.print("  Enter name    : ");
            String name = scanner.nextLine().trim();


            if (name.equalsIgnoreCase("exit")) {
                System.out.println("\n  Front Desk closed. Goodbye!");
                break;
            }

            System.out.print("  Enter phone   : ");
            String phone = scanner.nextLine().trim();

            System.out.print("  Enter email   : ");
            String email = scanner.nextLine().trim();

            System.out.print("  Enter age     : ");
            int age = 0;
            try {
                age = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("  (Invalid age entered — using 0)");
            }


            int token = tokenCounter++;
            Visitor visitor = new Visitor(token, name, phone, email, age);


            System.out.println("\n  ✓ Token Generated: " + token);
            System.out.println("  ✓ Sending to back office...\n");


            try (
                Socket socket = new Socket(BACK_OFFICE_IP, PORT);
                ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream())
            ) {
                out.writeObject(visitor);
                System.out.println("  ✓ Data sent successfully to back office.\n");

            } catch (Exception e) {

                System.out.println("  ✗ ERROR: Could not send data to back office.");
                System.out.println("  Reason: " + e.getMessage());
                System.out.println("  → Check that BackOfficeApp is running on " + BACK_OFFICE_IP + "\n");
            }
        }

        scanner.close();
    }
}
