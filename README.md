# Kunci (versi Samsung)

Aplikasi satu-ketukan untuk mengunci layar, pengganti Kunci.apk vivo.
Memakai Device Admin (`DevicePolicyManager.lockNow()`), jadi tidak perlu tanda tangan sistem.

## Cara mendapatkan APK

**A. Android Studio:** File > Open folder ini, tunggu sync, lalu Build > Build APK(s).
Hasil: `app/build/outputs/apk/debug/app-debug.apk` (sudah ditandatangani debug key, langsung bisa diinstal).

**B. GitHub Actions (tanpa PC):** upload folder ini ke repo GitHub baru, buka tab Actions > "Build APK" > Run workflow, lalu unduh artifact `Kunci-APK`.

## Pemakaian
1. Instal APK, buka "Kunci".
2. Aktifkan administrator perangkat saat diminta (sekali saja).
3. Setelah itu, setiap ikon diketuk layar langsung terkunci. Tambahkan ikon ke layar utama.

Untuk mencabut: Pengaturan > Keamanan dan privasi > Pengaturan keamanan lainnya > Aplikasi admin perangkat > Kunci > nonaktifkan, lalu copot.
