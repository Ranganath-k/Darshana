package com.android.darshana;

import static android.content.ContentValues.TAG;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class TicketsFragment extends Fragment {
    int i;
    private String uid;

    String tempname,temploc,tempimg,type,date,count,amount;
    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View v= inflater.inflate(R.layout.fragment_tickets, container, false);
        RecyclerView ticketRV = v.findViewById(R.id.idRVTicket);

        uid = FirebaseAuth.getInstance().getCurrentUser().getUid();
        FirebaseDatabase db=FirebaseDatabase.getInstance();
        DatabaseReference root=db.getReference().child("Users").child(uid);

        // Here, we have created new array list and added data to it
        ArrayList<TicketModel> ticketModelArrayList = new ArrayList<TicketModel>();

        root.child("Tickets").addValueEventListener(new ValueEventListener() {

            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                for (DataSnapshot postSnapshot: dataSnapshot.getChildren()) {
                    tempname=postSnapshot.child("TempName").getValue().toString();
                    temploc=postSnapshot.child("TempLoca").getValue().toString();
                    tempimg=postSnapshot.child("TempImg").getValue().toString();
                    type=postSnapshot.child("Type").getValue().toString();
                    date=postSnapshot.child("Date").getValue().toString();
                    count=postSnapshot.child("Count").getValue().toString();
                    amount=postSnapshot.child("Amount").getValue().toString();
                  TicketModel tm=new TicketModel(tempname, temploc, Integer.parseInt(tempimg),type,date,count,amount);
                    ticketModelArrayList.add(tm);
                }

                TicketAdapter ticketAdapter = new TicketAdapter(getContext(), ticketModelArrayList);
                LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL, false);
                ticketRV.setLayoutManager(linearLayoutManager);
                ticketRV.setAdapter(ticketAdapter);

            }

            @Override
            public void onCancelled(DatabaseError databaseError) {
                Log.w(TAG, "loadPost:onCancelled", databaseError.toException());
            }
        });


        return v;
    }
}
