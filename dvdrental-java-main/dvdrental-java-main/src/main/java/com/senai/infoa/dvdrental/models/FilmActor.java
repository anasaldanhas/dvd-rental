package com.senai.infoa.dvdrental.models;

import java.time.LocalDate;

public class FilmActor {
    private int actorId;
    private int filmId;
    private LocalDate lastUpdate;

    public FilmActor() {
    }

    public FilmActor(int actorId, int filmId, LocalDate lastUpdate) {
        this.actorId = actorId;
        this.filmId = filmId;
        this.lastUpdate = lastUpdate;
    }

    public int getActorId() {
        return actorId;
    }

    public void setActorId(int actorId) {
        this.actorId = actorId;
    }

    public int getFilmId() {
        return filmId;
    }

    public void setFilmId(int filmId) {
        this.filmId = filmId;
    }

    public LocalDate getLastUpdate() {
        return lastUpdate;
    }

    public void setLastUpdate(LocalDate lastUpdate) {
        this.lastUpdate = lastUpdate;
    }


}
