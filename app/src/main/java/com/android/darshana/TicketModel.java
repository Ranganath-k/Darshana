package com.android.darshana;

import android.util.Log;

public class TicketModel {
    private String temple_name;
    private String temple_location;
    private int temple_image;
    private String type1;
    private String date;
    private String count;
    private String amount;




    // Constructor
    public TicketModel(String temple_name, String temple_location, int temple_image,String type1,String date,String count,String amount) {
        this.temple_name = temple_name;
        this.temple_location = temple_location;
        this.temple_image = temple_image;
        this.type1=type1;
        this.count=count;
        this.date=date;
        this.amount=amount;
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

    public void setTemple_location(String temple_location) {
        this.temple_location = temple_location;
    }

    public int getTemple_image() {return temple_image;}
    public void setTemple_image(int temple_image) {this.temple_image = temple_image;}

    public String getType1() {return type1;}
    public void setType1(String type1) {this.type1 = type1;}

    public String getDate() {return date;}
    public void setDate(String date) {this.date = date;}

    public String getAmount() {return amount;}
    public void setAmount(String amount) {this.amount = amount;}

    public String getCount() {return count;}
    public void setCount(String count) {this.count = count;}

}
