package com.senai.infoa.dvdrental.models;

import java.time.LocalDateTime;

public class Rental {
    
    // Atributos
    private Integer rental_id;
    private LocalDateTime rental_date;
    private Integer inventory_id;
    private Integer customer_id;
    private LocalDateTime return_date;
    private Integer staff_id;
    private LocalDateTime last_update;

    // Construtor
    public Rental(Integer rental_id, LocalDateTime rental_date, Integer inventory_id, Integer customer_id, LocalDateTime return_date, Integer staff_id, LocalDateTime last_update) {
        this.rental_id = rental_id;
        this.rental_date = rental_date;
        this.inventory_id = inventory_id;
        this.customer_id = customer_id;
        this.return_date = return_date;
        this.staff_id = staff_id;
        this.last_update = last_update;
    }

    // Getters
    public Integer getRentalId() {
        return rental_id;
    }

    public LocalDateTime getRentalDate() {
        return rental_date;
    }

    public Integer getInventoryId() {
        return inventory_id;
    }

    public Integer getCustomerId() {
        return customer_id;
    }

    public LocalDateTime getReturnDate() {
        return return_date;
    }

    public Integer getStaffId() {
        return staff_id;
    }

    public LocalDateTime getLastUpdate() {
        return last_update;
    }

    // Setters
    public void setRentalId(Integer rental_id) {
        this.rental_id = rental_id;
    }

    public void setRentalDate(LocalDateTime rental_date) {
        this.rental_date = rental_date;
    }

    public void setInventoryId(Integer inventory_id) {
        this.inventory_id = inventory_id;
    }

    public void setCustomerId(Integer customer_id) {
        this.customer_id = customer_id;
    }

    public void setReturnDate(LocalDateTime return_date) {
        this.return_date = return_date;
    }

    public void setStaffId(Integer staff_id) {
        this.staff_id = staff_id;
    }

    public void setLastUpdate(LocalDateTime last_update) {
        this.last_update = last_update;
    }
}