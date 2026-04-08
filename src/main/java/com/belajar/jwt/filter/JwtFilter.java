package com.belajar.jwt.filter;

import com.belajar.jwt.util.JwtUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

// ============================================================
// JWT FILTER (Interceptor / Penjaga)
// Filter ini berjalan SETIAP ADA request yang masuk ke server
// Tugasnya: Cek apakah request membawa token JWT yang valid
//
// Alur kerja:
// 1. Request masuk → Filter ini dijalankan dulu
// 2. Ambil token dari header "Authorization"
// 3. Validasi token
// 4. Jika valid → tandai user sudah login di SecurityContext
// 5. Lanjutkan request ke Controller
// ============================================================

@Component  // ← Wajib ada! Supaya Spring bisa inject JwtFilter ke SecurityConfig
public class JwtFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserDetailsService userDetailsService;

    // ============================================================
    // Method utama yang dijalankan setiap ada request
    // ============================================================
    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        // ============================================================
        // LANGKAH 1: Ambil nilai dari header "Authorization"
        // Header Authorization biasanya berisi: "Bearer eyJhbGci..."
        // ============================================================
        String authHeader = request.getHeader("Authorization");

        String token = null;
        String username = null;

        // ============================================================
        // LANGKAH 2: Cek apakah header Authorization ada dan dimulai dengan "Bearer "
        // TODO: Tulis kondisi if untuk mengecek authHeader
        // Hint: authHeader != null && authHeader.startsWith("Bearer ")
        // ============================================================
        if (authHeader != null && authHeader.startsWith("Bearer ")) {

            // TODO: Ambil token dari header (hapus kata "Bearer " di depannya)
            // Hint: authHeader.substring(7) → mengambil string mulai index 7
            token = authHeader.substring(7);

            // TODO: Ambil username dari token menggunakan jwtUtil
            // Hint: jwtUtil.extractUsername(token)
            username = jwtUtil.extractUsername(token);
        }

        // ============================================================
        // LANGKAH 3: Validasi token dan set authentication ke SecurityContext
        // SecurityContext adalah tempat Spring menyimpan info user yang sedang login
        //
        // Cek:
        // - username tidak null (berarti ada token)
        // - user belum terauthentikasi sebelumnya di context
        // ============================================================
        if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {

            // TODO: Load data user dari database menggunakan userDetailsService
            // Hint: userDetailsService.loadUserByUsername(username)
            UserDetails userDetails = userDetailsService.loadUserByUsername(username);

            // TODO: Validasi token dengan jwtUtil.validateToken(token)
            // Jika valid, buat objek authentication dan set ke SecurityContext
            if (jwtUtil.validateToken(token)) {

                // TODO: Buat objek UsernamePasswordAuthenticationToken
                // Parameter: (userDetails, null, userDetails.getAuthorities())
                UsernamePasswordAuthenticationToken authToken =
                        new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());

                // TODO: Set authentication ke SecurityContextHolder
                // Ini menandakan bahwa user sudah terautentikasi
                // Hint: SecurityContextHolder.getContext().setAuthentication(authToken)
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        }

        // ============================================================
        // LANGKAH 4: Lanjutkan request ke filter berikutnya atau controller
        // WAJIB dipanggil agar request tidak terhenti di sini!
        // ============================================================
        filterChain.doFilter(request, response);
    }
}
