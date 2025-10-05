package com.example.blocaodenotas;


import android.content.Intent;
import android.os.Bundle;


import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;


import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;


public class MainActivity extends AppCompatActivity {


    public static final String EXTRA_NOTE_ID = "extra_note_id";


    private NoteViewModel vm;
    private NoteAdapter adapter;
    private RecyclerView recycler;


    private Note lastDeleted; // para desfazer


    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        vm = new ViewModelProvider(this).get(NoteViewModel.class);
        recycler = findViewById(R.id.recycler);
        recycler.setLayoutManager(new LinearLayoutManager(this));


        adapter = new NoteAdapter(note -> {
            Intent i = new Intent(MainActivity.this, EditNoteActivity.class);
            i.putExtra(EXTRA_NOTE_ID, note.id);
            startActivity(i);
        });
        recycler.setAdapter(adapter);


        vm.getAllNotes().observe(this, notes -> adapter.submitList(notes));


        FloatingActionButton fab = findViewById(R.id.fab);
        fab.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, EditNoteActivity.class));
        });


// Swipe para deletar
        ItemTouchHelper ith = new ItemTouchHelper(new ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.LEFT | ItemTouchHelper.RIGHT) {
            @Override public boolean onMove(RecyclerView rv, RecyclerView.ViewHolder vh, RecyclerView.ViewHolder tgt) { return false; }
            @Override public void onSwiped(RecyclerView.ViewHolder vh, int dir) {
                int pos = vh.getBindingAdapterPosition();
                lastDeleted = adapter.getCurrentList().get(pos);
                vm.delete(lastDeleted);
                Snackbar.make(recycler, "Nota deletada", Snackbar.LENGTH_LONG)
                        .setAction("Desfazer", v -> {
                            if (lastDeleted != null) vm.insert(lastDeleted.title, lastDeleted.content);
                        }).show();
            }
        });
        ith.attachToRecyclerView(recycler);
    }
}