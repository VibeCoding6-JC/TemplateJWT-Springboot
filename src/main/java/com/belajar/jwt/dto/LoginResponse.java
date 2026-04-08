package com.belajar.jwt.dto;

// ============================================================
// DTO - LOGIN RESPONSE
// Kelas ini digunakan untuk mengirim response ke user setelah login berhasil
// Response berisi TOKEN JWT yang akan dipakai untuk request selanjutnya
// ============================================================

public class LoginResponse {

    // Token JWT yang akan dikirim ke user setelah login berhasil
    private String token;

    // Tipe token, biasanya "Bearer"
    // Contoh: "Authorization: Bearer eyJhbGci..."
    private String tokenType = "Bearer";

    // Pesan sukses atau gagal
    private String message;

    // Constructor kosong
    public LoginResponse() {}

    // Constructor ketika login berhasil
    public LoginResponse(String token, String message) {
        this.token = token;
        this.message = message;
    }

    // ---- GETTER & SETTER ----
    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getTokenType() {
        return tokenType;
    }

    public void setTokenType(String tokenType) {
        this.tokenType = tokenType;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
