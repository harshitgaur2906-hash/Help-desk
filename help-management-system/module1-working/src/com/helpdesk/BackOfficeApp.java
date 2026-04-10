package com.helpdesk;

import java.io.ObjectInputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class BackOfficeApp {


    private static final int PORT = 5000;

    public static void main(String[] args) {

        System.out.println("============================================");
        System.out.println("  HELP & MANAGEMENT SYSTEM — BACK OFFICE");
        System.out.println("============================================");
        System.out.println("  Listening on port: " + PORT);
        System.out.println("  Waiting for visitors from Front Desk...");
        System.out.println("  (Keep this window open)");
        System.out.println("============================================\n");


        try (ServerSocket serverSocket = new ServerSocket(PORT)) {


            while (true) {

                System.out.println("  [Waiting for next visitor...]");


                Socket clientSocket = serverSocket.accept();


                try (ObjectInputStream in = new ObjectInputStream(clientSocket.getInputStream())) {

                    Visitor visitor = (Visitor) in.readObject();


                    System.out.println("  *** NEW VISITOR RECEIVED FROM FRONT DESK ***");
                    visitor.display();

                } catch (Exception e) {
                    System.out.println("  ✗ Error reading visitor data: " + e.getMessage());
                }


            }

        } catch (Exception e) {
            System.out.println("  ✗ Server error: " + e.getMessage());
            System.out.println("  → Is something else already using port " + PORT + "?");
        }
    }
}
