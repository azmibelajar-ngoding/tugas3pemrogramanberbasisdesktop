# Pemrograman Berbasis Objek - Manajemen Restoran

Ini adalah proyek tugas praktik 3 untuk mata kuliah Pemrograman Berbasis Objek (PBO). Aplikasi ini dikembangkan menggunakan bahasa Java dan bertujuan untuk mengimplementasikan berbagai konsep fundamental PBO, I/O, dan Operasi File dalam konteks studi kasus **Sistem Manajemen Restoran** sederhana.

## 🎯 Tujuan Pembelajaran

Tugas praktik ini berfungsi sebagai evaluasi terhadap pemahaman dan kemampuan mahasiswa dalam mengimplementasikan konsep-konsep PBO, dengan tiga indikator utama penilaian:

1.  Mampu mengimplementasikan konsep **Abstraksi** dan/atau **Inheritance**.
2.  Mampu mengimplementasikan konsep **Encapsulation**, **Polymorphism**, **Exception Handling**, **I/O**, dan **Operasi File**.
3.  Mampu mengimplementasikan materi-materi dasar seperti **Struktur Keputusan**, **Struktur Pengulangan**, **Array**, dan **String**.

## 💻 Fitur Utama Aplikasi

Program Manajemen Restoran ini menyediakan fungsionalitas utama yang mencakup:

* **Manajemen Menu:** Pengguna dapat menambahkan item baru ke menu, yang terdiri dari kategori **Makanan**, **Minuman**, atau **Diskon** khusus.
* **Tampilan Menu:** Menampilkan seluruh daftar menu restoran dengan detail harga dan kategori.
* **Pencatatan Pesanan:** Menerima dan mencatat item pesanan dari pelanggan.
* **Perhitungan Biaya:** Menghitung total biaya pesanan secara otomatis, termasuk penerapan diskon yang tersedia.
* **Struk Pesanan:** Menampilkan dan menyimpan struk pesanan pelanggan.
* **Persistensi Data:** Mengimplementasikan operasi I/O dan File untuk **menyimpan** dan **memuat** daftar menu serta struk pesanan dari/ke file teks, memastikan data tidak hilang saat program ditutup.

## 🏗️ Struktur Kelas dan Konsep PBO

Aplikasi ini dirancang dengan struktur kelas sebagai berikut untuk memenuhi persyaratan PBO:

* **`MenuItem`:** Sebuah **kelas abstrak** yang berfungsi sebagai kelas dasar (superclass) untuk semua item di menu. Kelas ini memiliki metode abstrak `tampilMenu()` yang mengimplementasikan konsep **Abstraksi** dan **Polymorphism**.
* **Kelas Turunan:** Terdapat tiga subkelas yang diturunkan dari `MenuItem`: **`Makanan`**, **`Minuman`**, dan **`Diskon`**. Masing-masing mengimplementasikan metode `tampilMenu()` sesuai dengan spesifikasinya.
* **`Menu`:** Kelas yang mengelola semua objek `MenuItem` menggunakan `ArrayList`.
* **`Pesanan`:** Kelas yang bertugas mencatat dan memproses item-item yang dipesan oleh pelanggan.
* **Encapsulation:** Semua atribut penting pada setiap kelas memiliki akses terbatas (*private*) dan diakses melalui metode *getter* dan *setter* untuk mengimplementasikan **Encapsulation**.
* **Exception Handling:** Penggunaan *try-catch* diimplementasikan untuk menangani pengecualian (misalnya `IndexOutOfBoundsException`) yang mungkin terjadi saat mencoba mengakses item yang tidak ada dalam menu.

## ⚙️ Cara Menjalankan Program

Proyek ini dikembangkan menggunakan bahasa **Java**. Untuk menjalankan kode sumber, pastikan Anda memiliki **Java Development Kit (JDK)** terinstal di sistem Anda.

1.  **Kloning Repositori:** Unduh atau klon repositori ini ke komputer Anda.
2.  **Kompilasi dan Jalankan:** Buka proyek ini menggunakan *Integrated Development Environment* (IDE) Java (seperti NetBeans atau IntelliJ IDEA).
3.  Jalankan file utama, kemungkinan besar adalah kelas yang berisi metode `main()`, yang berfungsi sebagai menu utama program.
