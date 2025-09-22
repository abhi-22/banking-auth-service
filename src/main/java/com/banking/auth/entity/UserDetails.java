package com.banking.auth.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class UserDetails {

    @Column(name = "phone_num")
    private String phoneNum;

    @Column(name = "address")
    private String address;

    public UserDetails() {}

    public UserDetails(String phoneNum, String address) {
        this.phoneNum = phoneNum;
        this.address = address;
    }

    // Getters & Setters
    public String getPhoneNum() {
        return phoneNum;
    }

    public void setPhoneNum(String phoneNum) {
        this.phoneNum = phoneNum;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
