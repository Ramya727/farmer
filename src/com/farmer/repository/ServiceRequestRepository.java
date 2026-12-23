
package com.farmer.repository;

import com.farmer.model.ServiceRequest;

public class ServiceRequestRepository {

    private ServiceRequest[] requests = new ServiceRequest[100];
    private int count = 0;

    public void addRequest(ServiceRequest request) {

        if (count < requests.length) {
            requests[count] = request;
            count++;
        } else {
            System.out.println("Request storage is full!");
        }
    }

    public ServiceRequest findRequestById(int id) {

        for (int i = 0; i < count; i++) {

            if (requests[i].getRequestId() == id) {
                return requests[i];
            }
        }

        return null;
    }

    public ServiceRequest[] getAllRequests() {
        return requests;
    }

    public int getCount() {
        return count;
    }
}
