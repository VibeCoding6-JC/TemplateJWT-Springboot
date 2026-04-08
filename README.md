# 📚 Template Belajar Spring Boot JWT

Template ini dibuat untuk membantu kamu belajar JWT (JSON Web Token) di Spring Boot dari nol!

---

## 🤔 Apa itu JWT?

JWT adalah cara untuk **membuktikan identitas user** tanpa harus login ulang setiap kali ada request.

**Analogi:** Seperti tiket konser. Kamu beli tiket (login) → dapat tiket (token JWT). Tiap masuk pintu (request), kamu tunjukkan tiket → panitia verifikasi → boleh masuk.

**Format Token JWT:**
```
xxxxx.yyyyy.zzzzz
  ↑      ↑      ↑
Header Payload Signature
```

---

## 📁 Struktur Project

```
TemplateJWT/
├── pom.xml                          ← Dependency (library yang dipakai)
├── src/main/
│   ├── java/com/belajar/jwt/
│   │   ├── JwtApplication.java      ← Main class (titik awal aplikasi)
│   │   │
│   │   ├── model/
│   │   │   └── User.java            ← Representasi tabel users di database
│   │   │
│   │   ├── dto/
│   │   │   ├── LoginRequest.java    ← Data yang diterima saat login/register
│   │   │   └── LoginResponse.java   ← Data yang dikirim balik ke user
│   │   │
│   │   ├── repository/
│   │   │   └── UserRepository.java  ← Akses database (CRUD operations)
│   │   │
│   │   ├── service/
│   │   │   └── UserService.java     ← Logika bisnis (register, load user)
│   │   │
│   │   ├── util/
│   │   │   └── JwtUtil.java         ← Helper: buat & validasi token JWT
│   │   │
│   │   ├── filter/
│   │   │   └── JwtFilter.java       ← Penjaga: cek token di setiap request
│   │   │
│   │   ├── config/
│   │   │   └── SecurityConfig.java  ← Konfigurasi Spring Security
│   │   │
│   │   └── controller/
│   │       ├── AuthController.java      ← Endpoint login & register
│   │       └── ProtectedController.java ← Endpoint yang butuh token JWT
│   │
│   └── resources/
│       └── application.properties   ← Konfigurasi database & app
```

---

## 🔄 Alur Kerja JWT (Urutan Belajar)

```
1. USER LOGIN
   └─> POST /api/auth/login
         └─> AuthController.login()
               └─> AuthenticationManager (cek username & password)
                     └─> UserService.loadUserByUsername() (ambil dari DB)
                           └─> JwtUtil.generateToken() (buat token)
                                 └─> Return token ke user ✅

2. USER AKSES ENDPOINT PROTECTED
   └─> GET /api/protected/hello (dengan header: Authorization: Bearer <token>)
         └─> JwtFilter.doFilterInternal() (cek token dulu!)
               └─> JwtUtil.extractUsername() (ambil username dari token)
                     └─> JwtUtil.validateToken() (token valid?)
                           └─> Set authentication ke SecurityContext
                                 └─> Lanjut ke Controller ✅
```

---

## 📋 Urutan Belajar yang Disarankan

1. **`model/User.java`** → Pahami struktur data user
2. **`dto/LoginRequest.java`** dan **`dto/LoginResponse.java`** → Pahami DTO
3. **`repository/UserRepository.java`** → Pahami cara akses database
4. **`util/JwtUtil.java`** → **PALING PENTING** - Implementasikan fungsi JWT
5. **`service/UserService.java`** → Implementasikan registrasi & load user
6. **`filter/JwtFilter.java`** → Pahami cara filter bekerja
7. **`config/SecurityConfig.java`** → Konfigurasi keamanan
8. **`controller/AuthController.java`** → Implementasikan login & register
9. **`controller/ProtectedController.java`** → Buat endpoint yang butuh JWT

---

## 🚀 Cara Menjalankan

1. Buka project di IntelliJ IDEA atau VS Code
2. Pastikan Java 17 sudah terinstall
3. Jalankan: `mvn spring-boot:run`
4. Server berjalan di: `http://localhost:8080`
5. H2 Database Console: `http://localhost:8080/h2-console`

---

## 🧪 Cara Testing dengan Postman/Thunder Client

### 1. Register User
```
POST http://localhost:8080/api/auth/register
Content-Type: application/json

{
  "username": "john",
  "password": "password123"
}
```

### 2. Login (Dapat Token)
```
POST http://localhost:8080/api/auth/login
Content-Type: application/json

{
  "username": "john",
  "password": "password123"
}

Response: { "token": "eyJhbGci...", "tokenType": "Bearer" }
```

### 3. Akses Endpoint Protected
```
GET http://localhost:8080/api/protected/hello
Authorization: Bearer eyJhbGci...   ← Token dari langkah 2
```

---

## 💡 Tips Belajar

- Setiap file punya komentar `// TODO:` yang menjelaskan apa yang harus dilakukan
- Mulai dari `JwtUtil.java` karena itu inti dari JWT
- Gunakan H2 Console untuk melihat data di database
- Test setiap endpoint satu per satu dengan Postman

---

## 📦 Library yang Digunakan

| Library | Kegunaan |
|---------|----------|
| Spring Web | Membuat REST API |
| Spring Security | Keamanan & autentikasi |
| Spring Data JPA | ORM untuk database |
| H2 Database | Database in-memory (untuk belajar) |
| JJWT 0.11.5 | Buat & validasi token JWT |
