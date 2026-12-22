
package com.farmer.model;

public class Provider {

    private int providerId;
    private String name;
    private String phone;
    private String location;
    private String skill;
    private boolean available;

    public Provider(int providerId, String name, String phone,
                    String location, String skill) {

        this.providerId = providerId;
        this.name = name;
        this.phone = phone;
        this.location = location;
        this.skill = skill;
        this.available = true;
    }

    public int getProviderId() {
        return providerId;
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

    public String getSkill() {
        return skill;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}

