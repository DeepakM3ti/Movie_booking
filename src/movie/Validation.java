package movie;

import java.util.Scanner;

public class Validation {

    Scanner sc = new Scanner(System.in);

    public String getCustomerName() {

        while (true) {

            System.out.print("Enter Customer Name: ");
            String name = sc.nextLine();

            if (name.matches("[A-Za-z ]{3,30}")) {
                return name;
            }

            System.out.println("Invalid Name! Try Again.");
        }
    }

    public String getMobileNumber() {

        while (true) {

            System.out.print("Enter Mobile Number: ");
            String mobile = sc.next();

            if (mobile.matches("[6-9][0-9]{9}")) {
                return mobile;
            }

            System.out.println("Invalid Mobile Number! Try Again.");
        }
    }

    public int getTheatreChoice() {

        while (true) {

            System.out.print("Enter Theatre Number (1-3): ");

            if (sc.hasNextInt()) {

                int choice = sc.nextInt();

                if (choice >= 1 && choice <= 3) {
                    return choice;
                }
            } else {
                sc.next();
            }

            System.out.println("Invalid Theatre! Try Again.");
        }
    }

    public int getMovieChoice(int totalMovies) {

        while (true) {

            System.out.print("Enter Movie Number: ");

            if (sc.hasNextInt()) {

                int choice = sc.nextInt();

                if (choice >= 1 && choice <= totalMovies) {
                    return choice;
                }
            } else {
                sc.next();
            }

            System.out.println("Invalid Movie! Try Again.");
        }
    }

    public int getShowChoice() {

        while (true) {

            System.out.print("Enter Show Time (1-4): ");

            if (sc.hasNextInt()) {

                int choice = sc.nextInt();

                if (choice >= 1 && choice <= 4) {
                    return choice;
                }
            } else {
                sc.next();
            }

            System.out.println("Invalid Show Time! Try Again.");
        }
    }

    public int getRow() {

        while (true) {

            System.out.print("Enter Row (1-10): ");

            if (sc.hasNextInt()) {

                int row = sc.nextInt();

                if (row >= 1 && row <= 10) {
                    return row;
                }
            } else {
                sc.next();
            }

            System.out.println("Invalid Row! Try Again.");
        }
    }

    public int getSeat() {

        while (true) {

            System.out.print("Enter Seat (1-10): ");

            if (sc.hasNextInt()) {

                int seat = sc.nextInt();

                if (seat >= 1 && seat <= 10) {
                    return seat;
                }
            } else {
                sc.next();
            }

            System.out.println("Invalid Seat! Try Again.");
        }
    }

    public int getMenuChoice() {

        while (true) {

            System.out.print("Enter Your Choice: ");

            if (sc.hasNextInt()) {

                int choice = sc.nextInt();

                if (choice >= 1 && choice <= 10) {
                    return choice;
                }
            } else {
                sc.next();
            }

            System.out.println("Invalid Choice! Try Again.");
        }
    }
    public int getNumberOfSeats() {

        while (true) {

            System.out.print("How Many Seats Do You Want to Book (1-10): ");

            if (sc.hasNextInt()) {

                int seats = sc.nextInt();

                if (seats >= 1 && seats <= 10) {
                    return seats;
                }

            } else {
                sc.next();
            }

            System.out.println("Invalid Number! Try Again.");
        }
    }

}