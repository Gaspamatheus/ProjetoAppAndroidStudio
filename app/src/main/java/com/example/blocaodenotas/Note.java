package com.example.blocaodenotas;


import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;


@Entity(tableName = "notes")
public class Note {
    @PrimaryKey(autoGenerate = true)
    public long id;


    @NonNull
    public String title = "";


    public String content = "";


    public long updatedAt;


    public Note(@NonNull String title, String content, long updatedAt) {
        this.title = title;
        this.content = content;
        this.updatedAt = updatedAt;
    }
}