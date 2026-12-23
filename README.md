# Wakafcorner Pro - Android Mobile Application

![Platform](https://img.shields.io/badge/Platform-Android-green.svg?style=flat&logo=android)
![Language](https://img.shields.io/badge/Language-Java_8-orange.svg?style=flat&logo=java)
![Target SDK](https://img.shields.io/badge/Target%20SDK-36-blue.svg?style=flat)
![Min SDK](https://img.shields.io/badge/Min%20SDK-27%20(Android%208.1)-lightgrey.svg?style=flat)
![License](https://img.shields.io/badge/License-Proprietary-red.svg?style=flat)

<p center="align">
  <img src="app/src/main/res/drawable/wakafcorner.png" alt="Wakafcorner Logo" width="180"/>
</p>

**Wakafcorner Pro** adalah aplikasi Android native berbasis Java yang menyediakan layanan finansial terpadu meliputi dompet digital, PPOB (Pulsa, Paket Data, Token Listrik, & Payment Point Online Bank), pembayaran tagihan bulanan, transfer bank, integrasi Payment Gateway, serta platform Lapak UMKM.

---

## ðŸ“± Informasi Proyek & Spesifikasi Teknis

| Parameter | Spesifikasi |
| :--- | :--- |
| **Nama Aplikasi** | Wakafcorner |
| **Application ID** | `com.wakafcorner.pro` |
| **Namespace Gradle** | `com.wakafcorner.pro` |
| **Target SDK / Compile SDK** | 36 (Android 14 / 15+) |
| **Minimum SDK** | 27 (Android 8.1 Oreo) |
| **Bahasa Pemrograman** | Java 8 |
| **UI Design System** | Modern Material Design, CardView, Custom Toolbar, & Custom Tabs |
| **Perusahaan** | PT WAKAFCORNER DIGITAL SOLUTION |
| **Website Resmi** | [www.wakafcorner.com](https://www.wakafcorner.com) |

---

## âœ¨ Fitur-Fitur Utama Aplikasi

### 1. ðŸ’³ Isi Saldo & Payment Gateway (Topup)
- **Multi Payment Gateway**: Integrasi gateway **DOKU**, **Midtrans**, dan **Xendit** dengan *redirect* pembayaran otomatis menggunakan Chrome Custom Tabs.
- **Pilihan Nominal Cepat**: Pilihan *nominal preset* (Rp 10.000, Rp 20.000, Rp 50.000, Rp 100.000, Rp 200.000, Rp 500.000).

### 2. ðŸ“² PPOB (Isi Ulang & Voucher)
- **Pulsa & Paket Data**: Telkomsel, Indosat Ooredoo, XL Axiata, Axis, Tri, Smartfren, By.U (Reguler & Transfer).
- **Listrik PLN**: Pembelian Token Listrik PLN Prepaid.
- **Voucher Hiburan & Game**: Google Play Code, Voucher Game (Mobile Legends, Free Fire, PUBG, Unipin), Streaming (Vidio, Spotify).
- **Masa Aktif Kartu**: Pembelian perpanjangan masa aktif kartu.

### 3. ðŸ§¾ Pembayaran Tagihan (PPOB Pascapayar)
- **Tagihan Listrik**: PLN Pascapayar & Non-Taglis.
- **Kesehatan**: BPJS Kesehatan.
- **Air Bersih**: PDAM Seluruh Kabupaten & Kota di Indonesia.
- **Telekomunikasi & TV**: Telkom, Indihome, Biznet, First Media, TV Kabel.
- **Finance**: Multifinance (FIF, WOM, BFI, Adira, Mega Auto Finance, dll).
- **Lainnya**: Pajak Bumi & Bangunan (PBB) & Gas PGN.

### 4. ðŸ’¸ Transfer & Disbursement
- Transfer Saldo ke sesama pengguna Wakafcorner.
- Transfer antar Rekening Bank (BCA, Mandiri, BNI, BRI, BSI, CIMB, Permata, dll) via Disbursement Gateway.
- Topup E-Wallet / Dompet Digital: DANA, OVO, GoPay, LinkAja, ShopeePay, Maxim Driver/User, Gojek Driver, Grab Driver, Isaku, Sakuku, Doku, Brizzi, TapCash, & Mandiri E-Money.

### 5. ðŸª Lapak UMKM & Produk
- Katalog produk UMKM lokal berbasis kategori.
- Pendaftaran mitra lapak & fitur pencarian produk terpadu.

### 6. ðŸ”’ Keamanan & Fitur Tambahan
- **Proteksi PIN 6-Digit & Biometrik**: Keamanan ganda dengan transaksi terenkripsi & verifikasi Sidik Jari (Fingerprint API).
- **Cetak Struk & Ekspor PDF**: Cetak bukti bayar menggunakan Thermal Printer Bluetooth & ekspor dokumen PDF.
- **Referral & Bonus Downline**: Sistem jaringan referral, komisi downline, dan kalkulator bonus.

---

## ðŸ—ï¸ Struktur Direktori Proyek

```text
wakafcorner/
â”œâ”€â”€ app/
â”‚   â”œâ”€â”€ build.gradle                   # Konfigurasi dependensi & build variants
â”‚   â”œâ”€â”€ google-services.json           # Konfigurasi Google Services & Firebase
â”‚   â””â”€â”€ src/
â”‚       â””â”€â”€ main/
â”‚           â”œâ”€â”€ AndroidManifest.xml    # Deklarasi izin & komponen aplikasi
â”‚           â”œâ”€â”€ java/
â”‚           â”‚   â””â”€â”€ com/wakafcorner/pro/
â”‚           â”‚       â”œâ”€â”€ AwalActivity/         # Halaman splash & landing
â”‚           â”‚       â”œâ”€â”€ LoginActivity/        # Halaman autentikasi masuk
â”‚           â”‚       â”œâ”€â”€ DaftarActivity/       # Halaman pendaftaran
â”‚           â”‚       â”œâ”€â”€ MainActivity/         # Activity navigasi utama
â”‚           â”‚       â”œâ”€â”€ MenuActivity/         # Fragment Home, Akun, Bonus, Produk, Inbox
â”‚           â”‚       â”œâ”€â”€ DepositActivity/      # Fitur Isi Saldo & Payment Gateway
â”‚           â”‚       â”œâ”€â”€ TransferActivity/     # Fitur Transfer Bank & Sesama
â”‚           â”‚       â”œâ”€â”€ EmailVerifikasiActivity/ # Verifikasi email OTP
â”‚           â”‚       â””â”€â”€ Utility/              # Server, Session, Bearer, PaymentGatewayHelper
â”‚           â””â”€â”€ res/
â”‚               â”œâ”€â”€ drawable/          # Gambar, ikon, & logo resmi Wakafcorner
â”‚               â”œâ”€â”€ layout/            # Layout XML tampilan aplikasi
â”‚               â””â”€â”€ values/            # Color palette, strings, & styles
â”œâ”€â”€ gradle.properties                 # Konfigurasi endpoint API & URL backend
â”œâ”€â”€ settings.gradle                   # Konfigurasi modul Gradle
â””â”€â”€ README.md                         # Dokumentasi resmi proyek
```

---

## ðŸ› ï¸ Teknologi & Dependensi Utama

| Library / Tools | Versi | Kegunaan |
| :--- | :--- | :--- |
| **AndroidX AppCompat** | `1.7.1` | Komponen dasar UI & kompatibilitas backward |
| **Material Components** | `1.13.0` | Material Design cards, buttons, & bottomsheets |
| **Volley** | `1.2.1` | HTTP networking library & JSON parsing |
| **Firebase Crashlytics & Messaging** | `20.0.3` / `25.0.1` | Analytics, crash reporting, & push notifications |
| **Chrome Custom Tabs** | `1.9.0` | In-app browser aman untuk Payment Gateway |
| **Biometric API** | `1.1.0` | Otentikasi sidik jari lokal |
| **Picasso / Glide** | `5.0.5` | Pemuatan & caching gambar produk/banner |
| **Shimmer Android** | `0.5.0` | Skeleton loading effect |
| **iTextPDF** | `5.5.13.4` | Generator struk bukti bayar format PDF |
| **RootBeer** | `0.1.1` | Deteksi keamanan perangkat ter-root |

---

## ðŸŒ Konfigurasi Server & Network Security

Endpoint API dikonfigurasi melalui `gradle.properties` dan dibungkus di `Server.java`:

- **Domain API Utama**: `https://api.wakafcorner.com/`
- **Domain Admin & Assets**: `https://admin.wakafcorner.com/`
- **Official Website**: [https://wakafcorner.com/](https://wakafcorner.com/)
- **Email Customer Service**: `cs@wakafcorner.com`

---

## ðŸš€ Panduan Jalankan Proyek (Build & Run)

### Requirements
- **Android Studio**: Koala, Ladybug, atau lebih baru.
- **JDK**: Java Development Kit 17 atau 21.

### Langkah-Langkah:
1. **Clone Repository**:
   ```bash
   git clone https://github.com/wakafcorner-code/wakafcornerapp.git
   ```
2. **Buka Proyek**: Buka folder `wakafcorner` di Android Studio.
3. **Sync Gradle**: Biarkan Android Studio mengunduh seluruh dependensi hingga selesai (*Gradle Sync*).
4. **Jalankan Aplikasi**: Pilih perangkat Emulator atau Device Fisik, lalu tekan **Run (Shift + F10)**.

### Perintah Build Terminal (Gradle CLI)
```bash
# Kompilasi APK Debug
./gradlew assembleDebug

# Kompilasi APK Release
./gradlew assembleRelease
```

---

## ðŸ“„ Lisensi & Hak Cipta

Dikelola dan dikembangkan secara resmi oleh:  
**PT WAKAFCORNER DIGITAL SOLUTION**  
Website: [www.wakafcorner.com](https://www.wakafcorner.com)  
Email Support: `cs@wakafcorner.com`
