package com.senai.infoa.dvdrental.models;

import java.time.LocalDate;

public class Language {
    private int languageId;
    private String name;
    private LocalDate lastUpdate;

    public Language() {
    }

    public Language(int languageId, LocalDate lastUpdate, String name) {
        this.languageId = languageId;
        this.lastUpdate = lastUpdate;
        this.name = name;
    }

    public int getLanguageId() {
        return languageId;
    }

    public void setLanguageId(int languageId) {
        this.languageId = languageId;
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
