# Wakafcorner Pro - Android Mobile Application

![Wakafcorner Logo](app/src/main/res/drawable/wakafcorner.png)

**Wakafcorner Pro** adalah aplikasi Android berbasis Java untuk layanan dompet digital, PPOB (Pulsa & Payment Point Online Bank), pembayaran tagihan bulanan, transfer bank, isi saldo via Payment Gateway, dan Lapak UMKM.

---

## 📱 Informasi Aplikasi

- **Nama Aplikasi**: Wakafcorner
- **Package Name (Application ID)**: `com.wakafcorner.pro`
- **Target SDK / Compile SDK**: 36 (Android 14/15+)
- **Minimum SDK**: 27 (Android 8.1 Oreo)
- **Bahasa Pemrograman**: Java 8
- **UI System**: Android Material Design, CardView, Custom Toolbar, & Chrome Custom Tabs

---

## ✨ Fitur Utama

### 1. 💳 Isi Saldo & Payment Gateway
- **Integrasi Multi Payment Gateway**: Mendukung **DOKU**, **Midtrans**, dan **Xendit** dengan peluncuran halaman pembayaran otomatis menggunakan Chrome Custom Tabs.
- **Pilihan Nominal Cepat**: Tombol nominal cepat (10rb, 20rb, 50rb, 100rb, 200rb, 500rb) dan kalkulasi otomatis.

### 2. 📲 PPOB & Isi Ulang
- Pulsa Reguler & Transfer (Telkomsel, Indosat, XL, Axis, Tri, Smartfren, By.U)
- Paket Data, Paket Nelfon, & Paket SMS
- Token Listrik PLN
- Voucher Game, Streaming (Vidio, Spotify), & Google Play Code
- Masa Aktif Kartu

### 3. 🧾 Pembayaran Tagihan (PPOB Pascapayar)
- PLN Pascapayar
- BPJS Kesehatan
- PDAM (Seluruh Kabupaten/Kota)
- Telkom / Indihome / Internet & TV Kabel
- Multifinance (BFI, WOM, FIF, Adira, dll)
- PBB (Pajak Bumi & Bangunan)
- Gas PGN

### 4. 💸 Transfer & Disbursement
- Transfer ke sesama akun Wakafcorner
- Transfer ke Rekening Bank (BCA, Mandiri, BNI, BRI, BSI, dll) via Disbursement Gateway
- Pengisian E-Wallet (DANA, OVO, GoPay, LinkAja, ShopeePay, Maxim, Isaku, Sakuku, E-Money, Brizzi, TapCash)

### 5. 🏪 Lapak UMKM & Produk
- Katalog produk UMKM lokal
- Pendaftaran lapak & pencarian produk

### 6. 🔐 Keamanan & Fitur Tambahan
- **Autentikasi PIN & Biometrik**: Proteksi transaksi menggunakan PIN 6-digit & Sidik Jari (Biometric API).
- **Cetak Struk & PDF**: Cetak struk pembayaran via Thermal Printer Bluetooth & export bukti transaksi PDF.
- **Referral & Bonus Downline**: Sistem komisi referral dan jaringan downline.

---

## 🛠️ Teknologi & Library Utama

| Library / Tool | Kegunaan |
| :--- | :--- |
| **AndroidX AppCompat & Material3** | Komponen UI & Navigasi |
| **Volley** | Networking & HTTP Requests |
| **Firebase Crashlytics & Messaging** | Tracking Error & Push Notification |
| **Chrome Custom Tabs** | Web Redirection Payment Gateway |
| **Picasso & Glide** | Pemuatan & Caching Gambar |
| **Shimmer Android** | Efek Shimmer Skeleton Loading |
| **iTextPDF** | Generator Bukti Struk PDF |
| **RootBeer** | Root Detection Security |

---

## 🌐 Konfigurasi Domain & Endpoint

- **API Base URL**: `https://api.hkmseberangbersatu.com/`
- **Admin Assets Base URL**: `https://admin.hkmseberangbersatu.com/`
- **Website Resmi**: [https://wakafcorner.com/](https://wakafcorner.com/)
- **Customer Service Email**: `cs@wakafcorner.com`

---

## 🚀 Cara Menjalankan Proyek

### Syarat Perangkat Lunak
- **Android Studio**: Koala / Ladybug / 2024.1+
- **JDK**: Java Development Kit 17 atau 21

### Langkah Langkah Build
1. Clone repository ini:
   ```bash
   git clone https://github.com/wakafcorner-code/wakafcornerapp.git
   ```
2. Buka folder `wakafcorner` menggunakan Android Studio.
3. Tunggu proses **Gradle Sync** hingga selesai.
4. Jalankan aplikasi pada Emulator atau Perangkat Android fisik melalui perintah **Run (Shift + F10)**.

### Build APK / AAB via CLI
```bash
# Build APK Debug
./gradlew assembleDebug

# Build APK Release
./gradlew assembleRelease
```

---

## 🏢 Hak Cipta & Pengembang

Aplikasi ini dikembangkan dan dikelola secara resmi oleh:
**PT WAKAFCORNER DIGITAL SOLUTION**  
Website: [www.wakafcorner.com](https://www.wakafcorner.com)
