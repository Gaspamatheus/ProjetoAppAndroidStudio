package com.example.blocaodenotas;


import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;


import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;


public class EditNoteActivity extends AppCompatActivity {


    private EditText etTitle, etContent;
    private Button btnSave;
    private NoteViewModel vm;


    private long noteId = 0L;


    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_note);


        etTitle = findViewById(R.id.etTitle);
        etContent = findViewById(R.id.etContent);
        btnSave = findViewById(R.id.btnSave);


        vm = new ViewModelProvider(this).get(NoteViewModel.class);


        if (getIntent() != null && getIntent().hasExtra(MainActivity.EXTRA_NOTE_ID)) {
            noteId = getIntent().getLongExtra(MainActivity.EXTRA_NOTE_ID, 0L);
            if (noteId > 0) {
                vm.getNoteById(noteId).observe(this, note -> {
                    if (note != null) {
                        etTitle.setText(note.title);
                        etContent.setText(note.content);
                    }
                });
            }
        }


        btnSave.setOnClickListener(v -> {
            String title = etTitle.getText().toString().trim();
            String content = etContent.getText().toString();


            if (TextUtils.isEmpty(title) && TextUtils.isEmpty(content)) {
                Toast.makeText(this, "Escreva algo antes de salvar", Toast.LENGTH_SHORT).show();
                return;
            }


            if (noteId > 0) {
                vm.update(noteId, title, content);
                Toast.makeText(this, "Nota atualizada", Toast.LENGTH_SHORT).show();
            } else {
                vm.insert(title, content);
                Toast.makeText(this, "Nota criada", Toast.LENGTH_SHORT).show();
            }
            finish();
        });
    }
}