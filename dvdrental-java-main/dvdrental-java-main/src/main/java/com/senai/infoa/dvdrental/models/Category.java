package com.senai.infoa.dvdrental.models;
import java.time.LocalDate;

public class Category {

    private int id;
    private String name;
    private LocalDate lastUpdate;

    public Category() {}

    public Category(int id, String name, LocalDate lastUpdate) {
        this.id = id;
        this.name = name;
        this.lastUpdate = lastUpdate;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getLastUpdate() {
        return lastUpdate;
    }

    public void setLastUpdate(LocalDate lastUpdate) {
        this.lastUpdate = lastUpdate;
    }
    
    

}
