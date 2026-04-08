package com.belajar.jwt.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

// ============================================================
// PROTECTED CONTROLLER
// Controller ini berisi endpoint yang HANYA bisa diakses
// oleh user yang sudah login (punya token JWT valid)
//
// Cara menggunakan:
// Request harus menyertakan header:
// Authorization: Bearer <token_jwt_disini>
// ============================================================

@RestController
@RequestMapping("/api/protected")
public class ProtectedController {

    // ============================================================
    // CONTOH ENDPOINT PROTECTED
    // URL: GET http://localhost:8080/api/protected/hello
    // Harus menyertakan token JWT di header Authorization
    //
    // TODO: Endpoint ini hanya untuk menguji bahwa JWT bekerja
    // Coba akses tanpa token → harus ditolak (401 Unauthorized)
    // Coba akses dengan token valid → harus berhasil
    // ============================================================
    @GetMapping("/hello")
    public ResponseEntity<String> hello() {
        // TODO: Ambil info user yang sedang login dari SecurityContext
        // SecurityContextHolder menyimpan data user yang sudah terauthentikasi
        // Hint:
        // Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        // String username = auth.getName();

        return ResponseEntity.ok("Halo! Kamu berhasil mengakses endpoint protected!");
    }

    // ============================================================
    // ENDPOINT: Lihat profil user yang sedang login
    // URL: GET http://localhost:8080/api/protected/profile
    //
    // TODO: Ambil username dari SecurityContext dan return datanya
    // ============================================================
    @GetMapping("/profile")
    public ResponseEntity<?> getProfile() {
        // TODO: Ambil Authentication dari SecurityContextHolder
        // Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        // TODO: Ambil username dari authentication
        // String username = auth.getName();

        // TODO: Return data profil user
        // Hint: return ResponseEntity.ok("Username: " + username);

        return ResponseEntity.ok("TODO: Implementasikan endpoint profil");
    }

    // ============================================================
    // ENDPOINT KHUSUS ADMIN
    // URL: GET http://localhost:8080/api/protected/admin
    // Hanya bisa diakses oleh user dengan ROLE_ADMIN
    //
    // TODO: Tambahkan anotasi @PreAuthorize("hasRole('ADMIN')")
    //       di atas method ini untuk membatasi akses
    // Jangan lupa aktifkan @EnableMethodSecurity di SecurityConfig!
    // ============================================================
    @GetMapping("/admin")
    public ResponseEntity<String> adminOnly() {
        // TODO: Tambahkan @PreAuthorize("hasRole('ADMIN')") di atas method ini
        return ResponseEntity.ok("Selamat datang, Admin!");
    }
}
