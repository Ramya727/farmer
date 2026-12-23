
package com.farmer.repository;

import com.farmer.model.ProduceListing;

public class ProduceRepository {

    private ProduceListing[] listings = new ProduceListing[100];
    private int count = 0;

    public void addListing(ProduceListing listing) {

        if (count < listings.length) {
            listings[count] = listing;
            count++;
        } else {
            System.out.println("Produce storage is full!");
        }
    }

    public ProduceListing[] getAllListings() {
        return listings;
    }

    public int getCount() {
        return count;
    }
}
