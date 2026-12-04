package com.example.seminar4;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {Masina.class}, version = 1, exportSchema = false)
public abstract class MasiniDatabase extends RoomDatabase {

    public abstract MasinaDao masinaDao();

    private static MasiniDatabase instanta;

    public static MasiniDatabase getInstance(Context context) {
        if (instanta == null) {
            instanta = Room.databaseBuilder(context.getApplicationContext(),
                            MasiniDatabase.class, "masini_db")
                    .allowMainThreadQueries()
                    .build();
        }
        return instanta;
    }
}