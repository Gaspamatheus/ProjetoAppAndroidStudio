package com.example.blocaodenotas;


import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;


import java.util.List;


@Dao
public interface NoteDao {
    @Query("SELECT * FROM notes ORDER BY updatedAt DESC")
    LiveData<List<Note>> getAll();


    @Query("SELECT * FROM notes WHERE id = :id LIMIT 1")
    LiveData<Note> getById(long id);


    @Insert
    long insert(Note note);


    @Update
    int update(Note note);


    @Delete
    int delete(Note note);
}