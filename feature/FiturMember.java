package feature;

import bst.BSTMember;
import mll.MLLKelas;
import model.Kelas;
import model.Member;
import queue.PriorityQueue;

import java.util.Objects;

public class FiturMember {
    public static final int BATAS_KELAS_REGULER = 2;

    public enum HasilPendaftaran {
        BERHASIL_DAFTAR,
        MASUK_ANTREAN,
        GAGAL
    }

    private final BSTMember bstMember;
    private final MLLKelas mllKelas;
    private final PriorityQueue antrean;

    public FiturMember(BSTMember bstMember, MLLKelas mllKelas, PriorityQueue antrean) {
        this.bstMember = Objects.requireNonNull(bstMember, "BSTMember tidak boleh null");
        this.mllKelas = Objects.requireNonNull(mllKelas, "MLLKelas tidak boleh null");
        this.antrean = Objects.requireNonNull(antrean, "PriorityQueue tidak boleh null");
    }

    /**
     * Mendaftarkan member ke suatu kelas pada MLL Bentuk II (1-N: ParentKelas -> List ChildPeserta).
     * Urutan validasi:
     * 1. Input dan keberadaan member di BSTMember
     * 2. Status aktif member
     * 3. Validitas jenis paket member (Reguler, Premium, VIP)
     * 4. Keberadaan kelas di MLLKelas dan validitas kapasitas
     * 5. Validasi akses paket member terhadap paket minimum kelas
     * 6. Pencegahan duplikasi pendaftaran di kelas yang sama
     * 7. Batas maksimal 2 kelas untuk member Reguler
     * 8. Pengecekan kapasitas; jika penuh, member dimasukkan ke PriorityQueue global
     */
    public HasilPendaftaran daftarMemberKeKelas(String nomorMember, String kodeKelas) {
        if (nomorMember == null || nomorMember.trim().isEmpty()) {
            System.out.println("Gagal: Nomor member tidak boleh kosong.");
            return HasilPendaftaran.GAGAL;
        }
        if (kodeKelas == null || kodeKelas.trim().isEmpty()) {
            System.out.println("Gagal: Kode kelas tidak boleh kosong.");
            return HasilPendaftaran.GAGAL;
        }

        String idMember = nomorMember.trim();
        String idKelas = kodeKelas.trim();

        Member member = bstMember.search(idMember);
        if (member == null) {
            System.out.println("Gagal: Member dengan nomor " + idMember + " tidak ditemukan.");
            return HasilPendaftaran.GAGAL;
        }

        if (!member.isStatusAktif()) {
            System.out.println("Gagal: Member " + member.getNama() + " (" + idMember + ") sudah nonaktif.");
            return HasilPendaftaran.GAGAL;
        }

        if (!Member.isPaketValid(member.getJenisPaket())) {
            System.out.println("Gagal: Jenis paket '" + member.getJenisPaket()
                    + "' tidak valid. Paket yang diizinkan: Reguler, Premium, VIP.");
            return HasilPendaftaran.GAGAL;
        }

        Kelas kelas = mllKelas.cariKelas(idKelas);
        if (kelas == null) {
            System.out.println("Gagal: Kelas dengan kode " + idKelas + " tidak ditemukan.");
            return HasilPendaftaran.GAGAL;
        }

        if (kelas.getKapasitas() < 0) {
            System.out.println("Gagal: Kapasitas kelas " + idKelas + " tidak valid.");
            return HasilPendaftaran.GAGAL;
        }

        if (!Member.isPaketValid(kelas.getPaketMinimum())) {
            System.out.println("Gagal: Paket minimum kelas '" + kelas.getPaketMinimum() + "' tidak valid.");
            return HasilPendaftaran.GAGAL;
        }

        if (!kelas.bisaDiaksesOleh(member.getJenisPaket())) {
            System.out.println("Gagal: Member paket " + member.getJenisPaket()
                    + " tidak dapat mengakses kelas " + kelas.getNamaKelas()
                    + " (" + idKelas + "). Minimal paket: " + kelas.getPaketMinimum() + ".");
            return HasilPendaftaran.GAGAL;
        }

        if (mllKelas.isMemberTerdaftarDiKelas(idKelas, idMember)) {
            System.out.println("Gagal: Member " + member.getNama() + " sudah terdaftar di kelas "
                    + kelas.getNamaKelas() + " (" + idKelas + ").");
            return HasilPendaftaran.GAGAL;
        }

        if (Member.PAKET_REGULER.equalsIgnoreCase(member.getJenisPaket())) {
            int jumlahKelasDiikuti = mllKelas.hitungKelasDiikuti(idMember);
            if (jumlahKelasDiikuti >= BATAS_KELAS_REGULER) {
                System.out.println("Gagal: Member Reguler " + member.getNama()
                        + " sudah mencapai batas maksimal " + BATAS_KELAS_REGULER + " kelas.");
                return HasilPendaftaran.GAGAL;
            }
        }

        int jumlahPeserta = mllKelas.hitungPesertaKelas(idKelas);
        if (jumlahPeserta >= kelas.getKapasitas()) {
            if (antrean.contains(idMember, idKelas)) {
                System.out.println("Gagal: Kelas " + kelas.getNamaKelas()
                        + " penuh dan member " + member.getNama() + " sudah berada dalam antrean kelas ini.");
                return HasilPendaftaran.GAGAL;
            }
            antrean.enqueue(member, kelas);
            System.out.println("Info: Kelas " + kelas.getNamaKelas() + " (" + idKelas
                    + ") penuh (" + jumlahPeserta + "/" + kelas.getKapasitas() + "). Member "
                    + member.getNama() + " [" + member.getJenisPaket() + "] dimasukkan ke antrean prioritas.");
            return HasilPendaftaran.MASUK_ANTREAN;
        }

        boolean berhasil = mllKelas.tambahPeserta(idKelas, member);
        if (!berhasil) {
            System.out.println("Gagal: Tidak dapat menambahkan member " + member.getNama()
                    + " ke kelas " + kelas.getNamaKelas() + ".");
            return HasilPendaftaran.GAGAL;
        }

        System.out.println("Berhasil: Member " + member.getNama() + " (" + idMember
                + ") terdaftar ke kelas " + kelas.getNamaKelas() + " (" + idKelas + ") ["
                + (jumlahPeserta + 1) + "/" + kelas.getKapasitas() + "].");
        if (Member.PAKET_REGULER.equalsIgnoreCase(member.getJenisPaket())) {
            int totalSekarang = mllKelas.hitungKelasDiikuti(idMember);
            System.out.println("Info kuota Reguler: " + totalSekarang + "/" + BATAS_KELAS_REGULER + " kelas.");
        }
        return HasilPendaftaran.BERHASIL_DAFTAR;
    }

