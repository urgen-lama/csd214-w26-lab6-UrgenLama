package csd214.app.pojos;

import java.util.Scanner;

public class Guitar {
    private String name;
    private double price;
    private String type;
    private int stringCount;

    public void initialize(Scanner input) {
        System.out.print("Enter Guitar Name: ");
        this.name = input.nextLine();
        System.out.print("Enter Price: ");
        this.price = Double.parseDouble(input.nextLine());
        System.out.print("Enter Type: ");
        this.type = input.nextLine();
        System.out.print("Enter String Count: ");
        this.stringCount = Integer.parseInt(input.nextLine());
    }

    public String getName() { return name; }
    public double getPrice() { return price; }
    public String getType() { return type; }
    public int getStringCount() { return stringCount; }
}