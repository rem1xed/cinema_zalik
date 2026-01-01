package model;

import java.time.LocalDateTime;

public class Session {
    private Movie movie;
    private Hall hall;
    private LocalDateTime startTime;

    public Session(Movie movie, Hall hall, LocalDateTime startTime) {
        this.movie = movie;
        this.hall = hall;
        this.startTime = startTime;
    }
}
