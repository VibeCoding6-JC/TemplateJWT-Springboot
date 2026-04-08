package com.belajar.jwt.repository;

import com.belajar.jwt.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

// ============================================================
// REPOSITORY - USER
// Repository adalah layer yang berhubungan langsung dengan database
// Spring Data JPA sudah menyediakan method CRUD secara otomatis
// Kita hanya perlu menambahkan method khusus yang kita butuhkan
// ============================================================

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // ============================================================
    // TODO: Method ini digunakan untuk mencari user berdasarkan username
    // Spring akan otomatis membuat query: SELECT * FROM users WHERE username = ?
    // Hasilnya dibungkus Optional agar aman jika user tidak ditemukan
    // ============================================================
    Optional<User> findByUsername(String username);

    // ============================================================
    // TODO: Method ini untuk mengecek apakah username sudah ada di database
    // Berguna saat registrasi agar tidak ada username yang sama
    // ============================================================
    boolean existsByUsername(String username);

}
