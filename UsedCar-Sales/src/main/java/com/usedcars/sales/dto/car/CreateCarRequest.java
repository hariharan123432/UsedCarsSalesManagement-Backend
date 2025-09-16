package com.usedcars.sales.dto.car;

public class CreateCarRequest {
    private String make;
    private String model;
    private int year;
    private int kilometersDriven;
    private String title;
    private String description;
    private double price;
    private String location;

    public CreateCarRequest() {}

    public CreateCarRequest(String make, String model, int year, int kilometersDriven,
                            String title, String description, double price, String location) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.kilometersDriven = kilometersDriven;
        this.title = title;
        this.description = description;
        this.price = price;
        this.location = location;
    }

    // Getters & Setters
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
}
