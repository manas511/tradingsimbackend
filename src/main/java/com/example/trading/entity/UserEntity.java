package com.example.trading.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String password;

    public UserEntity() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {     // ✅ REQUIRED
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {     // ✅ REQUIRED
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
