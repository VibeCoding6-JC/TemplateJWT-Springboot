# 📚 Template Belajar Spring Boot JWT

> Proyek ini adalah **template starter** untuk belajar JWT (JSON Web Token) di Spring Boot.
> Cocok untuk pemula yang ingin memahami cara kerja autentikasi modern di aplikasi web.

---

## 🤔 Apa itu JWT?

**JWT (JSON Web Token)** adalah cara modern untuk membuktikan identitas user di aplikasi web.

### Analogi Sehari-hari 🎫
Bayangkan kamu pergi ke konser:
1. Kamu **beli tiket** (login) → dapat tiket fisik
2. Setiap kali masuk pintu, kamu **tunjukkan tiket** → panitia verifikasi → boleh masuk
3. Tiket **ada masa berlakunya** → kalau kadaluarsa, harus beli lagi

Di aplikasi web:
- **Beli tiket** = Login dengan username & password
- **Dapat tiket** = Server memberikan Token JWT
- **Tunjukkan tiket** = Kirim token di setiap request (via header `Authorization`)
- **Tiket kadaluarsa** = Token JWT punya expiry time (misal 1 jam)

---

### Format Token JWT 🔍

Token JWT terdiri dari **3 bagian** yang dipisah tanda titik (`.`):

```
eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJqb2huIn0.abc123xyz
       ↑                      ↑                  ↑
    HEADER               PAYLOAD            SIGNATURE
  (algoritma)         (data user)        (tanda tangan)
```

| Bagian | Isi | Keterangan |
|--------|-----|------------|
| **Header** | Algoritma enkripsi | Contoh: `HS256` |
| **Payload** | Data user (username, expired, dll) | Bisa dibaca siapa saja! |
| **Signature** | Tanda tangan server | Hanya server yang bisa buat |

> ⚠️ **Penting:** Payload JWT bisa dibaca siapa saja (di-decode dengan Base64). Jangan simpan data sensitif seperti password di dalam token!

---

## 📁 Struktur Project & Penjelasannya

```
TemplateJWT/
├── pom.xml                              ← Daftar library (dependency) yang dipakai
│
└── src/main/
    ├── java/com/belajar/jwt/
    │   │
    │   ├── JwtApplication.java          ← [TITIK AWAL] Main class, aplikasi dimulai dari sini
    │   │
    │   ├── model/
    │   │   └── User.java                ← [DATABASE] Representasi tabel "users" di database
    │   │
    │   ├── dto/
    │   │   ├── LoginRequest.java        ← [REQUEST] Data yang diterima saat login/register
    │   │   └── LoginResponse.java       ← [RESPONSE] Data yang dikirim balik ke user (berisi token)
    │   │
    │   ├── repository/
    │   │   └── UserRepository.java      ← [DATABASE] Query ke database (cari user, cek username, dll)
    │   │
    │   ├── service/
    │   │   └── UserService.java         ← [LOGIKA] Proses register & load user dari database
    │   │
    │   ├── util/
    │   │   └── JwtUtil.java             ← [JWT CORE] Buat token, validasi token, ambil data dari token
    │   │
    │   ├── filter/
    │   │   └── JwtFilter.java           ← [PENJAGA] Intersep setiap request, cek token JWT
    │   │
    │   ├── config/
    │   │   ├── SecurityConfig.java      ← [KEAMANAN] Atur endpoint mana yang butuh login
    │   │   └── AppConfig.java           ← [KONFIGURASI] Bean-bean umum (PasswordEncoder)
    │   │
    │   └── controller/
    │       ├── AuthController.java      ← [API] Endpoint /login dan /register
    │       └── ProtectedController.java ← [API] Contoh endpoint yang butuh token JWT
    │
    └── resources/
        └── application.properties       ← Konfigurasi database, port, dll
```

---

## 🔄 Alur Kerja JWT — Step by Step

### Alur 1: Register & Login

```
USER                          SERVER
 │                               │
 │── POST /api/auth/register ───>│
 │   { username, password }      │
 │                               │── UserService.registerUser()
 │                               │   → Hash password (BCrypt)
 │                               │   → Simpan ke database
 │<─── 200 OK ──────────────────│
 │                               │
 │── POST /api/auth/login ──────>│
 │   { username, password }      │
 │                               │── AuthController.login()
 │                               │   → Verifikasi username & password
 │                               │   → JwtUtil.generateToken(username)
 │                               │   → Buat token JWT
 │<─── { "token": "eyJ..." } ───│
 │                               │
```

