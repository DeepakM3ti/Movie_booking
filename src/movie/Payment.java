package movie;

import java.util.Scanner;

public class Payment {

    Scanner sc = new Scanner(System.in);

    public void payment() {

        while (true) {

            System.out.println("\n======================================");
            System.out.println("          PAYMENT METHOD");
            System.out.println("======================================");
            System.out.println("1. Google Pay");
            System.out.println("2. PhonePe");
            System.out.println("3. Paytm");
            System.out.println("======================================");

            System.out.print("Select Payment Method: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid Input! Try Again.");
                sc.next();
                continue;
            }

            int choice = sc.nextInt();

            if (choice < 1 || choice > 3) {
                System.out.println("Invalid Choice! Try Again.");
                continue;
            }

            if (choice == 1) {
                System.out.println("\nOpen Google Pay");
            } else if (choice == 2) {
                System.out.println("\nOpen PhonePe");
            } else {
                System.out.println("\nOpen Paytm");
            }

            System.out.println("Scan the QR Code and Complete Payment.");

            while (true) {

                System.out.print("Payment Successful? (Yes/No): ");
                String status = sc.next();

                if (status.equalsIgnoreCase("Yes")) {

                    System.out.println("Payment Completed Successfully.");
                    return;

                } else if (status.equalsIgnoreCase("No")) {

                    System.out.println("Please Complete the Payment.");

                } else {

                    System.out.println("Invalid Input! Try Again.");
                }

            }

        }

    }

}