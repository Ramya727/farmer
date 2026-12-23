
package com.farmer.repository;

import com.farmer.model.MarketPrice;

public class MarketPriceRepository {

    private MarketPrice[] prices = new MarketPrice[100];
    private int count = 0;

    public void addPrice(MarketPrice price) {

        if (count < prices.length) {
            prices[count] = price;
            count++;
        } else {
            System.out.println("Market price storage is full!");
        }
    }

    public MarketPrice[] getAllPrices() {
        return prices;
    }

    public int getCount() {
        return count;
    }
}
