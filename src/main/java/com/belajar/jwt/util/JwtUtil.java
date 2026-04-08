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
        // TODO: Buat token JWT menggunakan Jwts.builder()
        // Langkah-langkahnya:
        // 1. Panggil Jwts.builder()
        // 2. Set subject dengan username: .setSubject(username)
        // 3. Set waktu dibuat: .setIssuedAt(new Date())
        // 4. Set waktu kadaluarsa: .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
        // 5. Tanda tangani dengan: .signWith(getSigningKey(), SignatureAlgorithm.HS256)
        // 6. Jadikan string dengan: .compact()
        return null; // Hapus ini dan ganti dengan implementasi
    }

    // ============================================================
    // VALIDATE TOKEN
    // Fungsi ini mengecek apakah token yang dikirim user valid atau tidak
    // Token tidak valid jika: sudah expired, signature salah, atau format salah
    // ============================================================
    public boolean validateToken(String token) {
        // TODO: Validasi token JWT
        // Langkah-langkahnya:
        // 1. Coba parse token dengan parseClaimsJws(token)
        // 2. Jika berhasil, token valid → return true
        // 3. Jika ada exception (ExpiredJwtException, dll) → return false
        // Gunakan try-catch untuk menangkap exception
        try {
            // Tulis kode di sini
            return false; // Hapus ini dan ganti dengan implementasi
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
        // TODO: Ambil username dari token
        // Langkah-langkahnya:
        // 1. Parse token dengan getClaimsFromToken(token)
        // 2. Panggil .getSubject() untuk mengambil username
        return null; // Hapus ini dan ganti dengan implementasi
    }

    // ============================================================
    // HELPER: Ambil semua Claims dari token
    // Claims adalah semua data yang tersimpan di dalam token JWT
    // ============================================================
    private Claims getClaimsFromToken(String token) {
        // TODO: Parse token dan ambil semua claims
        // Gunakan: Jwts.parserBuilder()
        //              .setSigningKey(getSigningKey())
        //              .build()
        //              .parseClaimsJws(token)
        //              .getBody()
        return null; // Hapus ini dan ganti dengan implementasi
    }

    // ============================================================
    // CEK apakah token sudah expired (kadaluarsa)
    // ============================================================
    public boolean isTokenExpired(String token) {
        // TODO: Cek apakah tanggal expired token sudah lewat
        // 1. Ambil claims dengan getClaimsFromToken(token)
        // 2. Ambil expiration date: claims.getExpiration()
        // 3. Bandingkan dengan waktu sekarang: .before(new Date())
        return false; // Hapus ini dan ganti dengan implementasi
    }
}
