package com.example.schedule;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.time.LocalDate;
import java.util.ArrayList;

public class calendarAddapter extends RecyclerView.Adapter<calendarViewHolder> {

    private  final ArrayList<LocalDate> days;
    private final OnItemListener onItemListener;
    public calendarAddapter(ArrayList<LocalDate> days, OnItemListener onItemListener) {
        this.days = days;
        this.onItemListener = onItemListener;
    }

    @NonNull
    @Override
    public calendarViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        View view = inflater.inflate(R.layout.calendar_cell,parent,false);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = (int)(parent.getHeight() * 0.16666666);
        return new calendarViewHolder(view,onItemListener,days);
    }

    @Override
    public void onBindViewHolder(@NonNull calendarViewHolder holder, int position) {
        final LocalDate date = days.get(position);
        if(date == null){
            holder.dayOfMonth.setText("");
        }
        else{
            holder.dayOfMonth.setText(String.valueOf(date.getDayOfMonth()));
            if(date.equals(CalendarUtils.selectedDate)){
                holder.parentView.setBackgroundResource(R.drawable.round_light_blue);
            }
        }
    }


    @Override
    public int getItemCount() {
        return days.size();
    }
    public interface OnItemListener{
        void onItemClick(int position,LocalDate date);
    }
}
