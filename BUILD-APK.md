# Cara membangun APK Kunci untuk Samsung Galaxy M15 5G

Proyek ini membangun aplikasi Android bernama **Kunci**. Ketukan pada ikon akan mengunci layar menggunakan izin Device Administrator Android.

## Build melalui GitHub Actions
1. Buat repository GitHub baru.
2. Unggah seluruh isi folder proyek ini ke root repository (pastikan folder `.github/workflows` ikut terunggah).
3. Buka tab **Actions**.
4. Pilih workflow **Build APK**, lalu tekan **Run workflow**.
5. Setelah proses selesai dengan status berhasil, buka hasil run dan unduh artifact **Kunci-APK**.
6. Ekstrak ZIP artifact, lalu instal `app-debug.apk` di Samsung Galaxy M15 5G.

## Aktivasi pertama
1. Buka aplikasi **Kunci**.
2. Setujui aktivasi **Aplikasi admin perangkat**.
3. Setelah aktif, ketuk ikon Kunci untuk mematikan layar.

Untuk menghapus aplikasi, nonaktifkan dahulu izin admin perangkat melalui Pengaturan > Keamanan dan privasi > Pengaturan keamanan lainnya > Aplikasi admin perangkat > Kunci.

## Catatan
APK belum disertakan di dalam proyek sumber ini. APK harus dihasilkan oleh proses build Android/Gradle.
