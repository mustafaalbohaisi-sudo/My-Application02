package com.example.myapplication.models;

public class SocialMediaClass {
    private int id;
    private int image;
    private String name;
    private String date;
    private boolean status;

    public SocialMediaClass(int id, int image, String name, String date, boolean status) {
        this.id = id;
        this.image = image;
        this.name = name;
        this.date = date;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getImage() {
        return image;
    }

    public void setImage(int image) {
        this.image = image;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {

        this.status = status;
    }
}
