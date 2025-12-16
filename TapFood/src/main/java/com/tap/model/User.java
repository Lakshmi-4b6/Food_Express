package com.tap.model;

import java.sql.Timestamp;

public class User {

    private int userId;              // auto-increment (no need in constructor)
    private String userName;
    private String email;
    private String password;
    private String phone;
    private String address;
    private String role;
    private Timestamp createddate;
    private Timestamp lastlogindate;

    public User() {
    }

    // Constructor WITHOUT userId (because auto-increment)
    public User(String userName, String email, String password, String phone, String address, String role) {
        this.userName = userName;
        this.email = email;
        this.password = password;
        this.phone = phone;
        this.address = address;
        this.role = role;
    }

    // Getters and setters
    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public Timestamp getCreateddate() {
        return createddate;
    }

    public void setCreateddate(Timestamp createddate) {
        this.createddate = createddate;
    }

    public Timestamp getLastlogindate() {
        return lastlogindate;
    }

    public void setLastlogindate(Timestamp lastlogindate) {
        this.lastlogindate = lastlogindate;
    }

    @Override
    public String toString() {
        return "User [userId=" + userId + ", userName=" + userName + ", email=" + email +
                ", phone=" + phone + ", address=" + address + ", role=" + role +
                ", createddate=" + createddate + ", lastlogindate=" + lastlogindate + "]";
    }
}
