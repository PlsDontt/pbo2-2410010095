# P11 - Akses Database dengan JDBC

Mata kuliah Pemrograman Berbasis Objek 2, Pertemuan 11.
Nama: M.Radu al-malikar | NPM: 2410010095


## Tangkapan layar keluaran CrudAnggotaKonsol

![Keluaran CrudAnggotaKonsol](Screenshot/crud-anggota.png)

Percobaan menghapus anggota 2410010001 ditolak MySQL (error 1451). Anggota ini masih
punya dua baris di tabel `peminjaman` (id 1 dan 5) yang merujuk ke `anggota.id` lewat
FOREIGN KEY `fk_peminjaman_anggota`. MySQL menolak menghapus data induk yang masih
dipakai data lain agar tidak ada peminjaman yang menunjuk ke anggota yang sudah tidak ada.


## Jawaban eksperimen Praktikum 6
**1. Laragon di-Stop, lalu menjalankan `UjiKoneksi`.**
Muncul `Koneksi gagal: Communications link failure ...` dengan keterangan bahwa driver tidak
menerima paket apa pun dari server. Penyebabnya server MySQL tidak aktif sehingga koneksi ke
port 3306 ditolak. Pesan itu dicetak oleh blok `catch (SQLException e)` di `UjiKoneksi`.

**2. `config.properties` diganti nama menjadi `config.txt`, lalu menjalankan `UjiKoneksi`.**
Terjadi `java.lang.IllegalStateException: File config.properties tidak ditemukan. Salin
config.example.properties menjadi config.properties.` Exception dilempar dari method
`bacaKonfigurasi()` di kelas `KoneksiDatabase` (dipanggil oleh `buka()`, yang dipanggil
dari `UjiKoneksi.main`). Karena `IllegalStateException` bukan `SQLException`, ia tidak
tertangkap `catch` di `UjiKoneksi` sehingga program berhenti dengan stack trace.

**3. Di `CrudBukuKonsol`, kode `PBO-101` diubah menjadi `PBO-001`.**
`INSERT` ditolak dengan `SQLIntegrityConstraintViolationException: Duplicate entry 'PBO-001'
for key 'buku.kode'`. Constraint yang bekerja adalah `UNIQUE` pada kolom `kode`
(`kode VARCHAR(10) NOT NULL UNIQUE`). Kode `PBO-001` sudah dipakai buku
"Core Java Fundamentals", dan MySQL tidak mengizinkan dua buku dengan kode yang sama.
Program berhenti di `tambah()`, jadi tidak ada data yang berubah.

**4. Di `cariJudul`, baris `ps.setString(1, "%" + kata + "%")` dihapus.**
Kode tetap bisa dikompilasi, tetapi saat `executeQuery()` dijalankan muncul
`java.sql.SQLException: No value specified for parameter 1`. Tanda `?` pada
`WHERE judul LIKE ?` belum punya nilai sehingga query tidak dapat dikirim. Karena exception
terjadi sebelum `hapus(id)` dipanggil, buku uji `PBO-101` tertinggal di database. Bersihkan
dengan `DELETE FROM buku WHERE kode = 'PBO-101';` atau jalankan ulang skrip SQL, kalau tidak,
eksekusi berikutnya gagal dengan `Duplicate entry 'PBO-101'`.

## Deklarasi penggunaan AI

Saya menggunakan Claude (Anthropic) untuk menjelaskan langkah-langkah modul, memeriksa
kode `CrudAnggotaKonsol` terhadap ketentuan modul dan merapikan README ini.
