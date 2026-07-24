package movie;

public class Ticket {

    private static int ticketCounter = 1001;

    public void generateTicket(Customer customer,
            String theatreName,
            String movieName,
            String showTime,
            int[] rows,
            int[] seats,
            int numberOfSeats,
            double totalAmount) {

        System.out.println("\n======================================");
        System.out.println("          MOVIE TICKET");
        System.out.println("======================================");
        System.out.println("Customer Name : " + customer.getCustomerName());
        System.out.println("Mobile Number : " + customer.getMobileNumber());
        System.out.println("Theatre       : " + theatreName);
        System.out.println("Movie         : " + movieName);
        System.out.println("Show Time     : " + showTime);

        System.out.print("Seats         : ");

        for (int i = 0; i < numberOfSeats; i++) {
            System.out.print("[R" + rows[i] + "-S" + seats[i] + "] ");
        }

        System.out.println();
        System.out.println("Total Seats   : " + numberOfSeats);
        System.out.println("Total Amount  : ₹" + totalAmount);
        System.out.println("Booking Status: Confirmed");
        System.out.println("======================================");
        System.out.println("Enjoy Your Movie!");
        System.out.println("======================================");
    }

}