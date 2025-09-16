package com.usedcars.sales.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "cars")
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String make;
    private String model;
    private int year;
    private int kilometersDriven;
    private String title;
    private String description;
    private double price;
    private String location;
    private String status; // AVAILABLE, SOLD

    @ManyToOne
    @JoinColumn(name = "seller_id")
    private User seller;

    public Car() {}

    public Car(Long id, String make, String model, int year, int kilometersDriven,
               String title, String description, double price, String location,
               String status, User seller) {
        this.id = id;
        this.make = make;
        this.model = model;
        this.year = year;
        this.kilometersDriven = kilometersDriven;
        this.title = title;
        this.description = description;
        this.price = price;
        this.location = location;
        this.status = status;
        this.seller = seller;
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getMake() { return make; }
    public void setMake(String make) { this.make = make; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public int getKilometersDriven() { return kilometersDriven; }
    public void setKilometersDriven(int kilometersDriven) { this.kilometersDriven = kilometersDriven; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public User getSeller() { return seller; }
    public void setSeller(User seller) { this.seller = seller; }
}
