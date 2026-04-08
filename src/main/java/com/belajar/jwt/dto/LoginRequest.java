package com.belajar.jwt.dto;

// ============================================================
// DTO (Data Transfer Object) - LOGIN REQUEST
// Kelas ini digunakan untuk menerima data dari user ketika login
// User akan mengirim username & password lewat body request
// DTO digunakan agar kita tidak langsung pakai kelas Model
// ============================================================

public class LoginRequest {

    // Username yang dikirim user saat login
    private String username;

    // Password yang dikirim user saat login (belum di-hash)
    private String password;

    // Constructor kosong
    public LoginRequest() {}

    // Constructor dengan parameter
    public LoginRequest(String username, String password) {
        this.username = username;
        this.password = password;
    }

    // ---- GETTER & SETTER ----
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
