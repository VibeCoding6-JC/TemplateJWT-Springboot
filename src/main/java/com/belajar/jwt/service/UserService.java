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
        // Cari user di database berdasarkan username
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User tidak ditemukan: " + username));

        // Kembalikan sebagai UserDetails yang dimengerti Spring Security
        return org.springframework.security.core.userdetails.User.builder()
                .username(user.getUsername())
                .password(user.getPassword())
                .roles(user.getRole().replace("ROLE_", "")) // Spring tambah ROLE_ otomatis
                .build();
    }

    // ============================================================
    // REGISTER USER BARU
    // ============================================================
    public User registerUser(String username, String password) {
        // Cek apakah username sudah terdaftar
        if (userRepository.existsByUsername(username)) {
            throw new RuntimeException("Username sudah terdaftar: " + username);
        }

        // Hash password sebelum disimpan (JANGAN simpan plain text!)
        String hashedPassword = passwordEncoder.encode(password);

        // Buat objek User baru dan simpan ke database
        User newUser = new User(username, hashedPassword, "ROLE_USER");
        return userRepository.save(newUser);
    }
}
