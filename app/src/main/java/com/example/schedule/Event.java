package com.example.schedule;

import android.content.Context;
import android.content.SharedPreferences;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

public class Event {

    public static ArrayList<Event> eventList = new ArrayList<>();
    public static ArrayList<Event> eventsForDate(LocalDate date){
        ArrayList<Event> events = new ArrayList<>();
        for(Event event : eventList){
            if(event.getDate().equals(date)){
                events.add(event);
            }
        }
        return events;
    }
    private String name;
    private LocalDate date;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public LocalTime getTime() {
        return time;
    }

    public void setTime(LocalTime time) {
        this.time = time;
    }

    private LocalTime time;

    public Event(String name, LocalDate date, LocalTime time) {
        this.name = name;
        this.date = date;
        this.time = time;
    }
    public static void saveEvents(Context context) {
        SharedPreferences preferences = context.getSharedPreferences("Events", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = preferences.edit();

        Gson gson = new Gson();
        String eventsJson = gson.toJson(eventList);
        editor.putString("events", eventsJson);

        editor.apply();
    }

    public static void loadEvents(Context context) {
        SharedPreferences preferences = context.getSharedPreferences("Events", Context.MODE_PRIVATE);
        String eventsJson = preferences.getString("events", "");

        if (!eventsJson.isEmpty()) {
            Gson gson = new Gson();
            Type eventType = new TypeToken<ArrayList<Event>>(){}.getType();
            eventList = gson.fromJson(eventsJson, eventType);
        }
    }
}
