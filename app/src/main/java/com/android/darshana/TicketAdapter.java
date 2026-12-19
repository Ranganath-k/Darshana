package com.android.darshana;

import android.app.FragmentTransaction;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Layout;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class TicketAdapter extends RecyclerView.Adapter<TicketAdapter.MyViewHolder> {

    private final Context context;
    private final ArrayList<TicketModel> ticketModelArrayList;

    // Constructor
    public TicketAdapter(Context context, ArrayList<TicketModel> ticketModelArrayList) {
        this.context = context;
        this.ticketModelArrayList = ticketModelArrayList;
    }

    @NonNull
    @Override
    public TicketAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // to inflate the layout for each item of recycler view.
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.ticketcard_layout, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TicketAdapter.MyViewHolder holder, int position) {
        // to set data to textview and imageview of each card layout
        TicketModel model = ticketModelArrayList.get(position);
        holder.templeNameTV.setText(model.getTemple_name());
        holder.templeLocationTV.setText("" + model.getTemple_location());
        holder.templeIV.setImageResource(model.getTemple_image());
        holder.typeTV.setText(model.getType1());
        holder.countTV.setText(model.getCount());
        holder.dateTV.setText(model.getDate());
        holder.amountTV.setText(model.getAmount());
    }

    @Override
    public int getItemCount() {
        // this method is used for showing number of card items in recycler view
        return ticketModelArrayList.size();
    }

    // View holder class for initializing of your views such as TextView and Imageview
    public static class MyViewHolder extends RecyclerView.ViewHolder {
        private final ImageView templeIV;
        private final TextView templeNameTV;
        private final TextView templeLocationTV;
        private final TextView typeTV;
        private final TextView countTV;
        private final TextView dateTV;
        private final TextView amountTV;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            templeIV = itemView.findViewById(R.id.idIVTempleImage);
            templeNameTV = itemView.findViewById(R.id.idTVTempleName);
            templeLocationTV = itemView.findViewById(R.id.idTVTempleLocation);
            typeTV = itemView.findViewById(R.id.TvType);
            countTV = itemView.findViewById(R.id.TvCount);
            dateTV = itemView.findViewById(R.id.TvDate);
            amountTV = itemView.findViewById(R.id.TvAmount);
        }
    }
}

