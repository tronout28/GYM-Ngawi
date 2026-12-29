package feature;

import bst.BSTMember;
import mll.MLLKelas;
import mll.ParentKelas;
import model.Kelas;
import model.Member;
import queue.NodeQueue;
import queue.PriorityQueue;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Objects;

/**
 * Fitur pelaporan dan pengelolaan kelas:
 * - Menampilkan instruktur dengan total peserta terbanyak
 * - Menampilkan daftar antrean tunggu untuk setiap kelas
 * - Helper pengelolaan kelas, pelepasan peserta, dan pengisian kursi kosong dari antrean
 */
public class FiturKelas {
    private static class RekapInstruktur {
        private final String namaTampil;
        private int totalPeserta;
        private int jumlahKelas;

        private RekapInstruktur(String namaTampil) {
            this.namaTampil = namaTampil;
            this.totalPeserta = 0;
            this.jumlahKelas = 0;
        }
    }

    private final BSTMember bstMember;
    private final MLLKelas mllKelas;
    private final PriorityQueue antrean;

    public FiturKelas(BSTMember bstMember, MLLKelas mllKelas, PriorityQueue antrean) {
        this.bstMember = Objects.requireNonNull(bstMember, "BSTMember tidak boleh null");
        this.mllKelas = Objects.requireNonNull(mllKelas, "MLLKelas tidak boleh null");
        this.antrean = Objects.requireNonNull(antrean, "PriorityQueue tidak boleh null");
    }

    /**
     * Menampilkan instruktur dengan total peserta terbanyak dari seluruh kelas pada MLLKelas.
     * Mendukung kondisi seri (lebih dari satu instruktur dengan total peserta tertinggi yang sama).
     */
    public void tampilkanInstrukturTerbanyak() {
        System.out.println("=== Instruktur dengan Total Peserta Terbanyak ===");
        if (mllKelas.isEmpty()) {
            System.out.println("Belum ada kelas yang terdaftar.");
            return;
        }

        Map<String, RekapInstruktur> rekapMap = new LinkedHashMap<>();
        ParentKelas curr = mllKelas.getFirstParent();
        while (curr != null) {
            Kelas kelas = curr.getKelas();
            if (kelas != null && kelas.getInstruktur() != null) {
                String namaInstruktur = kelas.getInstruktur().trim();
                if (!namaInstruktur.isEmpty()) {
                    String kunci = namaInstruktur.toLowerCase();
                    RekapInstruktur rekap = rekapMap.get(kunci);
                    if (rekap == null) {
                        rekap = new RekapInstruktur(namaInstruktur);
                        rekapMap.put(kunci, rekap);
                    }
                    rekap.jumlahKelas++;
                    rekap.totalPeserta += mllKelas.hitungPesertaKelas(kelas.getKodeKelas());
                }
            }
            curr = curr.getNext();
        }

        if (rekapMap.isEmpty()) {
            System.out.println("Belum ada data instruktur yang terdaftar.");
            return;
        }

        int maxPeserta = -1;
        for (RekapInstruktur rekap : rekapMap.values()) {
            if (rekap.totalPeserta > maxPeserta) {
                maxPeserta = rekap.totalPeserta;
            }
        }

        System.out.println("Rekap semua instruktur:");
        for (RekapInstruktur rekap : rekapMap.values()) {
            System.out.println("- " + rekap.namaTampil
                    + " | Jumlah Kelas: " + rekap.jumlahKelas
                    + " | Total Peserta: " + rekap.totalPeserta);
        }

        System.out.println();
        if (maxPeserta == 0) {
            System.out.println("Info: Seluruh instruktur saat ini belum memiliki peserta (total peserta: 0).");
            return;
        }

        System.out.println("Instruktur dengan total peserta terbanyak (" + maxPeserta + " peserta):");
        for (RekapInstruktur rekap : rekapMap.values()) {
            if (rekap.totalPeserta == maxPeserta) {
                System.out.println("* " + rekap.namaTampil
                        + " (" + rekap.totalPeserta + " peserta dari " + rekap.jumlahKelas + " kelas)");
            }
        }
    }

