package com.example.blocaodenotas;


import android.app.Application;


import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;


import java.util.List;


public class NoteViewModel extends AndroidViewModel {
    private final NoteDao noteDao;
    private final LiveData<List<Note>> allNotes;


    public NoteViewModel(@NonNull Application application) {
        super(application);
        AppDatabase db = AppDatabase.getInstance(application);
        noteDao = db.noteDao();
        allNotes = noteDao.getAll();
    }


    public LiveData<List<Note>> getAllNotes() { return allNotes; }


    public LiveData<Note> getNoteById(long id) { return noteDao.getById(id); }


    public void insert(String title, String content) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            Note n = new Note(title, content, System.currentTimeMillis());
            noteDao.insert(n);
        });
    }


    public void update(long id, String title, String content) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            Note n = new Note(title, content, System.currentTimeMillis());
            n.id = id;
            noteDao.update(n);
        });
    }


    public void delete(Note note) {
        AppDatabase.databaseWriteExecutor.execute(() -> noteDao.delete(note));
    }
}