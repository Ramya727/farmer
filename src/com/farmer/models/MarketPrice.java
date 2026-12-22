
package com.farmer.model;

public class MarketPrice {

    private int priceId;
    private String cropName;
    private String mandiName;
    private double pricePerKg;
    private String priceDate;

    public MarketPrice(int priceId, String cropName,
                       String mandiName, double pricePerKg,
                       String priceDate) {

        this.priceId = priceId;
        this.cropName = cropName;
        this.mandiName = mandiName;
        this.pricePerKg = pricePerKg;
        this.priceDate = priceDate;
    }

    public int getPriceId() {
        return priceId;
    }

    public String getCropName() {
        return cropName;
    }

    public String getMandiName() {
        return mandiName;
    }

    public double getPricePerKg() {
        return pricePerKg;
    }

    public String getPriceDate() {
        return priceDate;
    }
}
