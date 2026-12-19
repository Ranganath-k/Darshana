package com.android.darshana;

import static android.content.ContentValues.TAG;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class FeedbackFragment extends Fragment {
    private EditText e1;
    private Button buttonSend;
    private String Name,uid;
    private String Email;

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_feedback, container, false);
        e1= (EditText) v.findViewById(R.id.editTextMessage);
        buttonSend = (Button) v.findViewById(R.id.buttonSend);

        uid = FirebaseAuth.getInstance().getCurrentUser().getUid();
        Email = FirebaseAuth.getInstance().getCurrentUser().getEmail();

        FirebaseDatabase db=FirebaseDatabase.getInstance();
        DatabaseReference root=db.getReference().child("Users").child(uid);

        root.child("Name").get().addOnCompleteListener(new OnCompleteListener<DataSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DataSnapshot> task) {
                if (!task.isSuccessful()) {
                    Log.e("firebase", "Error getting data", task.getException());
                }
                else {
                    Name=String.valueOf(task.getResult().getValue());
                }
            }
        });


        buttonSend.setOnClickListener(new View.OnClickListener ()
        {
            @Override
            public void onClick(View v) {
                if(e1.getText().toString().length() < 1){
                    e1.setError("Message can't be empty.");
                    e1.requestFocus();
                    return;
                }
                AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
                builder.setTitle("Feedback");
                builder.setMessage("Your feedback is very valuable to us.");

                builder.setPositiveButton("Send", new DialogInterface.OnClickListener() {
                    @SuppressLint("LongLogTag")
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        Log.i("Send email", "");
                        String[] TO = {"1nh19cs739.ranganath.k@gmail.com"};
                        String subject = "[Feedback] For Darshana Service";
                        String message = e1.getText().toString().trim() + "\n\nSent By\n" +Name+"\n>>"+Email+"<<";

                        Intent emailIntent = new Intent(Intent.ACTION_SENDTO);

                        emailIntent.setData(Uri.parse("mailto:"));
                        //emailIntent.setType("message/rfc822");
                        emailIntent.putExtra(Intent.EXTRA_EMAIL, TO);

                        emailIntent.putExtra(Intent.EXTRA_SUBJECT, subject);
                        emailIntent.putExtra(Intent.EXTRA_TEXT,message);

                        try {
                            startActivity(emailIntent);

                        } catch (android.content.ActivityNotFoundException ex) {
                            Toast.makeText(getActivity(), "There is no email client installed.", Toast.LENGTH_SHORT).show();
                        }
                        e1.setText("");
                    }
                });

                builder.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        e1.setText("");
                        Toast.makeText(getActivity(),"Message Discarded", Toast.LENGTH_SHORT).show();
                    }
                });

                AlertDialog ad = builder.create();
                ad.show();
            }
        });

        return v;
    }
}
