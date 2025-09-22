package com.banking.auth.dto;

public class UserDetailsDto {

    private String phoneNum;
    private String address;

    public UserDetailsDto() {}

    public UserDetailsDto(String phoneNum, String address) {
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