    /**
     * Menonaktifkan member pada BSTMember dan menghapus seluruh relasi keikutsertaannya
     * di semua ParentKelas pada MLLKelas (Bentuk II) serta dari antrean global PriorityQueue.
     */
    public boolean nonaktifkanMember(String nomorMember) {
        if (nomorMember == null || nomorMember.trim().isEmpty()) {
            System.out.println("Gagal: Nomor member tidak boleh kosong.");
            return false;
        }

        String idMember = nomorMember.trim();
        Member member = bstMember.search(idMember);
        if (member == null) {
            System.out.println("Gagal: Member dengan nomor " + idMember + " tidak ditemukan.");
            return false;
        }

        if (!member.isStatusAktif()) {
            System.out.println("Info: Member " + member.getNama() + " (" + idMember + ") sudah nonaktif.");
            return false;
        }

        boolean nonaktifBerhasil = bstMember.nonaktifkanMember(idMember);
        if (!nonaktifBerhasil) {
            System.out.println("Gagal: Tidak dapat menonaktifkan member " + idMember + " di BSTMember.");
            return false;
        }

        int relasiDihapus = mllKelas.hapusMemberDariSemuaKelas(idMember);
        int antreanDihapus = antrean.hapusMember(idMember);

        System.out.println("Berhasil: Member " + member.getNama() + " (" + idMember + ") dinonaktifkan.");
        System.out.println("Relasi kelas yang dihapus dari MLLKelas: " + relasiDihapus);
        System.out.println("Entri antrean yang dihapus dari PriorityQueue: " + antreanDihapus);
        return true;
    }
}
