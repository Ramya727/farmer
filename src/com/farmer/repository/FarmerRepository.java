
package com.farmer.repository;

import com.farmer.model.Farmer;

public class FarmerRepository {

    private Farmer[] farmers = new Farmer[100];
    private int count = 0;

    public void addFarmer(Farmer farmer) {

        if (count < farmers.length) {
            farmers[count] = farmer;
            count++;
        } else {
            System.out.println("Farmer storage is full!");
        }
    }

    public Farmer findFarmerById(int id) {

        for (int i = 0; i < count; i++) {

            if (farmers[i].getFarmerId() == id) {
                return farmers[i];
            }
        }

        return null;
    }

    public Farmer[] getAllFarmers() {
        return farmers;
    }

    public int getCount() {
        return count;
    }
}