### Alur 2: Akses Endpoint Protected

```
USER                          JWTFILTER                    CONTROLLER
 │                               │                              │
 │── GET /api/protected/hello ──>│                              │
 │   Authorization: Bearer eyJ...│                              │
 │                               │── Ambil token dari header    │
 │                               │── JwtUtil.extractUsername()  │
 │                               │── JwtUtil.validateToken()    │
 │                               │                              │
 │                         [Token Valid?]                        │
 │                          ↓         ↓                         │
 │                         YES        NO                         │
 │                          │         │                         │
 │                          │── Set Authentication ────────────>│
 │                          │                          Controller memproses
 │<─── Response ────────────│──────────────────────────────────│
 │                                    │                         │
 │<─── 401 Unauthorized ─────────────│                         │
```

---

## 📋 Urutan Belajar yang Disarankan

Ikuti urutan ini agar tidak bingung:

### Step 1 — Pahami Model Data
📄 **`model/User.java`**
- Ini adalah representasi tabel `users` di database
- Field: `id`, `username`, `password` (hashed), `role`

### Step 2 — Pahami DTO (Data Transfer Object)
📄 **`dto/LoginRequest.java`** dan **`dto/LoginResponse.java`**
- `LoginRequest` = data yang masuk dari user (username + password)
- `LoginResponse` = data yang keluar ke user (token JWT)
- DTO digunakan supaya kita bisa kontrol data apa yang masuk/keluar API

### Step 3 — Pahami Repository (Akses Database)
📄 **`repository/UserRepository.java`**
- Spring Data JPA menyediakan CRUD otomatis
- Kita hanya perlu tambahkan method khusus: `findByUsername()`, `existsByUsername()`

### Step 4 — Implementasi JWT Helper ⭐ (PALING PENTING!)
📄 **`util/JwtUtil.java`**
- `generateToken(username)` → Buat token JWT baru
- `validateToken(token)` → Cek apakah token valid
- `extractUsername(token)` → Ambil username dari token

### Step 5 — Implementasi Service
📄 **`service/UserService.java`**
- `registerUser()` → Daftarkan user baru (hash password dulu!)
- `loadUserByUsername()` → Load user dari database (dipanggil Spring Security)

### Step 6 — Pahami JWT Filter
📄 **`filter/JwtFilter.java`**
- Berjalan **setiap ada request** yang masuk
- Tugasnya: cek header `Authorization`, validasi token, set authentication

### Step 7 — Konfigurasi Security
📄 **`config/SecurityConfig.java`**
- Atur endpoint mana yang **bebas akses** dan mana yang **harus login**
- Daftarkan `JwtFilter` ke filter chain

### Step 8 — Buat Endpoint API
📄 **`controller/AuthController.java`**
- `POST /api/auth/register` → Registrasi user baru
- `POST /api/auth/login` → Login & dapat token JWT

📄 **`controller/ProtectedController.java`**
- Contoh endpoint yang **hanya bisa diakses** jika punya token JWT yang valid

---

## 🛠️ Persiapan Sebelum Mulai

### Yang Perlu Diinstall:
1. **Java 17** atau lebih baru
   - Download: https://adoptium.net/
   - Cek versi: `java -version`

2. **Maven** (biasanya sudah bundled di IntelliJ)
   - Cek versi: `mvn -version`

