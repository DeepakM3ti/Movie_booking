package movie;

public class Thetre {

    String[] theatres = {
            "Miraj Cinemas",
            "Poornima Thetre",
            "SNT Thetre"
    };

    String[][] movies = {

            {"Toxic", "KGF", "Googly", "Ramachari"},

            {"Pushpa 2", "Salaar", "KGF Chapter 2"},

            {"Kalki 2898 AD", "Devara", "Kantara"}

    };

    String[] timings = {
            "10:00 AM",
            "1:30 PM",
            "5:00 PM",
            "9:00 PM"
    };

    public void showTheatres() {

        System.out.println("\n========== THEATRES ==========");

        for (int i = 0; i < theatres.length; i++) {
            System.out.println((i + 1) + ". " + theatres[i]);
        }

    }

    public void showMovies(int theatreChoice) {

        System.out.println("\n========== MOVIES ==========");

        for (int i = 0; i < movies[theatreChoice - 1].length; i++) {
            System.out.println((i + 1) + ". " + movies[theatreChoice - 1][i]);
        }

    }

    public void showTimings() {

        System.out.println("\n========== SHOW TIMINGS ==========");

        for (int i = 0; i < timings.length; i++) {
            System.out.println((i + 1) + ". " + timings[i]);
        }

    }

    public String getTheatreName(int theatreChoice) {
        return theatres[theatreChoice - 1];
    }

    public String getMovieName(int theatreChoice, int movieChoice) {
        return movies[theatreChoice - 1][movieChoice - 1];
    }

    public String getShowTime(int showChoice) {
        return timings[showChoice - 1];
    }

}