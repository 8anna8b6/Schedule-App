package com.example.schedule;

import static com.example.schedule.CalendarUtils.*;

import android.content.Context;
import android.content.DialogInterface;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

// Import statements remain unchanged

public class EventAdapter extends ArrayAdapter<Event> {

    private static final String TAG = "EventAdapter";
    private final Context context;

    public EventAdapter(@NonNull Context context, List<Event> events){
        super(context, 0, events);
        this.context = context;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {

        Event event = getItem(position);
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.event_cell, parent, false);
        }

        TextView eventCellTv = convertView.findViewById(R.id.eventCellTv);
        Button deleteEventButton = convertView.findViewById(R.id.deleteEventButton);

        if (event != null) {
            String eventTitle = event.getName() + "  " + formattedTime(event.getTime());
            eventCellTv.setText(eventTitle);

            convertView.setOnLongClickListener(new View.OnLongClickListener() {
                public boolean onLongClick(View v) {
                    showOptionsDialog(event);
                    return true;
                }

                
            });
        }

        return convertView;
    }

    private void showOptionsDialog(final Event event) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        LayoutInflater inflater = ((AppCompatActivity) context).getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.options_dialog, null);
        builder.setView(dialogView);

        Button editButton = dialogView.findViewById(R.id.edit_btn);
        Button deleteButton = dialogView.findViewById(R.id.delete_btn);

        AlertDialog dialog = builder.create();

        editButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ((MainActivity) context).editButtonClick(event);
                dialog.dismiss();
            }
        });

        deleteButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDeleteDialog(event);
                dialog.dismiss();
            }
        });

        dialog.show();
    }

    private void showDeleteDialog(final Event event) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);

        LayoutInflater inflater = ((AppCompatActivity) context).getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.delete_dialog, null);
        builder.setView(dialogView);

        Button delete_btn = dialogView.findViewById(R.id.delete_btn);
        Button cancel_btn = dialogView.findViewById(R.id.cancel_btn);

        AlertDialog dialog = builder.create();


        delete_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ((MainActivity) context).deleteButtonClick(event);
                dialog.dismiss();
            }
        });

        cancel_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });

        dialog.show();
    }
}

