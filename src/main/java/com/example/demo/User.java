package com.example.demo;

import jakarta.persistence.*;

@Entity
@Table(name = "user")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String username;
    private String role;

    @Column(name = "first_name")
    private String firstName;
    @Column(name = "last_name")
    private String lastName;

    private String password;

    @Column(name = "phone_num")
    private Integer phoneNum;

    private String address;

    public User() {}

    public Integer getId() { return id; }

    public void setId(Integer id) { this.id = id; }

    public String getUsername() { return username; }

    public void setUsername(String username) { this.username = username; }

    public String getRole() { return role; }

    public void setRole(String role) { this.role = role; }

    public String getPassword() { return password; }

    public void setPassword(String password) { this.password = password; }

    public Integer getPhoneNum() { return phoneNum; }

    public void setPhoneNum(Integer phoneNum) { this.phoneNum = phoneNum; }

    public String getAddress() { return address; }

    public void setAddress(String address) { this.address = address; }

    public String getFirstName() {return firstName;}
    public  void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    @Column(name = "status")
    private String status = "ACTIVE";

    public String getStatus() {return status;}

    public void setStatus(String status) {this.status = status;}



}

