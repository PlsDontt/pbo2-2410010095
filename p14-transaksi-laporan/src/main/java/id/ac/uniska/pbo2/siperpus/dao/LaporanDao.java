package id.ac.uniska.pbo2.siperpus.dao;

import id.ac.uniska.pbo2.siperpus.model.BarisLaporan;
import id.ac.uniska.pbo2.siperpus.model.RekapBuku;
import id.ac.uniska.pbo2.siperpus.model.StatusPeminjaman;
import java.time.LocalDate;
import java.util.List;

/** Kontrak query laporan. Hanya membaca data, tidak pernah mengubahnya. */
public interface LaporanDao {

    /** Peminjaman yang bukunya belum dikembalikan, urut dari jatuh tempo terdekat. */
    List<BarisLaporan> peminjamanAktif();

    /** Peminjaman dengan tanggal pinjam dalam rentang dan status tertentu. */
    List<BarisLaporan> peminjaman(LocalDate dari, LocalDate sampai,
            StatusPeminjaman status, LocalDate acuan);

    /** Jumlah peminjaman dan total denda setiap buku dalam rentang tanggal. */
    List<RekapBuku> rekapBuku(LocalDate dari, LocalDate sampai);
}
