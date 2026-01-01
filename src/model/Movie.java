package model;

import java.time.LocalTime;

public class Movie {
    private String title;
    private LocalTime length;
    private boolean isActive;

    public Movie(String title, LocalTime length, boolean isActive) {
        this.title = title;
        this.length = length;
        this.isActive = isActive;
    }
}
