package com.belajar.jwt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// ============================================================
// MAIN APPLICATION
// Ini adalah titik awal (entry point) aplikasi Spring Boot
// @SpringBootApplication menggabungkan 3 anotasi:
//   - @Configuration       : kelas konfigurasi
//   - @EnableAutoConfiguration : auto konfigurasi Spring Boot
//   - @ComponentScan       : scan semua komponen dalam package ini
// ============================================================

@SpringBootApplication
public class JwtApplication {

    public static void main(String[] args) {
        // TODO: Jalankan aplikasi Spring Boot
        SpringApplication.run(JwtApplication.class, args);
        System.out.println("✅ Aplikasi JWT berhasil dijalankan!");
        System.out.println("📌 Coba endpoint: http://localhost:8080/api/auth/register");
        System.out.println("📌 Coba endpoint: http://localhost:8080/api/auth/login");
    }
}
