package com.example.task1;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Database(entities = {Player.class, team.class}, version = 1, exportSchema = true)
public abstract class PlayersDataBase extends RoomDatabase {

    public abstract PlayerDao playerDao();
    public abstract teamDao teamDao();

    private static volatile PlayersDataBase INSTANCE;

    private static final int NUMBER_OF_THREADS = 4;

    static final ExecutorService databaseWriteExecutor =
            Executors.newFixedThreadPool(NUMBER_OF_THREADS);

    private static final RoomDatabase.Callback roomCallback =
            new RoomDatabase.Callback() {
                @Override
                public void onCreate(@NonNull SupportSQLiteDatabase db) {
                    super.onCreate(db);

                    databaseWriteExecutor.execute(() -> {
                        teamDao dao = INSTANCE.teamDao();

                        dao.inserTeam(new team("Barcelona", 5));
                        dao.inserTeam(new team("Real Madrid", 15));
                        dao.inserTeam(new team("Manchester City", 10));
                        dao.inserTeam(new team("Liverpool", 6));
                    });
                }
            };

    static PlayersDataBase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (PlayersDataBase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                                    context.getApplicationContext(),
                                    PlayersDataBase.class,
                                    "players_database")
                            .addCallback(roomCallback)
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}