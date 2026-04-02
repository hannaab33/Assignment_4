package assignment4;

import java.util.Scanner;

public class PropertyDriver {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        ManagementCompany mc = new ManagementCompany("Company", "12345");

        System.out.println("Enter property name:");
        String name = input.nextLine();

        System.out.println("Enter city:");
        String city = input.nextLine();

        System.out.println("Enter rent:");
        double rent = input.nextDouble();
        input.nextLine();

        System.out.println("Enter owner:");
        String owner = input.nextLine();

        Property p = new Property(name, city, rent, owner);
        mc.addProperty(p);

        System.out.println(mc);

        input.close();
    }
}