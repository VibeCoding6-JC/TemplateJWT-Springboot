package com.belajar.jwt.service;

import com.belajar.jwt.model.User;
import com.belajar.jwt.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

// ============================================================
// USER DETAILS SERVICE
// Kelas ini diminta oleh Spring Security untuk load data user dari database
// Spring Security akan memanggil loadUserByUsername() saat proses autentikasi
//
// Kelas ini juga bertanggung jawab untuk:
// - Registrasi user baru
// - Load user saat login
// ============================================================

@Service
public class UserService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // ============================================================
    // LOAD USER BY USERNAME
    // Method ini WAJIB diimplementasikan dari interface UserDetailsService
    // Spring Security akan otomatis memanggil method ini saat autentikasi
    //
    // TODO: Ambil user dari database berdasarkan username
    // Jika tidak ditemukan, lempar UsernameNotFoundException
    // ============================================================
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // TODO: Cari user di database dengan userRepository.findByUsername(username)
        // Jika tidak ada, lempar: new UsernameNotFoundException("User tidak ditemukan: " + username)

        // TODO: Setelah dapat user, kembalikan sebagai UserDetails
        // Gunakan org.springframework.security.core.userdetails.User.builder()
        //    .username(user.getUsername())
        //    .password(user.getPassword())
        //    .roles(user.getRole().replace("ROLE_", ""))  // Spring tambah ROLE_ otomatis
        //    .build()
        return null; // Hapus ini dan ganti dengan implementasi
    }

    // ============================================================
    // REGISTER USER BARU
    // Method ini untuk mendaftarkan user baru ke database
    //
    // TODO: Implementasikan logika registrasi:
    // 1. Cek apakah username sudah ada (gunakan userRepository.existsByUsername)
    // 2. Jika sudah ada → lempar exception atau return pesan error
    // 3. Hash password sebelum disimpan (gunakan passwordEncoder.encode)
    // 4. Simpan user ke database
    // ============================================================
    public User registerUser(String username, String password) {
        // TODO: Cek apakah username sudah terdaftar
        // Hint: userRepository.existsByUsername(username)

        // TODO: Hash password (JANGAN simpan plain text!)
        // Hint: passwordEncoder.encode(password)

        // TODO: Buat objek User baru dan simpan ke database
        // Hint: userRepository.save(user)

        return null; // Hapus ini dan ganti dengan implementasi
    }
}
