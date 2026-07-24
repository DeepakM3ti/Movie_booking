package movie;

public class MovieBooking {

    boolean[][] seats = new boolean[10][10];

    public void showSeats() {

        System.out.println("\n========== SCREEN ==========\n");

        System.out.print("    ");
        for (int i = 1; i <= 10; i++) {
            System.out.print(i + " ");
        }

        System.out.println();

        for (int i = 0; i < 10; i++) {

            System.out.print((i + 1) + " | ");

            for (int j = 0; j < 10; j++) {

                if (seats[i][j]) {
                    System.out.print("X ");
                } else {
                    System.out.print("O ");
                }

            }

            System.out.println();
        }

        System.out.println("\nO = Available");
        System.out.println("X = Booked");
    }

    public boolean bookSeat(int row, int seat) {

        if (seats[row - 1][seat - 1]) {

            System.out.println("Seat Already Booked! Try Again.");
            return false;

        } else {

            seats[row - 1][seat - 1] = true;
            System.out.println("Seat Booked Successfully.");
            return true;
        }

    }

    public boolean cancelSeat(int row, int seat) {

        if (!seats[row - 1][seat - 1]) {

            System.out.println("Seat Is Not Booked.");
            return false;

        } else {

            seats[row - 1][seat - 1] = false;
            System.out.println("Ticket Cancelled Successfully.");
            return true;
        }

    }

}