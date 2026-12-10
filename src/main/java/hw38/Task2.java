package hw38;

public class Task2 {
    public static void main(String[] args) {

        Movie movie = new Movie("Матрица", "Вачовски", 120, 10.0);
        Movie movie1 = new Movie("Елки", "неизвестно", 100, 5.0);
        Movie movie2 = new Movie("Убить билла", "Тарантино", 140, 9.0);
        movie.printInfo();
        movie1.printInfo();
        movie2.printInfo();

        Movie bestMovie = movie;
        if (movie1.rating > bestMovie.rating) {
            bestMovie = movie1;
        }
        if (movie2.rating > bestMovie.rating) {
            bestMovie = movie2;
        }

        System.out.println("Фильм с самым высоким рейтингом: " + bestMovie);




    }


public static class Movie {
    String title;
    String director;
    int minutes;
    double rating;

    Movie(String title, String director, int minutes, double rating) {
        this.title = title;
        this.director = director;
        this.minutes = minutes;
        this.rating = rating;
    }

    @Override
    public String toString() {
        return "Movie{" +
                "title='" + title + '\'' +
                ", director='" + director + '\'' +
                ", minutes=" + minutes +
                ", rating=" + rating +
                '}';
    }

    void printInfo() {

        System.out.println(toString());
    }

    public boolean isLong() {
        return minutes > 120;
    }

    public boolean isHighRated() {
        return rating >= 8.0;
    }
}
}
