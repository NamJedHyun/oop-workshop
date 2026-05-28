package com.example.securerecordsapp.model;

public class Record {

    private int id;
    private String name;
    private String email;

    public Record(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }
}