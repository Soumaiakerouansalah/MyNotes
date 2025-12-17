package com.example.mynotees.activities;


import android.content.Intent;
import android.os.Bundle;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

import com.example.mynotees.R;
import com.example.mynotees.models.Note;

public class AddNoteActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_note);

        EditText etNom = findViewById(R.id.etNom);
        EditText etDesc = findViewById(R.id.etDesc);
        EditText etDate = findViewById(R.id.etDate);
        Spinner spinner = findViewById(R.id.spinnerPriorite);
        Button btnSave = findViewById(R.id.btnSave);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                new String[]{"Basse", "Moyenne", "Haute"}
        );
        spinner.setAdapter(adapter);

        btnSave.setOnClickListener(v -> {
            Note note = new Note(
                    etNom.getText().toString(),
                    etDesc.getText().toString(),
                    etDate.getText().toString(),
                    spinner.getSelectedItem().toString()
            );

            Intent intent = new Intent();
            intent.putExtra("note", note);
            setResult(RESULT_OK, intent);
            finish();
        });
    }
}
