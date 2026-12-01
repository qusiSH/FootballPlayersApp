package com.example.task1;

import android.graphics.Bitmap;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;

import java.util.Date;

@Entity(foreignKeys = @ForeignKey(entity = team.class , parentColumns = {"id"} , childColumns = {"teamId"}))
@TypeConverters({Converters.class})
public class Player {
    @PrimaryKey(autoGenerate = true)
    private int id;

    private String name;

    private int shirtNO;

    private Date dateOfBirth;

    private int teamId;
    private Bitmap photo;

    public Player(String name, int shirtNO, Date dateOfBirth , int teamId , Bitmap photo) {
        this.name = name;
        this.shirtNO = shirtNO;
        this.dateOfBirth = dateOfBirth;
        this.teamId = teamId;
        this.photo = photo;
    }

    @Ignore
    public Player(int id, String name, int shirtNO, Date dateOfBirth , int teamId , Bitmap photo) {
        this.id = id;
        this.name = name;
        this.shirtNO = shirtNO;
        this.dateOfBirth = dateOfBirth;
        this.teamId = teamId;
        this.photo = photo;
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

    public int getShirtNO() {
        return shirtNO;
    }

    public void setShirtNO(int shirtNO) {
        this.shirtNO = shirtNO;
    }

    public Date getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(Date dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }


    public int getTeamId() {
        return teamId;
    }

    public void setTeamId(int teamId) {
        this.teamId = teamId;
    }

    public Bitmap getPhoto() {
        return photo;
    }

    public void setPhoto(Bitmap photo) {
        this.photo = photo;
    }

    @Override
    public String toString() {
        return "Player{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", shirtNO=" + shirtNO +
                ", DateOfBirth=" + dateOfBirth +
                ", teamId=" + teamId +
                ", photo=" + photo +
                '}';
    }
}
