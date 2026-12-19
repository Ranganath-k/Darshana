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

public class TempleAdapter extends RecyclerView.Adapter<TempleAdapter.MyViewHolder> {

    private final Context context;
    private final ArrayList<TempleModel> templeModelArrayList;

    // Constructor
    public TempleAdapter(Context context, ArrayList<TempleModel> templeModelArrayList) {
        this.context = context;
        this.templeModelArrayList = templeModelArrayList;
    }

    @NonNull
    @Override
    public TempleAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // to inflate the layout for each item of recycler view.
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.card_layout, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TempleAdapter.MyViewHolder holder, int position) {
        // to set data to textview and imageview of each card layout
        TempleModel model = templeModelArrayList.get(position);
        holder.templeNameTV.setText(model.getTemple_name());
        holder.templeLocationTV.setText("" + model.getTemple_location());
        holder.templeIV.setImageResource(model.getTemple_image());
        holder.cardlayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Bundle bundle = new Bundle();
                bundle.putString("tempname",model.getTemple_name() );
                bundle.putString("temploc", model.getTemple_location());
                bundle.putInt("tempimg",model.getTemple_image());
                BookingFragment bookFragment = new BookingFragment();
                bookFragment.setArguments(bundle);

                AppCompatActivity activity = (AppCompatActivity) v.getContext();
                activity.getSupportFragmentManager().beginTransaction().replace(R.id.nav_host_fragment, bookFragment).addToBackStack(null).commit();
            }
        });
    }

    @Override
    public int getItemCount() {
        // this method is used for showing number of card items in recycler view
        return templeModelArrayList.size();
    }

    // View holder class for initializing of your views such as TextView and Imageview
    public static class MyViewHolder extends RecyclerView.ViewHolder {
        private final ImageView templeIV;
        private final TextView templeNameTV;
        private final TextView templeLocationTV;
        private final RelativeLayout cardlayout;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            cardlayout=itemView.findViewById(R.id.relatecard);
            templeIV = itemView.findViewById(R.id.idIVTempleImage);
            templeNameTV = itemView.findViewById(R.id.idTVTempleName);
            templeLocationTV = itemView.findViewById(R.id.idTVTempleLocation);
        }
    }
}

