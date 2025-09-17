package com.senai.infoa.dvdrental.models;
import java.time.LocalDate;

public class FilmCategory {
    
    private int filmId;
    private int categoryId;
    private LocalDate lastUpdate;

    public FilmCategory() {
    }

    public FilmCategory(int categoryId, int filmId, LocalDate lastUpdate) {
        this.categoryId = categoryId;
        this.filmId = filmId;
        this.lastUpdate = lastUpdate;
    }

    public int getFilm_id() {
        return filmId;
    }

    public void setFilmId(int filmId) {
        this.filmId = filmId;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public LocalDate getLastUpdate() {
        return lastUpdate;
    }

    public void setLastUpdate(LocalDate lastUpdate) {
        this.lastUpdate = lastUpdate;
    }

    
}
