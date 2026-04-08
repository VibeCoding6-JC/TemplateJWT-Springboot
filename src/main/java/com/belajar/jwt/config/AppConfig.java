package com.belajar.jwt.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

// ============================================================
// APP CONFIGURATION
// Kelas ini berisi Bean-bean umum yang digunakan di seluruh aplikasi
//
// KENAPA dipisah dari SecurityConfig?
// → Untuk menghindari Circular Dependency:
//   SecurityConfig → JwtFilter → UserService → PasswordEncoder
//   Jika PasswordEncoder ada di SecurityConfig, maka akan terbentuk "lingkaran"
//   yang membuat Spring gagal membuat Bean
// ============================================================

@Configuration
public class AppConfig {

    // ============================================================
    // PASSWORD ENCODER
    // BCrypt adalah algoritma hashing yang aman untuk password
    // Setiap password akan di-hash sebelum disimpan ke database
    //
    // Contoh: "password123" → "$2a$10$N9qo8uL..."
    // ============================================================
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
