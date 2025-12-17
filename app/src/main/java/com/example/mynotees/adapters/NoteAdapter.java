package com.example.mynotees.adapters;


import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import com.example.mynotees.R;
import com.example.mynotees.models.Note;

import java.util.List;

public class NoteAdapter extends ArrayAdapter<Note> {

    public NoteAdapter(Context context, List<Note> notes) {
        super(context, 0, notes);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_note, parent, false);
        }

        Note note = getItem(position);

        TextView tvNom = convertView.findViewById(R.id.tvNom);
        TextView tvDate = convertView.findViewById(R.id.tvDate);

        tvNom.setText(note.getNom());
        tvDate.setText(note.getDate());

        // Couleur selon la priorité
        int color;
        switch (note.getPriorite()) {
            case "Haute":
                color = R.color.green;
                break;
            case "Moyenne":
                color = R.color.orange;
                break;
            default:
                color = R.color.red;
        }

        convertView.setBackgroundColor(
                ContextCompat.getColor(getContext(), color)
        );

        return convertView;
    }
}
