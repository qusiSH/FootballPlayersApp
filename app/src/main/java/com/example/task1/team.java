package com.example.task1;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity
public class team {
    @PrimaryKey(autoGenerate = true)
    private int id;

    private String name;

    private int noOfCups;

    @Ignore
    public team(int id, String name, int noOfCups) {
        this.id = id;
        this.name = name;
        this.noOfCups = noOfCups;
    }

    public team(String name, int noOfCups) {
        this.name = name;
        this.noOfCups = noOfCups;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getNoOfCups() {
        return noOfCups;
    }

    public void setNoOfCups(int noOfCups) {
        this.noOfCups = noOfCups;
    }
}
