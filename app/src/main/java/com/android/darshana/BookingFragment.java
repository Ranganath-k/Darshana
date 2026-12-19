package com.android.darshana;

import static android.content.ContentValues.TAG;

import android.app.DatePickerDialog;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import org.w3c.dom.Text;

import java.util.Calendar;
import java.util.HashMap;


public class BookingFragment extends Fragment {
Spinner s1;
RadioButton r1,r2;
EditText num,date;
TextView amt,templeNameTV,templeLocationTV;;
Button b1;
ImageView templeIV;
int tamount;
    int i;
    private String uid;

    private int mYear, mMonth, mDay, mHour, mMinute;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View v= inflater.inflate(R.layout.fragment_booking, container, false);
        s1=(Spinner) v.findViewById(R.id.sp2);
        r1=(RadioButton) v.findViewById(R.id.rb1);
        r2=(RadioButton) v.findViewById(R.id.rb2);
        num=(EditText) v.findViewById(R.id.count);
        date=(EditText) v.findViewById(R.id.date);
        amt=(TextView) v.findViewById(R.id.amount);
        b1=(Button) v.findViewById(R.id.b1);
        templeIV = v.findViewById(R.id.idIVTempleImage);
        templeNameTV = v.findViewById(R.id.idTVTempleName);
        templeLocationTV = v.findViewById(R.id.idTVTempleLocation);

        Bundle bundle = this.getArguments();
        if(bundle != null){
           templeNameTV.setText(bundle.get("tempname").toString());
           templeLocationTV.setText(bundle.get("temploc").toString());
           templeIV.setImageResource(bundle.getInt("tempimg"));
        }

        uid = FirebaseAuth.getInstance().getCurrentUser().getUid();

        FirebaseDatabase db=FirebaseDatabase.getInstance();
        DatabaseReference root=db.getReference().child("Users").child(uid);
        //count the tickets
        root.child("Tickets").addValueEventListener(new ValueEventListener() {

            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                i=0;
                for (DataSnapshot postSnapshot: dataSnapshot.getChildren()) {
                    i++;
                }
            }

            @Override
            public void onCancelled(DatabaseError databaseError) {
                // Getting Post failed, log a message
                Log.w(TAG, "loadPost:onCancelled", databaseError.toException());
                // ...
            }
        });

// Get Current Date
        final Calendar c = Calendar.getInstance();
        mYear = c.get(Calendar.YEAR);
        mMonth = c.get(Calendar.MONTH);
        mDay = c.get(Calendar.DAY_OF_MONTH);
        date.setText(mDay+ "-" + (mMonth + 1) + "-" + mYear);
        date.setInputType(0);
        date.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (v == date) {
                    DatePickerDialog datePickerDialog = new DatePickerDialog(getContext(), new DatePickerDialog.OnDateSetListener() {

                        @Override
                        public void onDateSet(DatePicker view, int year,
                                              int monthOfYear, int dayOfMonth) {

                            date.setText(dayOfMonth + "-" + (monthOfYear + 1) + "-" + year);

                        }
                    }, mYear, mMonth, mDay);
                    datePickerDialog.show();
                }}
        });

        r2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                s1.setEnabled(false);
                Toast.makeText(getContext(), "50 Rupees per person",Toast.LENGTH_SHORT).show();
            }
        });


r1.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
        s1.setEnabled(true);
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(getContext(),R.array.pujas,R.layout.spinner_list);
// Specify the layout to use when the list of choices appears

        adapter.setDropDownViewResource(R.layout.spinner_dropdown_item);
// Apply the adapter to the spinner
        s1.setAdapter(adapter);

    }
});

num.addTextChangedListener(new TextWatcher() {
    @Override
    public void beforeTextChanged(CharSequence s, int start, int count, int after) {
    }

    @Override
    public void onTextChanged(CharSequence s, int start, int before, int count) {
    }

    @Override
    public void afterTextChanged(Editable s) {
        if(r1.isChecked()){
            String str=s1.getSelectedItem().toString();
            String tt=str.substring(str.length()-4,str.length()-1);
            if(!tt.isEmpty()){
                tamount = (Integer.parseInt(tt));
                amt.setText("Amount=" + tamount);
            }

        }else if(r2.isChecked()){
            tamount=0;
            String tt=num.getText().toString();
            if(!tt.isEmpty()){
                tamount = (Integer.parseInt(tt)) * 50;
                amt.setText("Amount=" + tamount);
            }
        }else{
            Toast.makeText(getContext(), "Please select any one option",Toast.LENGTH_SHORT).show();
        }

    }
});

 b1.setOnClickListener(new View.OnClickListener() {
     @Override
     public void onClick(View v) {
         HashMap<String ,String> um=new HashMap<>();
         um.put("TempName",bundle.get("tempname").toString());
         um.put("TempLoca",bundle.get("temploc").toString());
         int img=bundle.getInt("tempimg");
         um.put("TempImg",Integer.toString(img));
         um.put("Count",num.getText().toString());
         um.put("Date",date.getText().toString());
         um.put("Amount",Integer.toString(tamount));

         if(r1.isChecked()){
             String str=s1.getSelectedItem().toString();
             String tt=str.substring(0,str.length()-8);
             um.put("Type",tt);
         }else if(r2.isChecked()){
             um.put("Type","Virtual Queue");
         }

         root.child("Tickets").child("Ticket-"+Integer.toString(i+1)).setValue(um);

         Toast.makeText(getContext(), "Your Ticket Booked Successfully",Toast.LENGTH_LONG).show();

         AppCompatActivity activity = (AppCompatActivity) v.getContext();
         activity.getSupportFragmentManager().beginTransaction().replace(R.id.nav_host_fragment, new TemplesFragment()).commit();
     }
 });

        return v;
    }
}