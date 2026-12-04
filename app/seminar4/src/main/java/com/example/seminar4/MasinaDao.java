package com.example.seminar4;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface MasinaDao {

    @Insert
    void insert(Masina masina);

    @Query("SELECT * FROM masini")
    List<Masina> getAll();

    @Query("SELECT * FROM masini WHERE marca = :marca")
    List<Masina> getByMarca(String marca);

    @Update
    void update(Masina masina);

    @Delete
    void delete(Masina masina);
}