package com.belajar.jwt.model;

import jakarta.persistence.*;

// ============================================================
// MODEL USER
// Kelas ini merepresentasikan tabel "users" di database
// Berisi data user yang akan digunakan untuk login & JWT
// ============================================================

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Username yang digunakan untuk login
    @Column(unique = true, nullable = false)
    private String username;

    // Password yang sudah di-hash (jangan simpan plain text!)
    @Column(nullable = false)
    private String password;

    // Role user, contoh: "ROLE_USER" atau "ROLE_ADMIN"
    @Column(nullable = false)
    private String role;

    // ============================================================
    // TODO: Tambahkan field lain sesuai kebutuhan
    // Contoh: email, nama, dan lain-lain
    // ============================================================

    // Constructor kosong (wajib ada untuk JPA)
    public User() {}

    // Constructor dengan parameter
    public User(String username, String password, String role) {
        this.username = username;
        this.password = password;
        this.role = role;
    }

    // ---- GETTER & SETTER ----
    // Getter adalah method untuk mengambil nilai field
    // Setter adalah method untuk mengubah nilai field

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
