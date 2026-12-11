package com.example.payflow_backend.enity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "users")

public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name="first_name",nullable = false,length = 100)
    private String firstName;
    @Column(name="last_name",nullable = false,length =100)
    private String lastName;
    @Column(nullable = false,unique = true,length = 150)
    private String email;
    @Column(nullable = false,length = 255)
    private String password;
    @Column(name = "phone_number",length = 15)
    private String phoneNumber;
    @Column(length = 20,nullable = false)
    private String status="ACTIVE";
    @Column(name="create_at",updatable = false)
    private LocalDateTime createdAt;
    @Column(name="update_at")
    private LocalDateTime updateAt;

    @PrePersist
    protected  void onCreate(){
        createdAt=LocalDateTime.now();
        updateAt=LocalDateTime.now();
    }
    @PreUpdate
    protected  void onUpdate(){
        updateAt=LocalDateTime.now();
    }

    public User() {
    }

    public User(Long id, String firstName, String lastName, String email, String password, String phoneNumber, String status, LocalDateTime createdAt, LocalDateTime updateAt) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
        this.phoneNumber = phoneNumber;
        this.status = status;
        this.createdAt = createdAt;
        this.updateAt = updateAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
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

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdateAt() {
        return updateAt;
    }

    public void setUpdateAt(LocalDateTime updateAt) {
        this.updateAt = updateAt;
    }
}
