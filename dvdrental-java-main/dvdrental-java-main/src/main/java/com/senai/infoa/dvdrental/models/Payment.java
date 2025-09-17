package com.senai.infoa.dvdrental.models;

import java.time.LocalDateTime;

public class Payment {
    
    // Atributos
    private Integer payment_id;
    private Integer customer_id;
    private Integer staff_id;
    private Integer rental_id;
    private Double amount;
    private LocalDateTime payment_date;

    // Construtor
    public Payment(Integer payment_id, Integer customer_id, Integer staff_id, Integer rental_id, Double amount, LocalDateTime payment_date) {
        this.payment_id = payment_id;
        this.customer_id = customer_id;
        this.staff_id = staff_id;
        this.rental_id = rental_id;
        this.amount = amount;
        this.payment_date = payment_date;
    }

    // Getters
    public Integer getPaymentId() {
        return payment_id;
    }

    public Integer getCustomerId() {
        return customer_id;
    }

    public Integer getStaffId() {
        return staff_id;
    }

    public Integer getRentalId() {
        return rental_id;
    }

    public Double getAmount() {
        return amount;
    }

    public LocalDateTime getPaymentDate() {
        return payment_date;
    }

    // Setters
    public void setPaymentId(Integer payment_id) {
        this.payment_id = payment_id;
    }

    public void setCustomerId(Integer customer_id) {
        this.customer_id = customer_id;
    }

    public void setStaffId(Integer staff_id) {
        this.staff_id = staff_id;
    }

    public void setRentalId(Integer rental_id) {
        this.rental_id = rental_id;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public void setPaymentDate(LocalDateTime payment_date) {
        this.payment_date = payment_date;
    }
}