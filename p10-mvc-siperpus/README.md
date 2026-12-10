<!-- TODO: hapus semua komentar TODO seperti ini sebelum commit -->

# P10 - Data Buku dengan Pola MVC dan DAO di Memori

Mata kuliah Pemrograman Berbasis Objek 2 (TIF1508), UNISKA Banjarmasin.

- Nama: M. Radu al-malikar
- NPM: 2410010095


## Jawaban Eksperimen Praktikum 6

**1. `BukuDaoMemori.denganContoh()` diganti `new BukuDaoMemori()` di `AplikasiBuku`.**
Jendela terbuka dengan tabel kosong, status bawah bertuliskan "Menampilkan 0 buku", dan tombol Ubah
serta Hapus nonaktif karena belum ada baris yang dipilih. Hanya `AplikasiBuku` yang diubah (satu
baris). `PanelBuku`, `JendelaBuku`, dan `BukuController` tidak perlu diubah karena hanya mengenal
interface `BukuDao`, bukan cara data diisi.

**2. Menambahkan buku berkode PBO-001.**
Muncul pesan "Kode PBO-001 sudah dipakai buku lain." Setelah pesan ditutup, dialog Tambah Buku
terbuka lagi dengan isian sebelumnya (kode, judul, penulis, tahun, dan stok) masih terisi. Penyebabnya,
`BukuController` menyimpan hasil dialog di variabel `isian` lalu mengirimkannya kembali sebagai
parameter `awal` saat memanggil `tampilkanDialog`, sehingga pengguna cukup memperbaiki kode.

**3. Memindahkan `dao.hapus` ke dalam `PanelBuku`.**
`PanelBuku` harus mengimpor `id.ac.uniska.pbo2.siperpus.dao.BukuDao` (dan `BukuDaoMemori` jika
membuat DAO sendiri). Ini melanggar pola MVC karena view menjadi tahu cara data disimpan dan
melewati controller, padahal view seharusnya hanya menampilkan data dan meneruskan aksi pengguna.
Akibatnya, jika penyimpanan diganti MySQL, `PanelBuku` ikut harus diubah, dan tampilan tidak dapat
dipakai ulang atau diuji tanpa DAO.

**4. Menambahkan `List<Buku> stokHabis();` pada `BukuDao`.**
`BukuDaoMemori` langsung gagal dikompilasi dengan pesan "BukuDaoMemori is not abstract and does not
override abstract method stokHabis() in BukuDao". Penyebabnya, kelas yang `implements` interface wajib
mengisi semua method interface. `BukuController`, `PanelBuku`, dan `AplikasiBuku` tetap dapat
dikompilasi karena hanya memanggil method yang sudah ada.

**5. Menambahkan tombol Cetak ke `tombolPanel` tanpa event.**
Yang perlu diubah adalah `BukuController`: menambahkan `view.getCetakButton().addActionListener(...)`
beserta method yang dijalankan. `PanelBuku` hanya perlu menyediakan getter `getCetakButton()`. Bukan
`PanelBuku` yang diberi event karena view hanya menyusun dan menampilkan komponen, sedangkan
menentukan apa yang terjadi saat pengguna menekan tombol adalah tugas controller.

## Deklarasi Penggunaan AI

Alat yang dipakai: Claude (Anthropic).

Keperluan:
- Menjelaskan langkah-langkah Modul 10 dan memandu pembuatan tampilan di GUI Builder.
- Menyediakan kode non-tampilan yang bersumber dari Modul 10 (`Buku`, `BukuDao`, `BukuDaoMemori`,
  `BukuTableModel`, `BukuController`, `AplikasiBuku`) beserta potongan kode untuk `PanelBuku`,
  `DialogBuku`, dan `JendelaBuku`, lalu memeriksa bahwa kode dapat dikompilasi dan dijalankan.
- Menyusun draf jawaban eksperimen Praktikum 6, yang kemudian saya cocokkan dengan hasil di layar saya.

Tampilan (`PanelBuku`, `DialogBuku`, `JendelaBuku`) saya susun sendiri di GUI Builder NetBeans.
