package com.example.myapplication.model;


public class Job {
    private String id;
    private String title;
    private String description;
    private double pay;
    private String date;       // simple String like "2025-11-22"
    private String location;   // city / address
    private String createdBy;  // userId of poster
    private String status;     // "open", "taken", "done"

    public Job() {}

    public Job(String id, String title, String description, double pay,
               String date, String location, String createdBy, String status) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.pay = pay;
        this.date = date;
        this.location = location;
        this.createdBy = createdBy;
        this.status = status;
    }

    // Getters & setters...

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPay() {
        return pay;
    }

    public void setPay(double pay) {
        this.pay = pay;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
