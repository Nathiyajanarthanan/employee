package com.movieticket;

import java.util.List;

public class Theatre {
    private final long id;
    private final String name;
    private final String city;
    private final List<Screen> screens;

    public Theatre(long id, String name, String city, List<Screen> screens) {
        this.id = id;
        this.name = name;
        this.city = city;
        this.screens = List.copyOf(screens);
    }

    public long getId() { return id; }
    public String getName() { return name; }
    public String getCity() { return city; }
    public List<Screen> getScreens() { return screens; }
}
