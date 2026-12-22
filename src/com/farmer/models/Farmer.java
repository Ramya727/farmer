
package com.farmer.model;

public class Farmer {

    private int farmerId;
    private String name;
    private String phone;
    private String location;   
    private double landSize;
    private String crops;

    public Farmer(int farmerId, String name, String phone,
                  String location, double landSize, String crops) {

        this.farmerId = farmerId;
        this.name = name;
        this.phone = phone;
        this.location = location;
        this.landSize = landSize;
        this.crops = crops;
    }

    public int getFarmerId() {
        return farmerId;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getLocation() {
        return location;
    }

    public double getLandSize() {
        return landSize;
    }

    public String getCrops() {
        return crops;
    }
}
