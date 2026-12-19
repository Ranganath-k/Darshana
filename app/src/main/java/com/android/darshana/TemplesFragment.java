package com.android.darshana;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class TemplesFragment extends Fragment {
    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View v= inflater.inflate(R.layout.fragment_temples, container, false);
        RecyclerView templeRV = v.findViewById(R.id.idRVTemple);

        // Here, we have created new array list and added data to it
        ArrayList<TempleModel> templeModelArrayList = new ArrayList<TempleModel>();
        templeModelArrayList.add(new TempleModel("Shiva Temple", "Old Airport Road,Banglore", R.drawable.temp1));
        templeModelArrayList.add(new TempleModel("Dodda Ganesha Temple", " Basavangudi, Bull Temple Road,Banglore", R.drawable.temp2));
        templeModelArrayList.add(new TempleModel("Gavi Gangadhareshwara Temple", "Gavipura, Kempegowda Nagar,Banglore", R.drawable.temp3));
        templeModelArrayList.add(new TempleModel("The ISKCON Bangalore", "Rajajinagar,Banglore", R.drawable.temp4));
        templeModelArrayList.add(new TempleModel("Kote Venkateshwara Temple", " Kote Temple Road,Banglore", R.drawable.temp5));
        templeModelArrayList.add(new TempleModel("Banashankari Temple", "Near the Banashankari Bus Stand,Banglore", R.drawable.temp6));
        templeModelArrayList.add(new TempleModel("Halasuru Someshwara Temple", "Ulsoor Road,Someshwarpur,Banglore", R.drawable.temp7));
        templeModelArrayList.add(new TempleModel("Nageshvara Temple", "Begur Main Rd, Begur,Bengaluru", R.drawable.temp8));
        templeModelArrayList.add(new TempleModel("Shri Dharmaraya Swamy Temple", "Nagarathpete,Bengaluru", R.drawable.temp9));
        templeModelArrayList.add(new TempleModel("Shrungagiri Shanmukha Temple", "RajaRajeshwari Nagar, Bengaluru", R.drawable.temp10));

        // we are initializing our adapter class and passing our arraylist to it.
        TempleAdapter templeAdapter = new TempleAdapter(getContext(), templeModelArrayList);

        // below line is for setting a layout manager for our recycler view.
        // here we are creating vertical list so we will provide orientation as vertical
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL, false);

        // in below two lines we are setting layoutmanager and adapter to our recycler view.
        templeRV.setLayoutManager(linearLayoutManager);
        templeRV.setAdapter(templeAdapter);


        return v;
    }


}
