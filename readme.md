# Project Setup & Run Instructions

Dokumen ini berisi panduan langkah-demi-langkah untuk menyiapkan dan menjalankan proyek di lingkungan lokal Anda.
*This document provides a step-by-step guide to setting up and running the project in your local environment.*

---

## Requirements
Pastikan perangkat Anda sudah terinstal perangkat lunak berikut:
*Make sure your device has the following software installed:*

* **Java 21** atau versi terbaru / *or later.*
* **Maven 3.9+**
* **Git** (Include Git Bash).
* **IntelliJ IDEA**

---

## 1. Clone Project via HTTPS
1.  **Buka** repositori GitHub:
    **Navigate** to the GitHub repository:
    > [https://github.com/allobankdev/allo-backend-test](https://github.com/allobankdev/allo-backend-test)
2.  **Klik** tombol `<> Code` dan **salin** tautan HTTPS:
    **Click** the `<> Code` button and **copy** the HTTPS link:
    `https://github.com/allobankdev/allo-backend-test.git`
3.  **Tentukan** lokasi folder proyek di perangkat Anda (contoh: `C:/User/project/`).
    **Select** the project folder location on your device.
4.  **Klik kanan** di dalam folder tersebut dan **pilih** `Open Git Bash here`.
    **Right-click** inside the folder and **select** `Open Git Bash here`.
5.  **Jalankan** perintah berikut:
    **Execute** the following command:
    ```bash
    git clone -b development [https://github.com/allobankdev/allo-backend-test.git](https://github.com/allobankdev/allo-backend-test.git)
    ```
6.  **Tutup** Git Bash setelah proses selesai.
    **Close** Git Bash once the process is complete.

---

## 2. Build Project
1.  **Buka** IntelliJ IDEA.
    **Launch** IntelliJ IDEA.
2.  **Buka** proyek melalui menu `File` → `Open` dan **pilih** direktori proyek.
    **Open** the project via `File` → `Open` and **select** the project directory.
3.  **Tunggu** hingga proses pengunduhan dependensi selesai.
    **Wait** for the dependency download process to finish.
4.  **Pastikan** SDK proyek menggunakan Java 21:
    **Ensure** the Project SDK is set to Java 21:
    > `File` → `Project Structure` → `Project` → `SDK`
5.  **Jalankan** Maven Lifecycle:
    **Run** the Maven Lifecycle:
    * **Buka** tab `Maven` (sisi kanan). / **Open** the `Maven` tab (right side).
    * **Pilih** `Lifecycle`. / **Select** `Lifecycle`.
    * **Klik ganda** pada `clean`. / **Double-click** `clean`.
    * **Klik ganda** pada `install`. / **Double-click** `install`.

---

## 3. Run Project
1.  **Buka** menu `Run` → `Edit Configurations`.
    **Go to** `Run` → `Edit Configurations`.
2.  **Tambahkan** atau **pilih** konfigurasi `Spring Boot`.
    **Add** or **select** the `Spring Boot` configuration.
3.  **Pilih** *Main Class* aplikasi (contoh: `AllobankApplication`).
    **Select** the main application class.
4.  **Klik** tombol **Run** (ikon Play hijau).
    **Click** the **Run** button (green Play icon).

## 4. Endpoint Usage
Gunakan perintah cURL berikut untuk menguji berbagai tipe sumber daya (resource) setelah aplikasi berjalan:
*Use the following cURL commands to test different resource types once the application is running:*

1. Latest IDR Rate
``` 
  http://localhost:8080/api/finance/data/latest_idr_rates
```
2. Historical IDR USD
``` 
http://localhost:8080/api/finance/data/historical_idr_usd
```
3. Supported Currency
```
http://localhost:8080/api/finance/data/supported_currencies
```
**GitHub Username:** `farhaner`  
**Calculated Spread Factor:** `17091.355932203387`

Aplikasi ini menggunakan **Base Currency IDR terhadap USD** sebagai dasar perhitungan nilai tukar.

Dengan username GitHub **farhaner** yang terdiri dari **8 karakter**, sistem secara otomatis menerapkan **markup sebesar 8% (spread)** terhadap kurs pasar yang diperoleh dari **Frankfurter API**.

Spread ini digunakan untuk mensimulasikan **harga jual (Sell Price)** pada skenario **Money Changer**, di mana nilai jual mata uang umumnya **lebih tinggi dibandingkan kurs pasar**.