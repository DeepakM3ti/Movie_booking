package movie;

public class Main {

    public static void main(String[] args) {

        Validation validation = new Validation();
        Customer customer = new Customer();
        Thetre theatre = new Thetre();
        MovieBooking booking = new MovieBooking();
        Payment payment = new Payment();
        Ticket ticket = new Ticket();

        int choice;

        do {

            System.out.println("\n=====================================");
            System.out.println("     MOVIE TICKET BOOKING SYSTEM");
            System.out.println("=====================================");
            System.out.println("1. Book Ticket");
            System.out.println("2. Show Available Seats");
            System.out.println("3. Cancel Ticket");
            System.out.println("4. Exit");
            System.out.println("=====================================");

            choice = validation.getMenuChoice();

            switch (choice) {

            case 1:

                customer.setCustomerName(validation.getCustomerName());
                customer.setMobileNumber(validation.getMobileNumber());

                theatre.showTheatres();
                int theatreChoice = validation.getTheatreChoice();

                theatre.showMovies(theatreChoice);
                int movieChoice = validation.getMovieChoice(
                        theatre.movies[theatreChoice - 1].length);

                theatre.showTimings();
                int showChoice = validation.getShowChoice();

                booking.showSeats();

                int numberOfSeats = validation.getNumberOfSeats();

                int[] rows = new int[numberOfSeats];
                int[] seats = new int[numberOfSeats];

                double ticketPrice = 200;
                double totalAmount = 0;

                for (int i = 0; i < numberOfSeats; i++) {

                    System.out.println("\nBooking Seat " + (i + 1));

                    while (true) {

                        int row = validation.getRow();
                        int seat = validation.getSeat();

                        if (booking.bookSeat(row, seat)) {

                            rows[i] = row;
                            seats[i] = seat;
                            totalAmount += ticketPrice;
                            break;
                        }
                    }
                }

                System.out.println("\n==============================");
                System.out.println("Seats Booked : " + numberOfSeats);
                System.out.println("Price/Seat   : ₹" + ticketPrice);
                System.out.println("Total Amount : ₹" + totalAmount);
                System.out.println("==============================");

                payment.payment();

                ticket.generateTicket(
                        customer,
                        theatre.getTheatreName(theatreChoice),
                        theatre.getMovieName(theatreChoice, movieChoice),
                        theatre.getShowTime(showChoice),
                        rows,
                        seats,
                        numberOfSeats,
                        totalAmount);

                break;

            case 2:

                System.out.println("\n========== VIEW AVAILABLE SEATS ==========");

                theatre.showTheatres();
                int theatreChoice1 = validation.getTheatreChoice();

                theatre.showMovies(theatreChoice1);
                int movieChoice1 = validation.getMovieChoice(
                        theatre.movies[theatreChoice1 - 1].length);

                theatre.showTimings();
                int showChoice1 = validation.getShowChoice();

                System.out.println("\n=====================================");
                System.out.println("Theatre : " + theatre.getTheatreName(theatreChoice1));
                System.out.println("Movie   : " + theatre.getMovieName(theatreChoice1, movieChoice1));
                System.out.println("Timing  : " + theatre.getShowTime(showChoice1));
                System.out.println("=====================================");

                booking.showSeats();

                break;

            case 3:

                booking.showSeats();

                while (true) {

                    int cancelRow = validation.getRow();
                    int cancelSeat = validation.getSeat();

                    if (booking.cancelSeat(cancelRow, cancelSeat)) {
                        break;
                    }

                }

                break;

            case 4:

                System.out.println("\nThank You! Visit Again.");
                break;

            default:

                System.out.println("Invalid Choice! Try Again.");

            }

        } while (choice != 4);

    }

}