3. **IDE** (pilih salah satu):
   - [IntelliJ IDEA](https://www.jetbrains.com/idea/) (Rekomendasi untuk Java)
   - [VS Code](https://code.visualstudio.com/) + Extension Pack for Java

4. **Postman** atau **Thunder Client** (untuk testing API)
   - Download Postman: https://www.postman.com/downloads/

---

## 🚀 Cara Menjalankan Project

### Langkah 1: Clone / Buka Project
```bash
# Jika clone dari GitHub:
git clone https://github.com/VibeCoding6-JC/TemplateJWT-Springboot.git
cd TemplateJWT-Springboot
```

### Langkah 2: Jalankan Aplikasi
```bash
mvn spring-boot:run
```

Atau di IntelliJ: Klik tombol ▶️ di `JwtApplication.java`

### Langkah 3: Verifikasi Berjalan
Buka browser, akses:
- `http://localhost:8080` → Aplikasi Spring Boot
- `http://localhost:8080/h2-console` → Database H2 (in-memory)

> **H2 Console Settings:**
> - JDBC URL: `jdbc:h2:mem:testdb`
> - Username: `sa`
> - Password: _(kosong)_

---

## 🧪 Testing API dengan Postman

### 1️⃣ Register User Baru
```
Method: POST
URL: http://localhost:8080/api/auth/register
Headers:
  Content-Type: application/json

Body (JSON):
{
  "username": "john",
  "password": "password123"
}

Response yang diharapkan:
{
  "message": "User berhasil didaftarkan"
}
```

### 2️⃣ Login (Dapatkan Token)
```
Method: POST
URL: http://localhost:8080/api/auth/login
Headers:
  Content-Type: application/json

Body (JSON):
{
  "username": "john",
  "password": "password123"
}

Response yang diharapkan:
{
  "token": "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJqb2huIn0...",
  "tokenType": "Bearer"
}
```

> 📋 **Copy token-nya!** Kamu butuh ini untuk langkah berikutnya.

### 3️⃣ Akses Endpoint Protected
```
Method: GET
URL: http://localhost:8080/api/protected/hello
Headers:
  Authorization: Bearer eyJhbGciOiJIUzI1NiJ9...   ← Token dari langkah 2

Response yang diharapkan:
"Halo, john! Kamu berhasil mengakses endpoint protected."
```

### 4️⃣ Akses Tanpa Token (Harusnya Gagal)
```
Method: GET
URL: http://localhost:8080/api/protected/hello
(Tanpa header Authorization)

Response yang diharapkan:
HTTP 401 Unauthorized
```

---

## ❓ FAQ — Pertanyaan yang Sering Ditanyakan

**Q: Kenapa password tidak disimpan plain text?**
> A: Keamanan! Jika database bocor, hacker tidak bisa tahu password aslinya. BCrypt mengubah `"password123"` menjadi string acak seperti `"$2a$10$..."` yang tidak bisa dibalik.

**Q: Kenapa pakai H2 Database, bukan MySQL?**
> A: H2 adalah database in-memory yang berjalan langsung di Java tanpa perlu install apapun. Cocok untuk belajar! Untuk production, ganti ke MySQL atau PostgreSQL.

**Q: Token JWT bisa dibaca orang lain?**
> A: Payload token bisa di-decode dengan Base64, tapi tidak bisa dipalsukan karena ada **Signature**. Jangan simpan password atau data sensitif di dalam token.

**Q: Apa bedanya Authentication vs Authorization?**
> A: **Authentication** = Siapa kamu? (Login dengan username & password). **Authorization** = Apa yang boleh kamu lakukan? (Role: USER atau ADMIN).

**Q: Error "Circular Dependency"?**
> A: Ini terjadi ketika Bean A butuh Bean B, dan Bean B juga butuh Bean A (seperti lingkaran). Solusinya: pisahkan `PasswordEncoder` ke kelas konfigurasi terpisah (`AppConfig.java`).

---

## 📦 Library yang Digunakan

| Library | Versi | Kegunaan |
|---------|-------|----------|
| Spring Boot | 3.2.0 | Framework utama |
| Spring Web | - | Membuat REST API |
| Spring Security | - | Keamanan & autentikasi |
| Spring Data JPA | - | ORM untuk akses database |
| H2 Database | - | Database in-memory (untuk belajar) |
| JJWT (io.jsonwebtoken) | 0.11.5 | Buat & validasi token JWT |

---

## 🗺️ Konsep Penting yang Dipelajari

| Konsep | Di mana? | Keterangan |
|--------|----------|------------|
| JWT Token | `JwtUtil.java` | Buat, validasi, decode token |
| BCrypt | `AppConfig.java` | Hash password yang aman |
| Filter Chain | `JwtFilter.java` | Intersep request sebelum ke controller |
| UserDetailsService | `UserService.java` | Interface Spring Security untuk load user |
| SecurityFilterChain | `SecurityConfig.java` | Atur aturan keamanan endpoint |
| DTO Pattern | `dto/` | Pisahkan model database dari data API |
| Repository Pattern | `UserRepository.java` | Abstraksi akses database |

---

## 🙋 Author

Dibuat untuk keperluan belajar di kelas **JB Batch 30**.

Jika ada pertanyaan, tanyakan langsung di kelas ya! 🚀
