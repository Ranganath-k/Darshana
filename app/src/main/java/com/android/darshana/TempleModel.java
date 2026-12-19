package com.android.darshana;

import android.util.Log;

public class TempleModel {

    private String temple_name;
    private String temple_location;
    private int temple_image;

    // Constructor
    public TempleModel(String temple_name, String temple_location, int temple_image) {
        this.temple_name = temple_name;
        this.temple_location = temple_location;
        this.temple_image = temple_image;

    }

    // Getter and Setter
    public String getTemple_name() {
        return temple_name;
    }

    public void setTemple_name(String temple_name) {
        this.temple_name = temple_name;
    }

    public String getTemple_location() {
        return temple_location;
    }

    public void setTemple_location(String temple_location) {this.temple_location = temple_location;}

    public int getTemple_image() {
        return temple_image;
    }

    public void setTemple_image(int temple_image) {
        this.temple_image = temple_image;
    }
}

