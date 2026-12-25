# P14 - Transaksi, Laporan, dan Uji Kegunaan

Mata kuliah Pemrograman Berbasis Objek 2 (TIF1508), UNISKA Banjarmasin.

- Nama: M. Radu al-malikar
- NPM: 2410010095

## Cara Menjalankan

1. Jalankan `database/pbo2_perpustakaan.sql` di HeidiSQL (Laragon, MySQL 8).
2. Salin `config.example.properties` menjadi `config.properties`, lalu isi user dan kata sandi MySQL.
   File `config.properties` tidak di-commit.
3. Jalankan `AplikasiSiPerpus`. Jendela utama berisi tab Buku, Anggota, Peminjaman, dan Laporan.

## Hasil Pengujian

Panel Test Results menunjukkan 43 test lulus:

| Kelas test | Jumlah |
|---|---|
| `ValidatorTest` (P13) | 17 |
| `PeminjamanServiceTest` (P13) | 12 |
| `PerpanjanganTest` (latihan mandiri P13) | 4 |
| `FormatTest` | 7 |
| `EksporCsvTest` | 3 |

Modul menyebut 39 test karena belum menghitung 4 test `PerpanjanganTest` dari latihan mandiri
Pertemuan 13. Test itu tetap saya sertakan karena method `perpanjang` ada di `PeminjamanService`,
jadi 39 + 4 = 43.

![Test Results: 43 test lulus](test-results-43-lulus.png)

## Jawaban Eksperimen Praktikum 6

**1. `IS NULL` diganti `= NULL` pada `LaporanDaoJdbc.peminjamanAktif`.**
Tabel di halaman Peminjaman menjadi kosong, padahal data contoh berisi 4 peminjaman yang belum
dikembalikan. Tidak ada pesan error. Di SQL, perbandingan apa pun dengan NULL menghasilkan
UNKNOWN, bukan TRUE, sehingga `tanggal_kembali = NULL` tidak pernah cocok dengan baris mana pun.
Untuk memeriksa nilai kosong harus memakai `IS NULL` atau `IS NOT NULL`.

**2. Meminjamkan buku kepada anggota yang sama sampai empat kali.**
Saya memakai Siti Rahmah yang tidak memiliki pinjaman aktif. Tiga peminjaman pertama berhasil,
peminjaman keempat ditolak dengan pesan "Siti Rahmah sudah meminjam 3 buku. Kembalikan salah
satu buku terlebih dahulu." Pesan ini dibuat oleh `PeminjamanService.pinjam` sebagai
`AturanPeminjamanException` (karena `jumlahAktif` sudah mencapai `BATAS_PINJAM`), lalu
ditangkap `PeminjamanController` dan ditampilkan lewat `PanelPeminjaman.tampilkanPeringatan`.
Aturannya tidak ditulis di view maupun controller.

**3. Mengembalikan buku setelah jatuh tempo, lalu membuka tab Buku.**
Saya mengembalikan peminjaman Nur Aisyah (Core Java Fundamentals, jatuh tempo 12/09/2026) dengan
tanggal 25/12/2026. Aplikasi mencatat keterlambatan 104 hari dan menampilkan denda Rp104.000.
Stok buku langsung bertambah di tab Buku karena dua hal. Pertama, `PeminjamanService.kembalikan`
menyimpan stok baru ke database lewat `bukuDao.ubah`. Kedua, saat tab Buku dibuka, event
`halamanTabStateChanged` di `JendelaUtama` menjalankan `bukuController::segarkan`, sehingga data
buku dibaca ulang dari database setiap kali tab dibuka.

## Jawaban Eksperimen Tugas 2

**1. Laporan 01/09/2026 sampai 30/09/2026 dengan status Terlambat.**
Pada 25/12/2026 tampil 4 baris (peminjaman nomor 3, 4, 6, dan 8), yaitu semua peminjaman September
yang belum dikembalikan, karena jatuh temponya sudah lewat.
Hasilnya bergantung pada hari pengujian karena status Terlambat dibandingkan dengan tanggal acuan
`LocalDate.now()` (`p.jatuh_tempo < ?` dengan parameter hari ini). Peminjaman yang hari ini belum
melewati jatuh tempo bisa berubah menjadi terlambat di hari berikutnya, dan peminjaman yang sudah
dikembalikan tidak lagi termasuk. Karena itu laporan yang sama bisa berbeda jika dicoba pada hari lain.

**2. Ekspor CSV lalu dibuka di Excel.**
Ya, kolom Denda dapat dijumlahkan dengan `=SUM(...)`. Untuk September 2026 hasilnya 6000,
sama dengan ringkasan "8 transaksi, total denda Rp6.000" di aplikasi.
Ini bisa karena `BarisLaporanTableModel` menyimpan denda sebagai angka `Long` dan `EksporCsv`
menulis `3000`, bukan teks `Rp3.000`. Tampilan Rp di layar hanya diurus `RupiahRenderer`.
Pemisah titik koma dan penanda UTF-8 membuat kolom terbaca dengan benar di Excel berbahasa Indonesia.

**3. Cetak dengan Microsoft Print to PDF.**
Judul di atas setiap halaman berbunyi "SiPerpus, Daftar Peminjaman 01/09/2026 sampai 30/09/2026",
dan di bawah halaman tercetak "Halaman 1". Judul berasal dari `LaporanController.cetak`, sedangkan
nomor halaman berasal dari `MessageFormat("Halaman {0}")` pada `JTable.print`.

## Deklarasi Penggunaan AI

Alat yang dipakai: Claude (Anthropic).

Keperluan:
- Menjelaskan isi Modul 14 dan menyusun langkah pengerjaan.
- Menyiapkan salinan kode dari modul dan menyusun kelas yang tidak dicantumkan lengkap di modul
  (`AnggotaDaoJdbc`, `LaporanDao`, `RekapBuku`, `BarisLaporanTableModel`, `RupiahRenderer`,
  `PenampilPilihan`, method `segarkan` di `BukuController`, serta method penghubung view untuk
  `PanelPeminjaman`, `JendelaUtama`, dan `PanelLaporan`). Ketiga form saya susun sendiri di tab
  Design.
- Memeriksa proyek dan memperbaiki form: menambah label Tanggal kembali, mengatur Grid Bag
  (Fill, Weight X, Insets) di `PanelPeminjaman`, memberi lebar 10 kolom pada isian tanggal, dan
  menghapus event kosong pada `dariField` di `PanelLaporan`.
- Membantu memperbaiki error kompilasi saat menyusun proyek.
- Menyusun draf jawaban eksperimen yang saya cocokkan dengan hasil di komputer saya.
