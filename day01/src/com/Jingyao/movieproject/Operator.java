package com.Jingyao.movieproject;

public class Operator {

    private Movie[] movies;
    public Operator(Movie[] movies) {
        this.movies = movies;
    }


    public void PrintAllMovies() {
        for (Movie m : movies) {
            System.out.println(m.getId()+ " " + m.getTitle() + " " + m.getYear()+ " " + m.getRating()+ " "
                    + m.getDirector()+ " " + m.getActor()+ " " + m.getActor());
        }
    }

    public void SearchById(int id) {
        for (Movie m : movies) {
            if (m.getId() == id) {
                System.out.println(m.getId()+ " " +m.getTitle() + " " + m.getYear()+ " " + m.getRating()+ " "
                        + m.getDirector()+ " " + m.getActor()+ " " + m.getActor());
                return;
            }
        }
        System.out.println("NULL");
    }
}
