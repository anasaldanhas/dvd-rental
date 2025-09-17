package com.senai.infoa.dvdrental.models;

import java.time.LocalDateTime;

public class Inventory {
    
    // Atributos
    private Integer inventory_id;
    private Integer film_id;
    private Integer store_id;
    private LocalDateTime last_update;

    // Construtor
    public Inventory(Integer inventory_id, Integer film_id, Integer store_id, LocalDateTime last_update) {
        this.inventory_id = inventory_id;
        this.film_id = film_id;
        this.store_id = store_id;
        this.last_update = last_update;
    }

    // Getters
    public Integer getInventoryId() {
        return inventory_id;
    }

    public Integer getFilmId() {
        return film_id;
    }

    public Integer getStoreId() {
        return store_id;
    }

    public LocalDateTime getLastUpdate() {
        return last_update;
    }

    // Setters
    public void setInventoryId(Integer inventory_id) {
        this.inventory_id = inventory_id;
    }

    public void setFilmId(Integer film_id) {
        this.film_id = film_id;
    }

    public void setStoreId(Integer store_id) {
        this.store_id = store_id;
    }

    public void setLastUpdate(LocalDateTime last_update) {
        this.last_update = last_update;
    }
}