package com.movieticket;

public class Movie {
    private final long id;
    private final String title;
    private final int durationMinutes;
    private final String language;

    public Movie(long id, String title, int durationMinutes, String language) {
        this.id = id;
        this.title = title;
        this.durationMinutes = durationMinutes;
        this.language = language;
    }

    public long getId() { return id; }
    public String getTitle() { return title; }
    public int getDurationMinutes() { return durationMinutes; }
    public String getLanguage() { return language; }
}