    /**
     * Menampilkan daftar antrean tunggu untuk setiap kelas sesuai urutan prioritas
     * (VIP > Premium > Reguler, lalu waktu daftar paling awal).
     */
    public void tampilkanAntreanSemuaKelas() {
        System.out.println("=== Daftar Antrean Tunggu Setiap Kelas ===");
        if (mllKelas.isEmpty()) {
            System.out.println("Belum ada kelas yang terdaftar.");
            if (!antrean.isEmpty()) {
                System.out.println("Entri antrean yang tersisa:");
                antrean.tampilkanAntrean();
            }
            return;
        }

        ParentKelas currParent = mllKelas.getFirstParent();
        int nomorKelas = 1;
        while (currParent != null) {
            Kelas kelas = currParent.getKelas();
            if (kelas != null) {
                int jumlahPeserta = mllKelas.hitungPesertaKelas(kelas.getKodeKelas());
                int jumlahMenunggu = antrean.hitungAntreanKelas(kelas.getKodeKelas());
                System.out.println(nomorKelas + ". [" + kelas.getKodeKelas() + "] " + kelas.getNamaKelas()
                        + " | Instruktur: " + kelas.getInstruktur()
                        + " | Hari: " + kelas.getHari()
                        + " | Paket Min: " + kelas.getPaketMinimum()
                        + " | Peserta: " + jumlahPeserta + "/" + kelas.getKapasitas()
                        + " | Menunggu: " + jumlahMenunggu);
                cetakDetailAntreanKelas(kelas.getKodeKelas());
                nomorKelas++;
            }
            currParent = currParent.getNext();
        }
    }

    /**
     * Menampilkan daftar antrean tunggu untuk satu kelas tertentu.
     */
    public void tampilkanAntreanKelas(String kodeKelas) {
        if (kodeKelas == null || kodeKelas.trim().isEmpty()) {
            System.out.println("Gagal: Kode kelas tidak boleh kosong.");
            return;
        }

        String idKelas = kodeKelas.trim();
        Kelas kelas = mllKelas.cariKelas(idKelas);
        if (kelas == null) {
            System.out.println("Gagal: Kelas dengan kode " + idKelas + " tidak ditemukan.");
            return;
        }

        int jumlahPeserta = mllKelas.hitungPesertaKelas(idKelas);
        int jumlahMenunggu = antrean.hitungAntreanKelas(idKelas);
        System.out.println("=== Antrean Tunggu Kelas [" + kelas.getKodeKelas() + "] " + kelas.getNamaKelas() + " ===");
        System.out.println("Instruktur: " + kelas.getInstruktur()
                + " | Hari: " + kelas.getHari()
                + " | Paket Min: " + kelas.getPaketMinimum()
                + " | Peserta: " + jumlahPeserta + "/" + kelas.getKapasitas()
                + " | Menunggu: " + jumlahMenunggu);
        cetakDetailAntreanKelas(idKelas);
    }

    /**
     * Menambahkan kelas baru ke MLLKelas dengan validasi dasar.
     */
    public boolean tambahKelas(Kelas kelas) {
        if (kelas == null) {
            System.out.println("Gagal: Data kelas tidak boleh kosong.");
            return false;
        }
        if (kelas.getKodeKelas() == null || kelas.getKodeKelas().trim().isEmpty()) {
            System.out.println("Gagal: Kode kelas tidak boleh kosong.");
            return false;
        }
        if (kelas.getNamaKelas() == null || kelas.getNamaKelas().trim().isEmpty()) {
            System.out.println("Gagal: Nama kelas tidak boleh kosong.");
            return false;
        }
        if (kelas.getInstruktur() == null || kelas.getInstruktur().trim().isEmpty()) {
            System.out.println("Gagal: Nama instruktur tidak boleh kosong.");
            return false;
        }
        if (kelas.getHari() == null || kelas.getHari().trim().isEmpty()) {
            System.out.println("Gagal: Hari kelas tidak boleh kosong.");
            return false;
        }
        if (kelas.getKapasitas() < 0) {
            System.out.println("Gagal: Kapasitas kelas tidak boleh negatif.");
            return false;
        }
        if (!Member.isPaketValid(kelas.getPaketMinimum())) {
            System.out.println("Gagal: Paket minimum kelas tidak valid (Reguler, Premium, atau VIP).");
            return false;
        }

        boolean berhasil = mllKelas.insertLastParent(kelas);
        if (!berhasil) {
            System.out.println("Gagal: Kode kelas " + kelas.getKodeKelas() + " sudah ada.");
            return false;
        }

        System.out.println("Berhasil: Kelas [" + kelas.getKodeKelas() + "] " + kelas.getNamaKelas() + " ditambahkan.");
        return true;
    }

