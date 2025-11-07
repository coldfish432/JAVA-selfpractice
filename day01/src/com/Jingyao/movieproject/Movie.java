package com.Jingyao.movieproject;

public class Movie {
    private int id;
    private double rating;
    private String title;
    private String director;
    private String year;
    private String actor;
    public Movie(int id, double rating, String title, String director, String year, String actor) {
        this.id = id;
        this.rating = rating;
        this.title = title;
        this.director = director;
        this.year = year;
        this.actor = actor;
    }

    public Movie(){}

    public int getId() {return id;}
    public void setId(int id) {this.id = id;}

    public double getRating() {return rating;}
    public void setRating(double rating) {this.rating = rating;}

    public String getTitle() {return title;}
    public void setTitle(String title) {this.title = title;}


    public String getDirector() {return director;}
    public void setDirector(String director) {this.director = director;}


    public String getYear() {return year;}
    public void setYear(String year) {this.year = year;}


    public String getActor() {return actor;}
    public void setActor(String actor) {this.actor = actor;}
}
