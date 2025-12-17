package com.example.mynotees.activities;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.mynotees.R;
import com.example.mynotees.models.Note;

public class DetailsNoteActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details_note);

        Note note = (Note) getIntent().getSerializableExtra("note");

        ((TextView) findViewById(R.id.tvNom)).setText(note.getNom());
        ((TextView) findViewById(R.id.tvDesc)).setText(note.getDescription());
        ((TextView) findViewById(R.id.tvDate)).setText(note.getDate());
        ((TextView) findViewById(R.id.tvPriorite)).setText(note.getPriorite());
    }
}
