package com.senai.infoa.dvdrental.models;

import java.time.LocalDateTime;

public class Staff {

    // Atributos
    private Integer staff_id;
    private String first_name;
    private String last_name;
    private Integer address_id;
    private String email;
    private Integer store_id;
    private boolean active;
    private String username;
    private String password;
    private LocalDateTime last_update;
    private byte[] picture; // 'byte[]' é comumente usado para armazenar imagens em Java

    // Construtor
    public Staff(Integer staff_id, String first_name, String last_name, Integer address_id, String email, Integer store_id, boolean active, String username, String password, LocalDateTime last_update, byte[] picture) {
        this.staff_id = staff_id;
        this.first_name = first_name;
        this.last_name = last_name;
        this.address_id = address_id;
        this.email = email;
        this.store_id = store_id;
        this.active = active;
        this.username = username;
        this.password = password;
        this.last_update = last_update;
        this.picture = picture;
    }

    // Getters
    public Integer getStaffId() {
        return staff_id;
    }

    public String getFirstName() {
        return first_name;
    }

    public String getLastName() {
        return last_name;
    }

    public Integer getAddressId() {
        return address_id;
    }

    public String getEmail() {
        return email;
    }

    public Integer getStoreId() {
        return store_id;
    }

    public boolean isActive() {
        return active;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public LocalDateTime getLastUpdate() {
        return last_update;
    }

    public byte[] getPicture() {
        return picture;
    }

    // Setters
    public void setStaffId(Integer staff_id) {
        this.staff_id = staff_id;
    }

    public void setFirstName(String first_name) {
        this.first_name = first_name;
    }

    public void setLastName(String last_name) {
        this.last_name = last_name;
    }

    public void setAddressId(Integer address_id) {
        this.address_id = address_id;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setStoreId(Integer store_id) {
        this.store_id = store_id;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setLastUpdate(LocalDateTime last_update) {
        this.last_update = last_update;
    }

    public void setPicture(byte[] picture) {
        this.picture = picture;
    }
}