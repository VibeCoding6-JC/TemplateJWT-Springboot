package com.belajar.jwt.controller;

import com.belajar.jwt.dto.LoginRequest;
import com.belajar.jwt.dto.LoginResponse;
import com.belajar.jwt.model.User;
import com.belajar.jwt.service.UserService;
import com.belajar.jwt.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

// ============================================================
// AUTH CONTROLLER
// Controller ini menangani request untuk:
// - POST /api/auth/register → Daftar user baru
// - POST /api/auth/login    → Login dan dapat token JWT
//
// Endpoint ini bisa diakses TANPA token (public endpoint)
// ============================================================

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private AuthenticationManager authenticationManager;

    // ============================================================
    // REGISTER - Daftar user baru
    // URL: POST http://localhost:8080/api/auth/register
    // Body: { "username": "john", "password": "password123" }
    //
    // TODO: Implementasikan logika registrasi:
    // 1. Terima data dari request body (LoginRequest)
    // 2. Panggil userService.registerUser() untuk menyimpan user
    // 3. Return response sukses atau error
    // ============================================================
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody LoginRequest request) {
        try {
            // TODO: Panggil userService.registerUser() dengan username & password
            // User newUser = userService.registerUser(request.getUsername(), request.getPassword());

            // TODO: Return response sukses (status 201 Created)
            // Hint: return ResponseEntity.status(HttpStatus.CREATED).body("Registrasi berhasil!");

            return ResponseEntity.ok("TODO: Implementasikan registrasi");
        } catch (Exception e) {
            // TODO: Handle error, misalnya username sudah ada
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    // ============================================================
    // LOGIN - Masuk dan dapatkan token JWT
    // URL: POST http://localhost:8080/api/auth/login
    // Body: { "username": "john", "password": "password123" }
    //
    // TODO: Implementasikan logika login:
    // 1. Terima data dari request body (LoginRequest)
    // 2. Autentikasi username & password menggunakan AuthenticationManager
    // 3. Jika berhasil, buat token JWT
    // 4. Return token dalam respons
    // ============================================================
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        try {
            // TODO: Autentikasi user dengan AuthenticationManager
            // Ini akan otomatis cek username & password ke database
            // Hint:
            // Authentication auth = authenticationManager.authenticate(
            //     new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
            // );

            // TODO: Jika autentikasi berhasil, buat token JWT
            // Hint: String token = jwtUtil.generateToken(request.getUsername());

            // TODO: Return token dalam LoginResponse
            // Hint: return ResponseEntity.ok(new LoginResponse(token, "Login berhasil!"));

            return ResponseEntity.ok("TODO: Implementasikan login");
        } catch (Exception e) {
            // Jika username/password salah, Spring akan lempar exception
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Username atau password salah!");
        }
    }
}
