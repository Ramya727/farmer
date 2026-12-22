
package com.farmer.model;

public class ServiceRequest {

    private int requestId;
    private int farmerId;
    private int providerId;
    private String serviceType;
    private String description;
    private String status;

    public ServiceRequest(int requestId, int farmerId,
                          String serviceType, String description) {

        this.requestId = requestId;
        this.farmerId = farmerId;
        this.providerId = -1;
        this.serviceType = serviceType;
        this.description = description;
        this.status = "Requested";
    }

    public int getRequestId() {
        return requestId;
    }

    public int getFarmerId() {
        return farmerId;
    }

    public int getProviderId() {
        return providerId;
    }

    public String getServiceType() {
        return serviceType;
    }

    public String getDescription() {
        return description;
    }

    public String getStatus() {
        return status;
    }

    public void setProviderId(int providerId) {
        this.providerId = providerId;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
