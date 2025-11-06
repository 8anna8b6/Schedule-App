package com.example.schedule;

import static android.system.Os.remove;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity implements calendarAddapter.OnItemListener {

    private TextView monthYearText;
    private RecyclerView calendarRecyclerView;
    private ListView eventListView;
    private EventAdapter eventAdapter;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        initWidgets();
        CalendarUtils.selectedDate = LocalDate.now();
        setMonthView();
        Event.loadEvents(this);
        setEventAdapter();

    }

    private void setMonthView() {
        monthYearText.setText(monthYearFromDate(CalendarUtils.selectedDate));
        ArrayList<LocalDate> daysInMonth = daysInMonthArray(CalendarUtils.selectedDate);
        calendarAddapter calendarAddapter = new calendarAddapter(daysInMonth, this);
        RecyclerView.LayoutManager layoutManager = new GridLayoutManager(getApplicationContext(), 7);
        calendarRecyclerView.setLayoutManager(layoutManager);
        calendarRecyclerView.setAdapter(calendarAddapter);
        setEventAdapter();

    }

    private ArrayList<LocalDate> daysInMonthArray(LocalDate date) {
        ArrayList<LocalDate> daysInMonthArray = new ArrayList<>();
        YearMonth yearMonth = YearMonth.from(date);
        int daysInMonth = yearMonth.lengthOfMonth();
        LocalDate firstOfMonth = CalendarUtils.selectedDate.withDayOfMonth(1);
        int dayOfWeek = firstOfMonth.getDayOfWeek().getValue();
        for (int i = 1; i <= 42; i++) {
            if (i <= dayOfWeek || i > daysInMonth + dayOfWeek) {
                daysInMonthArray.add(null);
            } else {
                daysInMonthArray.add(LocalDate.of(CalendarUtils.selectedDate.getYear(), CalendarUtils.selectedDate.getMonth(), i - dayOfWeek));
            }
        }
        return daysInMonthArray;
    }

    private String monthYearFromDate(LocalDate date) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMMM yyyy");
        return date.format(formatter);
    }

    private void initWidgets() {
        calendarRecyclerView = findViewById(R.id.calendarRecyclerView);
        monthYearText = findViewById(R.id.monthYearTV);
        eventListView = findViewById(R.id.eventListView);

    }

    public void previousMonthAction(View view) {
        CalendarUtils.selectedDate = CalendarUtils.selectedDate.minusMonths(1);
        setMonthView();
    }

    public void nextMonthAction(View view) {
        CalendarUtils.selectedDate = CalendarUtils.selectedDate.plusMonths(1);
        setMonthView();
    }


    @Override
    public void onItemClick(int position, LocalDate date) {
        if (date != null) {
            String message = "Selected Date " + date + " " + monthYearFromDate(CalendarUtils.selectedDate);
            Toast.makeText(this, message, Toast.LENGTH_LONG).show();
            CalendarUtils.selectedDate = date;
            setMonthView();
        }
    }

    public void newTaskAction(View view) {
        startActivity(new Intent(this, EventEditActivity.class));

    }

    @Override
    protected void onResume() {
        super.onResume();
        setEventAdapter();
    }
    private void setEventAdapter() {
        /*ArrayList<Event> dailyEvents = Event.eventsForDate(CalendarUtils.selectedDate);
        EventAdapter eventAdapter = new EventAdapter(MainActivity.this, dailyEvents);
        eventListView.setAdapter(eventAdapter);*/

        ArrayList<Event> dailyEvents = Event.eventsForDate(CalendarUtils.selectedDate);

        // Update the existing adapter if it exists
        if (eventAdapter == null) {
            eventAdapter = new EventAdapter(MainActivity.this, dailyEvents);
            eventListView.setAdapter(eventAdapter);
        } else {
            eventAdapter.clear();
            eventAdapter.addAll(dailyEvents);
            eventAdapter.notifyDataSetChanged();
        }
    }


    public void editButtonClick(Event event) {

        Event.eventList.remove(event);
        Event.saveEvents(this);
        setEventAdapter();
        Intent intent = new Intent(this, EventEditActivity.class);
        startActivity(intent);
    }

    public void deleteButtonClick(Event event) {

        Event.eventList.remove(event);
        Event.saveEvents(this);
        setEventAdapter();
        Toast.makeText(this, "Event deleted successfully", Toast.LENGTH_SHORT).show();
    }
}