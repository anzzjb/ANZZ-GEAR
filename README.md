# ANZZ GEAR Native Android

Project Android Native Java tanpa WebView.

## Build APK
1. Buka folder ini dengan Android Studio, atau jalankan `gradle assembleDebug`.
2. APK debug akan muncul di `app/build/outputs/apk/debug/app-debug.apk`.

## Build APK melalui GitHub
1. Buat repository GitHub baru.
2. Upload seluruh isi folder project ini ke repository.
3. Buka tab **Actions** dan jalankan workflow **Build ANZZ GEAR APK**, atau push ke branch `main`.
4. Unduh artifact `ANZZ-GEAR-debug-apk` dari hasil workflow.

## Overlay
Buka aplikasi → Settings → Aktifkan Overlay. Izinkan **Tampilkan di atas aplikasi lain** pada pengaturan Android. Setelah itu buka Monitoring → Aktifkan Floating Monitor.

## Catatan porting
Ini adalah fondasi native pertama, bukan konversi 1:1 seluruh HTML. HOME, STATUS, SETTINGS, navigasi dasar, tema warna, SET NMP (kerangka), SET ANDRO (kerangka), Monitoring overlay, dan halaman Pembersihan informatif sudah dibuat native. Rincian seluruh konfigurasi, keyboard interaktif, data monitor perangkat, formulir saran, popup, dan fitur member dari HTML masih perlu dipindahkan serta diuji satu per satu.
