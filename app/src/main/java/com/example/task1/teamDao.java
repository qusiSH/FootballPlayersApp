package com.example.task1;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Entity;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface teamDao {
    @Insert
    void inserTeam(team team);

    @Update
    void updateTeam(team team);

    @Delete
    void deleteTeam(team team);

    @Query("SELECT * FROM team")
    LiveData<List<team>> getAllTeams();

    @Query("SELECT * FROM team WHERE id =:teamId")
    LiveData<List<team>> getTeamById(int teamId);
}
