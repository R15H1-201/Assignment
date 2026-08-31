// WRITE THE CODE
// A streaming app needs to store movies. Write a class Movie with three fields: title (String), year (int) and
// rating (double).
// a) Give it a constructor that takes all three values.
// b) Add a method boolean isClassic() that returns true only when the movie was released before
// 2000 and has a rating of 8.0 or higher. It must take no parameters.
// c) In main, create an array of three Movie objects and print each title with whether it is a classic.

import java.util.Scanner;

class Movie {
    String title;
    int year;
    double rating;

    // Constructor
    Movie(String title, int year, double rating) {
        this.title = title;
        this.year = year;
        this.rating = rating;
    }

    // Checks whether the movie is a classic
    boolean isClassic() {
        return year < 2000 && rating >= 8.0;
    }
}

public class Q2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Movie[] m = new Movie[3];

        for (int i = 0; i < m.length; i++) {
            System.out.println("Enter details for movie " + (i + 1) + ":");
            System.out.println("Enter the title of the movie:");
            String title = sc.nextLine();
            System.out.println("Enter the year of the movie:");
            int year = sc.nextInt();
            System.out.println("Enter the rating of the movie:");
            double rating = sc.nextDouble();
            sc.nextLine(); 
            m[i] = new Movie(title, year, rating);
        }

        // Display title and whether it is a classic
        for(int i = 0; i < m.length; i++) {
            System.out.println("Movie Title: " + m[i].title);
            System.out.println("Is Classic: " + m[i].isClassic());
        }

        sc.close();
    }
}