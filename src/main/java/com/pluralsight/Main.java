package com.pluralsight;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Please provide the following information:");

        System.out.print("Full name: ");
        String fullName = sc.nextLine();

        System.out.print("Billing Street: ");
        String billingStreet = sc.nextLine();

        System.out.print("Billing City: ");
        String billingCity = sc.nextLine();

        System.out.print("Billing State: ");
        String billingState = sc.nextLine();

        System.out.print("Billing Zip: ");
        String billingZip = sc.nextLine();



        System.out.print("Shipping Street: ");
        String shippingStreet = sc.nextLine();

        System.out.print("Shipping City: ");
        String shippingCity = sc.nextLine();

        System.out.print("Shipping State: ");
        String shippingState = sc.nextLine();

        System.out.print("Shipping Zip: ");
        String shippingZip = sc.nextLine();


        StringBuilder shippingAddress = new StringBuilder();
        shippingAddress.append(fullName).append ("\n");
        shippingAddress.append(shippingStreet).append("\n");
        shippingAddress.append(shippingCity).append ("\n");
        shippingAddress.append(shippingState).append ("\n");
        shippingAddress.append(shippingZip).append ("\n");

        StringBuilder billingAddress = new StringBuilder();
        billingAddress.append(billingStreet).append("\n");
        billingAddress.append(billingCity).append("\n");
        billingAddress.append(billingState).append("\n");
        billingAddress.append(billingZip).append("\n");


        String shippingInfo = shippingAddress.toString();
        System.out.println("--- Shipping Address ---");
        System.out.println(shippingAddress.toString());

        String billingInfo = billingAddress.toString();
        System.out.println("--- Billing Address ---");
        System.out.println(billingAddress.toString());


    }
}
