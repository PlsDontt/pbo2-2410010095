# P13 - Exception Handling dan Unit Test

Mata kuliah Pemrograman Berbasis Objek 2 (TIF1508), UNISKA Banjarmasin.

- Nama: M. Radu al-malikar
- NPM: 2410010095

## Hasil Pengujian

Panel Test Results menunjukkan 33 test lulus (12 `PeminjamanServiceTest`, 17 `ValidatorTest`,
dan 4 `PerpanjanganTest`). File `PerpanjanganTest.java` tidak saya ubah.

![Test Results: 33 test lulus](test-results-33-lulus.png)


## Catatan Eksperimen Praktikum 6

**1. `DENDA_PER_HARI` diubah menjadi 2000.**
Tiga test gagal: `kembaliTerlambatDikenaiDenda` (diharapkan 3000, hasilnya 6000) dan dua kasus
`hitungDendaSesuaiHariTerlambat`, yaitu 1 hari (diharapkan 1000, hasilnya 2000) dan 5 hari
(diharapkan 5000, hasilnya 10000). Kasus -2 dan 0 hari tetap lulus karena denda 0 dikalikan
berapa pun tetap 0. Artinya test mengunci tarif Rp1.000 per hari, sehingga perubahan tarif yang
tidak disengaja langsung ketahuan.

**2. `Math.max(0, hariTerlambat) * DENDA_PER_HARI` diubah menjadi `hariTerlambat * DENDA_PER_HARI`.**
Satu test gagal: `hitungDendaSesuaiHariTerlambat` untuk kasus -2 hari (diharapkan 0, hasilnya
-2000). Tanpa `Math.max`, buku yang dikembalikan sebelum jatuh tempo menghasilkan denda negatif,
padahal seharusnya tidak ada denda. Kasus 0, 1, dan 5 hari tetap lulus karena hasilnya tidak
negatif.

**3. Pemeriksaan `sudahKembali()` di `kembalikan` dijadikan komentar.**
Satu test gagal: `kembalikanDuaKaliDitolak` dengan pesan bahwa `AturanPeminjamanException`
diharapkan dilempar tetapi tidak ada yang dilempar. Artinya pengembalian kedua tidak ditolak lagi,
sehingga stok buku dapat bertambah dua kali untuk satu peminjaman.

**4. Anotasi `@BeforeEach` dihapus dari `PeminjamanServiceTest`.**
Delapan dari 12 test di kelas itu gagal dengan `NullPointerException`, karena `service`,
`bukuDao`, `buku`, dan `anggota` tidak pernah diisi. JUnit membuat object baru untuk setiap test,
sehingga field-nya kosong bila tidak disiapkan. Empat kasus `hitungDendaSesuaiHariTerlambat` tetap
lulus karena hanya memanggil method static dan tidak memakai data siap pakai. `@BeforeEach`
memastikan setiap test mulai dari data yang sama dan tidak bergantung pada urutan test.

## Deklarasi Penggunaan AI


Alat yang dipakai: Claude (Anthropic).

Keperluan:
- Menjelaskan isi Modul 13 dan menyusun langkah pengerjaan.
- Merapikan draf catatan eksperimen Praktikum 6.
