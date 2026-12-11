# P12 - Integrasi GUI dan Database dengan DAO

Mata kuliah Pemrograman Berbasis Objek 2, Pertemuan 12.
Nama: M. Radu al-malikar | NPM: 2410010095


## Jawaban eksperimen Praktikum 6

**1. Menambah satu buku, menutup aplikasi, lalu menjalankannya lagi.**
Buku yang ditambahkan masih ada karena tersimpan di tabel `buku` pada MySQL, yang hidup
terpisah dari aplikasi. Pada Pertemuan 10, `BukuDaoMemori` menyimpan buku di `List` dalam
memori, sehingga buku tambahan hilang saat aplikasi ditutup dan daftar kembali ke lima buku
contoh.

**2. Memilih buku PBO-001 lalu klik Hapus.**
Penghapusan ditolak karena PBO-001 (id 1) masih dipakai tiga baris di tabel `peminjaman`
(id 1, 3, dan 7) lewat `FOREIGN KEY fk_peminjaman_buku`. MySQL menolak `DELETE` dan
melempar `SQLIntegrityConstraintViolationException`. Exception itu ditangkap di
`BukuDaoJdbc.hapus()` lalu dibungkus menjadi `DataAksesException` berpesan "Buku tidak dapat
dihapus karena sudah memiliki riwayat peminjaman." Controller menangkapnya di `jalankan()`
dan meminta view menampilkan dialog. Kalimat pertama pada dialog berasal dari DAO, sedangkan
bagian "Detail:" adalah pesan asli dari MySQL (`getCause().getMessage()`).

**3. Laragon di-Stop, lalu klik tombol Cari.**
Aplikasi tidak berhenti. Muncul dialog "Tidak Dapat Diproses" berisi "Data buku gagal
dibaca." dan bagian "Detail:" yang memuat `Communications link failure`. Pesan pertama
berasal dari method `query()` di `BukuDaoJdbc`, sedangkan detailnya dari `SQLException`
milik driver. Setelah MySQL dijalankan lagi, tombol Cari kembali berfungsi.

**4. `UPDATE buku SET judul = 'Pro Git Edisi 2' WHERE kode = 'GIT-001'` di HeidiSQL, lalu
klik Cari.**
Tabel langsung menampilkan judul baru karena aplikasi tidak menyimpan salinan data. Setiap
klik Cari memanggil `muatData()`, lalu DAO menjalankan `SELECT` baru ke MySQL. HeidiSQL dan
aplikasi membaca database yang sama, sehingga perubahan di satu tempat langsung terlihat di
tempat lain. Judul dikembalikan lagi menjadi `Pro Git` setelah percobaan.

**5. `new BukuDaoJdbc()` diganti kembali menjadi `BukuDaoMemori.denganContoh()`.**
Ya, aplikasi tetap berjalan walaupun MySQL mati. `BukuDaoMemori` tidak pernah memanggil
`Database.buka()`, jadi tidak ada koneksi yang dibutuhkan. Yang tampil hanya lima buku contoh
(bukan delapan dari MySQL), dan perubahan hilang saat aplikasi ditutup. Percobaan ini
menunjukkan manfaat interface `BukuDao`: view dan controller tidak peduli data disimpan di
mana.

## Deklarasi penggunaan AI


Saya menggunakan Claude (Anthropic) untuk menjelaskan isi Modul 12, dan menyusun draf jawaban eksperimen.
Kode saya jalankan sendiri di komputer saya, dan jawaban eksperimen saya cocokkan dengan hasil
yang muncul di layar.
