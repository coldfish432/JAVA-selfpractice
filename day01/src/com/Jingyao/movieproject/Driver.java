package com.Jingyao.movieproject;

public class Driver {
    public static void main(String[] args) {

        Movie[] movies = new Movie[6];
        movies[0] = new Movie();
        movies[0].setId(1);
        movies[1] = new Movie();
        movies[1].setId(2);
        movies[2] = new Movie();
        movies[2].setId(3);
        movies[3] = new Movie();
        movies[3].setId(4);
        movies[4] = new Movie();
        movies[4].setId(5);
        movies[5] = new Movie();
        movies[5].setId(6);

        Operator movie = new Operator(movies);
        movie.PrintAllMovies();
        movie.SearchById(1);
    }
}
