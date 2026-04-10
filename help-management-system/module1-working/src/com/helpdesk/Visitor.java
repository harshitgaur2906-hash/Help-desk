package com.helpdesk;

import java.io.Serializable;

public class Visitor implements Serializable {


    private static final long serialVersionUID = 1L;


    private int    tokenNumber;  // auto-generated, e.g. 1, 2, 3 ...
    private String name;         // e.g. "Ravi Kumar"
    private String phone;        // e.g. "9876543210"
    private String email;        // e.g. "ravi@email.com"
    private int    age;          // e.g. 21


    public Visitor(int tokenNumber, String name, String phone,
                   String email, int age) {
        this.tokenNumber = tokenNumber;
        this.name        = name;
        this.phone       = phone;
        this.email       = email;
        this.age         = age;
    }


    public void display() {
        System.out.println("\n  +------------------------------------+");
        System.out.println("  |   TOKEN NUMBER : " + tokenNumber + "                |");
        System.out.println("  +------------------------------------+");
        System.out.println("  | Name    : " + name);
        System.out.println("  | Phone   : " + phone);
        System.out.println("  | Email   : " + email);
        System.out.println("  | Age     : " + age);
        System.out.println("  +------------------------------------+\n");
    }


    public int    getTokenNumber() { return tokenNumber; }
    public String getName()        { return name; }
    public String getPhone()       { return phone; }
    public String getEmail()       { return email; }
    public int    getAge()         { return age; }
}
