package com.hotel.booking.model;

import jakarta.persistence.*;

@Entity
public class Guest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;

    public Guest() {}

    // Getters & Setters
    public Long getId() { return id; }

    public String getName() {
        return name;
    }
    public void setName(String name) {

        this.name = name;
    }

    public String getEmail() {

        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
}
