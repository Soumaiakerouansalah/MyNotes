package com.example.mynotees.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.mynotees.R;
import com.example.mynotees.adapters.NoteAdapter;
import com.example.mynotees.models.Note;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class NoteListActivity extends AppCompatActivity {

    private ArrayList<Note> notes;
    private NoteAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_note_list);

        ListView listView = findViewById(R.id.listViewNotes);
        FloatingActionButton btnAdd = findViewById(R.id.btnAdd);
        FloatingActionButton btnCamera = findViewById(R.id.btnCamera);

        notes = new ArrayList<>();
        adapter = new NoteAdapter(this, notes);
        listView.setAdapter(adapter);

        // Ajouter une note
        btnAdd.setOnClickListener(v -> {
            startActivityForResult(
                    new Intent(this, AddNoteActivity.class),
                    1
            );
        });

        // Ouvrir la caméra
        btnCamera.setOnClickListener(v -> {
            Intent intent = new Intent(this, CameraActivity.class);
            startActivity(intent);
        });

        // Détails note
        listView.setOnItemClickListener((parent, view, position, id) -> {
            Intent intent = new Intent(this, DetailsNoteActivity.class);
            intent.putExtra("note", notes.get(position));
            startActivity(intent);
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 1 && resultCode == RESULT_OK && data != null) {
            Note note = (Note) data.getSerializableExtra("note");
            notes.add(note);
            adapter.notifyDataSetChanged();
        }
    }
}