    /**
     * Menghapus kelas dari MLLKelas sekaligus membersihkan entri antrean tunggu kelas tersebut.
     */
    public boolean hapusKelas(String kodeKelas) {
        if (kodeKelas == null || kodeKelas.trim().isEmpty()) {
            System.out.println("Gagal: Kode kelas tidak boleh kosong.");
            return false;
        }

        String idKelas = kodeKelas.trim();
        if (!mllKelas.hapusParent(idKelas)) {
            System.out.println("Gagal: Kelas dengan kode " + idKelas + " tidak ditemukan.");
            return false;
        }

        int antreanDihapus = antrean.hapusKelas(idKelas);
        System.out.println("Berhasil: Kelas " + idKelas + " dihapus. Entri antrean dibersihkan: " + antreanDihapus);
        return true;
    }

    /**
     * Mengeluarkan peserta dari suatu kelas lalu otomatis memproses kursi kosong
     * dari antrean prioritas jika ada member yang menunggu.
     */
    public boolean keluarkanPesertaDanIsiKursi(String nomorMember, String kodeKelas) {
        if (nomorMember == null || nomorMember.trim().isEmpty()) {
            System.out.println("Gagal: Nomor member tidak boleh kosong.");
            return false;
        }
        if (kodeKelas == null || kodeKelas.trim().isEmpty()) {
            System.out.println("Gagal: Kode kelas tidak boleh kosong.");
            return false;
        }

        String idMember = nomorMember.trim();
        String idKelas = kodeKelas.trim();

        Kelas kelas = mllKelas.cariKelas(idKelas);
        if (kelas == null) {
            System.out.println("Gagal: Kelas dengan kode " + idKelas + " tidak ditemukan.");
            return false;
        }

        if (!mllKelas.hapusRelasi(idKelas, idMember)) {
            System.out.println("Gagal: Member " + idMember + " tidak terdaftar di kelas " + idKelas + ".");
            return false;
        }

        int jumlahPeserta = mllKelas.hitungPesertaKelas(idKelas);
        System.out.println("Berhasil: Member " + idMember + " dikeluarkan dari kelas "
                + kelas.getNamaKelas() + " (" + idKelas + ") [" + jumlahPeserta + "/" + kelas.getKapasitas() + "].");

        int dipindahkan = antrean.isiSemuaKursiKosong(idKelas, mllKelas, bstMember);
        if (dipindahkan == 0) {
            System.out.println("Info: Tidak ada member dari antrean tunggu yang masuk ke kelas " + idKelas + ".");
        }
        return true;
    }

    /**
     * Memproses pengisian kursi kosong dari antrean tunggu untuk satu kelas tertentu.
     */
    public int prosesKursiKosongKelas(String kodeKelas) {
        if (kodeKelas == null || kodeKelas.trim().isEmpty()) {
            System.out.println("Gagal: Kode kelas tidak boleh kosong.");
            return 0;
        }
        String idKelas = kodeKelas.trim();
        Kelas kelas = mllKelas.cariKelas(idKelas);
        if (kelas == null) {
            System.out.println("Gagal: Kelas dengan kode " + idKelas + " tidak ditemukan.");
            return 0;
        }

        int dipindahkan = antrean.isiSemuaKursiKosong(idKelas, mllKelas, bstMember);
        if (dipindahkan == 0) {
            System.out.println("Info: Tidak ada kursi kosong yang terisi di kelas " + idKelas + ".");
        } else {
            System.out.println("Total member yang dipindahkan ke kelas " + idKelas + ": " + dipindahkan);
        }
        return dipindahkan;
    }

    /**
     * Memproses pengisian kursi kosong dari antrean tunggu untuk seluruh kelas.
     */
    public int prosesSemuaKursiKosong() {
        int dipindahkan = antrean.isiSemuaKursiKosongSemuaKelas(mllKelas, bstMember);
        if (dipindahkan == 0) {
            System.out.println("Info: Tidak ada kursi kosong yang terisi di semua kelas.");
        } else {
            System.out.println("Total member yang dipindahkan dari antrean: " + dipindahkan);
        }
        return dipindahkan;
    }

    private void cetakDetailAntreanKelas(String kodeKelas) {
        NodeQueue curr = antrean.getHead();
        int urutan = 1;
        while (curr != null) {
            if (curr.getKodeKelas().equalsIgnoreCase(kodeKelas.trim())) {
                Member member = bstMember.search(curr.getNomorMember());
                String namaMember = member != null ? member.getNama() : "(tidak ditemukan)";
                System.out.println("   " + urutan + ". " + curr.getNomorMember()
                        + " - " + namaMember
                        + " | Paket: " + curr.getJenisPaket()
                        + " | Waktu Daftar: #" + curr.getWaktuDaftar());
                urutan++;
            }
            curr = curr.getNext();
        }
        if (urutan == 1) {
            System.out.println("   -> (Tidak ada antrean tunggu)");
        }
    }
}
