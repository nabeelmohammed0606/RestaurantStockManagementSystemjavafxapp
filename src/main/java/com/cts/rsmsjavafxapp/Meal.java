package com.cts.rsmsjavafxapp;

// meal class created to hold the meal name and id
public class Meal {
    private int id;
    private String name;

    public Meal(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() { return id; }
    public String getName() { return name; }

    @Override
    public String toString() {
        return name; // displays meal name in box
    }
}