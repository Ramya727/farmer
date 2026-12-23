
package com.farmer.repository;

import com.farmer.model.Provider;

public class ProviderRepository {

    private Provider[] providers = new Provider[100];
    private int count = 0;

    public void addProvider(Provider provider) {

        if (count < providers.length) {
            providers[count] = provider;
            count++;
        } else {
            System.out.println("Provider storage is full!");
        }
    }

    public Provider findProviderById(int id) {

        for (int i = 0; i < count; i++) {

            if (providers[i].getProviderId() == id) {
                return providers[i];
            }
        }

        return null;
    }

    public Provider[] getAllProviders() {
        return providers;
    }

    public int getCount() {
        return count;
    }
}
