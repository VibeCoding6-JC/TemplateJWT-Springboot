package com.belajar.jwt.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

// ============================================================
// JWT UTILITY / HELPER
// Kelas ini berisi semua fungsi yang berhubungan dengan JWT
// Tugas utama: BUAT token, VALIDASI token, AMBIL data dari token
//
// Cara Kerja JWT:
// 1. User login → server buat token JWT
// 2. Token dikirim ke user
// 3. User pakai token tiap request berikutnya
// 4. Server validasi token tersebut
// ============================================================

@Component
public class JwtUtil {

    // ============================================================
    // SECRET KEY - Kunci rahasia untuk menandatangani token JWT
    // PENTING: Simpan di application.properties, jangan hardcode!
    // Semakin panjang dan acak, semakin aman
    // ============================================================
    private static final String SECRET_KEY = "ini-adalah-secret-key-yang-sangat-panjang-dan-aman-123456789";

    // Waktu kadaluarsa token: 1 jam (dalam milidetik)
    // 1000 ms * 60 detik * 60 menit = 3.600.000 ms = 1 jam
    private static final long EXPIRATION_TIME = 1000 * 60 * 60;

    // ============================================================
    // Method untuk membuat Key dari SECRET_KEY
    // ============================================================
    private Key getSigningKey() {
        // TODO: Ubah SECRET_KEY menjadi Key yang bisa digunakan JJWT
        // Keys.hmacShaKeyFor() akan mengubah byte[] menjadi Key
        return Keys.hmacShaKeyFor(SECRET_KEY.getBytes());
    }

    // ============================================================
    // GENERATE TOKEN
    // Fungsi ini membuat token JWT baru untuk user yang sudah login
    //
    // Di dalam token JWT tersimpan:
    // - subject  : username user
    // - issuedAt : kapan token dibuat
    // - expiration: kapan token kadaluarsa
    // - signature: tanda tangan menggunakan secret key
    // ============================================================
    public String generateToken(String username) {
        // Membuat token JWT menggunakan Jwts.builder()
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    // ============================================================
    // VALIDATE TOKEN
    // Fungsi ini mengecek apakah token yang dikirim user valid atau tidak
    // Token tidak valid jika: sudah expired, signature salah, atau format salah
    // ============================================================
    public boolean validateToken(String token) {
        try {
            // Jika parseClaimsJws berhasil → token valid
            Jwts.parserBuilder()
                    .setSigningKey(getSigningKey())
                    .build()
                    .parseClaimsJws(token);
            return true;
        } catch (Exception e) {
            // Jika ada error (misal token expired atau tidak valid)
            return false;
        }
    }

    // ============================================================
    // EXTRACT USERNAME dari Token
    // Fungsi ini mengambil username yang tersimpan di dalam token JWT
    // Username disimpan sebagai "subject" di dalam token
    // ============================================================
    public String extractUsername(String token) {
        // Ambil subject (username) dari claims token
        return getClaimsFromToken(token).getSubject();
    }

    // ============================================================
    // HELPER: Ambil semua Claims dari token
    // Claims adalah semua data yang tersimpan di dalam token JWT
    // ============================================================
    private Claims getClaimsFromToken(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    // ============================================================
    // CEK apakah token sudah expired (kadaluarsa)
    // ============================================================
    public boolean isTokenExpired(String token) {
        // Ambil expiration date dan bandingkan dengan waktu sekarang
        return getClaimsFromToken(token).getExpiration().before(new Date());
    }
}
