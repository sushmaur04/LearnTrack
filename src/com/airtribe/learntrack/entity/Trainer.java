package com.airtribe.learntrack.entity;

public class Trainer extends Person {

    private String expertise;
    private boolean  active;

    public Trainer(int id, String firstName, String lastName, String email) {
        super(id, firstName, lastName, email);
    }

    public String getExpertise() {
        return expertise;
    }

    public void setExpertise(String expertise) {
        this.expertise = expertise;
    }

    public boolean getActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public Trainer(int id, String firstName, String lastName, String email, String expertise, boolean active) {
        super(id, firstName, lastName, email);
        this.expertise = expertise;
        this.active = active;
    }

}
