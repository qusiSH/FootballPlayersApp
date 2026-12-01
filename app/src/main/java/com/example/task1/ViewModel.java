package com.example.task1;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import java.util.List;

public class ViewModel extends AndroidViewModel {
    MyRepository myRepository;

    public ViewModel(@NonNull Application application) {
        super(application);
        myRepository = new MyRepository(application);
    }

    void inserTeam(team team) {
        myRepository.inserTeam(team);
    }


    void updateTeam(team team) {
        myRepository.updateTeam(team);
    }


    void deleteTeam(team team) {
        myRepository.deleteTeam(team);
    }


    LiveData<List<team>> getAllTeams() {
        return myRepository.getAllTeams();
    }

    LiveData<List<team>> getTeamById(int teamId) {
        return myRepository.getTeamById(teamId);
    }

    void insertPlayer(Player player) {
        myRepository.insertPlayer(player);
    }


    void updatePlayer(Player player) {
        myRepository.updatePlayer(player);
    }


    void deletePlayer(Player player) {
        myRepository.deletePlayer(player);
    }


    LiveData<List<Player>> getAllPlayers() {
        return myRepository.getAllPlayers();
    }

    LiveData<List<Player>> getAllPlayerByTeamId(int teamId) {
        return myRepository.getAllPlayerByTeamId(teamId);
    }
}
