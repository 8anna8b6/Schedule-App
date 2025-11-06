package com.example.schedule;

import android.app.TimePickerDialog;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.TimePicker;
import java.util.Date;

import androidx.appcompat.app.AppCompatActivity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;

public class EventEditActivity extends AppCompatActivity {
    private EditText taskName;
    private TextView taskTimeTV, taskDateTV;
    private LocalTime time;
    private Button time_btn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_event_edit);
        initWidgets();

        time = LocalTime.now();
        taskDateTV.setText("Date: " + CalendarUtils.formattedDate(CalendarUtils.selectedDate));
        updateTaskTime();

        time_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showTimePickerDialog();
            }
        });

    }
    @Override
    protected void onPause() {
        super.onPause();

    }


    private void initWidgets() {
        taskName = findViewById(R.id.taskNameTV);
        taskTimeTV = findViewById(R.id.taskTimeTV);
        taskDateTV = findViewById(R.id.taskDateTV);
        time_btn = findViewById(R.id.time_btn);
    }

    private void showTimePickerDialog() {
        int hour = time.getHour();
        int minute = time.getMinute();

        TimePickerDialog timePickerDialog = new TimePickerDialog(
                this,
                new TimePickerDialog.OnTimeSetListener() {
                    @Override
                    public void onTimeSet(TimePicker view, int hourOfDay, int minute) {
                        time = LocalTime.of(hourOfDay, minute);
                        updateTaskTime();
                    }
                },
                hour,
                minute,
                android.text.format.DateFormat.is24HourFormat(this)
        );

        timePickerDialog.show();
    }

    private void updateTaskTime() {
        taskTimeTV.setText("Time: " + CalendarUtils.formattedTime(time));
    }

    public void saveTaskAction(View view) {
        String eventName = taskName.getText().toString();
        Event newEvent = new Event(eventName, CalendarUtils.selectedDate, time);
        Event.eventList.add(newEvent);

        // Save the events
        Event.saveEvents(this);

        finish();
    }

}
