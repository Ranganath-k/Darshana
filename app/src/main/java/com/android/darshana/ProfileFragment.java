package com.android.darshana;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class ProfileFragment extends Fragment {
    DatabaseReference databaseReference;
    ImageView avatartv;
    TextView nam, email,phn,rashi,dob;

    FloatingActionButton fab;
    ProgressDialog pd;
    private String Name,uid,emaill,phone,rash,dob1;
    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view= inflater.inflate(R.layout.fragment_profile, container, false);

        // getting current user data
        uid = FirebaseAuth.getInstance().getCurrentUser().getUid();
        FirebaseDatabase db=FirebaseDatabase.getInstance();
        DatabaseReference root=db.getReference().child("Users").child(uid);

        // Initialising the text view and imageview
        avatartv = view.findViewById(R.id.avatartv);
        nam = view.findViewById(R.id.nametv);
        email = view.findViewById(R.id.emailtv);
        phn = view.findViewById(R.id.mobno);
        rashi = view.findViewById(R.id.rashi);
        dob = view.findViewById(R.id.dob);
        fab = view.findViewById(R.id.fab);
        //Query query = databaseReference.orderByChild("email").equalTo(firebaseUser.getEmail());

        root.addValueEventListener(new ValueEventListener() {

            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                Name=dataSnapshot.child("Name").getValue().toString();
                emaill=dataSnapshot.child("Email").getValue().toString();
                phone=dataSnapshot.child("Mobile").getValue().toString();
                rash=dataSnapshot.child("Rashi").getValue().toString();
                dob1=dataSnapshot.child("DOB").getValue().toString();

                nam.setText("  "+Name);
                email.setText("  "+emaill);
                phn.setText("  "+phone);
                rashi.setText("  "+rash);
                dob.setText("  "+dob1);
            }

            @Override
            public void onCancelled(DatabaseError databaseError) {

            }
        });

        // On click we will open EditProfileActiity
        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //startActivity(new Intent(getActivity(), ProfileFragment.class));
            }
        });


        return view;
    }
}
