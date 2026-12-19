package com.android.darshana;

import android.Manifest;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.android.darshana.R;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.maps.CameraUpdate;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;

import java.util.ArrayList;

public class MapFragment extends Fragment{

    FusedLocationProviderClient client;
    LatLng shivatemp = new LatLng(12.959587669901204, 77.65653100000085);
    LatLng Dganeshatemp = new LatLng(12.943030181368707, 77.56804312698364);
    LatLng Ggangatemp = new LatLng(12.948245732326257, 77.56295669325407);
    LatLng Iscontemp = new LatLng(13.010010499283544, 77.55111785388584);
    LatLng Kvenkatemp = new LatLng(13.010984567959946, 77.69293144232793);
    LatLng Banashntemp = new LatLng(12.84084678943296, 77.57868452883605);
    LatLng Hsomeshtemp = new LatLng(12.97580004332357, 77.62399722319681);
    LatLng Nageshtemp = new LatLng(12.876880917219532, 77.62667569621168);
    LatLng Dharmatemp = new LatLng(12.965696173486803, 77.5834416250491);
    LatLng Sshanmukatemp = new LatLng(12.912718129054374, 77.52888775203188);

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_map, container, false);

        client = LocationServices.getFusedLocationProviderClient(getActivity());
        // Initialize map fragment
        SupportMapFragment supportMapFragment = (SupportMapFragment) getChildFragmentManager().findFragmentById(R.id.google_map);

        if (ActivityCompat.checkSelfPermission(getContext(),
                Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {

            getCurrentLocation(supportMapFragment);
        }
        else {
            ActivityCompat.requestPermissions(getActivity(),
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, 44);
        }
        return view;
    }


    private void getCurrentLocation(SupportMapFragment smf) {

        if (ActivityCompat.checkSelfPermission(getContext(), Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(getContext(), Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            return;
        } else {
            client.getLastLocation().addOnSuccessListener(new OnSuccessListener<Location>() {
                @Override
                public void onSuccess(Location location) {
                    if (location != null) {
                        smf.getMapAsync(new OnMapReadyCallback() {
                            @Override
                            public void onMapReady(@NonNull GoogleMap googleMap) {

                                googleMap.addMarker(new MarkerOptions().position(shivatemp).title("Shiva Temple"));
                                googleMap.addMarker(new MarkerOptions().position(Dganeshatemp).title("Dodda Ganesha Temple"));
                                googleMap.addMarker(new MarkerOptions().position(Ggangatemp).title("Gavi Gangadhareshwara Temple"));
                                googleMap.addMarker(new MarkerOptions().position(Iscontemp).title("The ISKCON Bangalore"));
                                googleMap.addMarker(new MarkerOptions().position(Kvenkatemp).title("Kote Venkateshwara Temple"));
                                googleMap.addMarker(new MarkerOptions().position(Banashntemp).title("Banashankari Temple"));
                                googleMap.addMarker(new MarkerOptions().position(Hsomeshtemp).title("Halasuru Someshwara Temple"));
                                googleMap.addMarker(new MarkerOptions().position(Nageshtemp).title("Nageshvara Temple"));
                                googleMap.addMarker(new MarkerOptions().position(Dharmatemp).title("Shri Dharmaraya Swamy Temple"));
                                googleMap.addMarker(new MarkerOptions().position(Sshanmukatemp).title("Shrungagiri Shanmukha Temple"));

                                LatLng lt = new LatLng(location.getLatitude(), location.getLongitude());
                                googleMap.addMarker(new MarkerOptions().icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_AZURE)).position(lt).title("I am Here"));
                                googleMap.animateCamera(CameraUpdateFactory.newLatLngZoom(lt, 10));
                            }
                        });

                    }
                }
            });


        }
    }

}
