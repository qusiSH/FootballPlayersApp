package com.example.task1;

import android.app.Application;

import androidx.lifecycle.LiveData;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

public class MyRepository {
    private PlayerDao playerDao;

    private teamDao teamDao;
    public MyRepository(Application application){

        PlayersDataBase dataBase = PlayersDataBase.getDatabase(application);
        playerDao = dataBase.playerDao();
        teamDao = dataBase.teamDao();

    }

    void inserTeam(team team){
      PlayersDataBase.databaseWriteExecutor.execute(() ->{
          teamDao.inserTeam(team);
      });
    }


    void updateTeam(team team){
        PlayersDataBase.databaseWriteExecutor.execute(() ->{
            teamDao.updateTeam(team);
        });
    }


    void deleteTeam(team team){
        PlayersDataBase.databaseWriteExecutor.execute(() ->{
            teamDao.deleteTeam(team);
        });
    }


    LiveData<List<team>> getAllTeams(){
        return teamDao.getAllTeams();
    }

    LiveData<List<team>> getTeamById(int teamId){
        return teamDao.getTeamById(teamId);
    }

    void insertPlayer(Player player){
        PlayersDataBase.databaseWriteExecutor.execute(() ->{
            playerDao.insertPlayer(player);
        });
    }


    void updatePlayer(Player player){
        PlayersDataBase.databaseWriteExecutor.execute(() ->{
            playerDao.updatePlayer(player);
        });
    }


    void deletePlayer(Player player){
        PlayersDataBase.databaseWriteExecutor.execute(() ->{
            playerDao.deletePlayer(player);
        });
    }


    LiveData<List<Player>> getAllPlayers(){
        return playerDao.getAllPlayers();
    }

    LiveData<List<Player>> getAllPlayerByTeamId(int teamId){
        return playerDao.getAllPlayerByTeamId(teamId);
    }
}
