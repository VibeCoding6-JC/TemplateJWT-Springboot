package com.belajar.jwt.config;

import com.belajar.jwt.filter.JwtFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

// ============================================================
// SECURITY CONFIGURATION
// Kelas ini adalah konfigurasi utama Spring Security
// Di sini kita atur:
// - Endpoint mana yang bisa diakses tanpa login (public)
// - Endpoint mana yang harus login dulu (protected)
// - Cara enkripsi password
// - Menambahkan JWT Filter ke filter chain
// ============================================================

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private JwtFilter jwtFilter;

    // ============================================================
    // SECURITY FILTER CHAIN
    // Ini adalah aturan keamanan utama aplikasi kita
    //
    // TODO: Konfigurasi endpoint yang boleh diakses siapa saja
    //       dan mana yang perlu autentikasi
    // ============================================================
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // Matikan CSRF karena kita pakai JWT (stateless)
            // CSRF biasanya dibutuhkan untuk session-based auth
            .csrf(csrf -> csrf.disable())

            // ============================================================
            // TODO: Atur izin akses endpoint
            // .authorizeHttpRequests(auth -> auth
            //     .requestMatchers("/api/auth/**").permitAll()  // endpoint login & register bebas akses
            //     .anyRequest().authenticated()                  // endpoint lain harus login
            // )
            // ============================================================
            .authorizeHttpRequests(auth -> auth
                // TODO: Tambahkan endpoint public di sini (misal: /api/auth/**)
                // TODO: Endpoint lain wajib authenticated
                .anyRequest().permitAll() // Sementara semua boleh akses (hapus ini dan ganti)
            )

            // ============================================================
            // Gunakan STATELESS session (tidak pakai session server)
            // Karena JWT menyimpan state di client (browser/aplikasi)
            // ============================================================
            .sessionManagement(session ->
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )

            // ============================================================
            // TODO: Tambahkan JWT Filter sebelum filter autentikasi default
            // Filter kita akan cek token JWT sebelum Spring Security memproses request
            // Hint: .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
            // ============================================================
            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    // ============================================================
    // PASSWORD ENCODER
    // BCrypt adalah algoritma hashing yang aman untuk password
    // Setiap password akan di-hash sebelum disimpan ke database
    //
    // Contoh: "password123" → "$2a$10$N9qo8uL..."
    // ============================================================
    @Bean
    public PasswordEncoder passwordEncoder() {
        // TODO: Return BCryptPasswordEncoder baru
        // BCrypt secara otomatis menambahkan "salt" untuk keamanan ekstra
        return new BCryptPasswordEncoder();
    }

    // ============================================================
    // AUTHENTICATION MANAGER
    // Spring Security menggunakan ini untuk proses autentikasi
    // (memverifikasi username & password saat login)
    // ============================================================
    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration authenticationConfiguration) throws Exception {
        // TODO: Return authenticationConfiguration.getAuthenticationManager()
        return authenticationConfiguration.getAuthenticationManager();
    }
}
