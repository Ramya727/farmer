
package com.farmer.model;

public class ProduceListing {

    private int listingId;
    private int farmerId;
    private String cropName;
    private double quantity;
    private double expectedPrice;

    public ProduceListing(int listingId, int farmerId,
                          String cropName, double quantity,
                          double expectedPrice) {

        this.listingId = listingId;
        this.farmerId = farmerId;
        this.cropName = cropName;
        this.quantity = quantity;
        this.expectedPrice = expectedPrice;
    }

    public int getListingId() {
        return listingId;
    }

    public int getFarmerId() {
        return farmerId;
    }

    public String getCropName() {
        return cropName;
    }

    public double getQuantity() {
        return quantity;
    }

    public double getExpectedPrice() {
        return expectedPrice;
    }
}
