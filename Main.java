import bst.BSTMember;
import feature.FiturKelas;
import feature.FiturMember;
import mll.MLLKelas;
import model.Kelas;
import model.Member;
import queue.PriorityQueue;

import java.util.Scanner;

public class Main {
    private static final BSTMember bstMember = new BSTMember();
    private static final MLLKelas mllKelas = new MLLKelas();
    private static final PriorityQueue antrean = new PriorityQueue();
    private static final FiturMember fiturMember = new FiturMember(bstMember, mllKelas, antrean);
    private static final FiturKelas fiturKelas = new FiturKelas(bstMember, mllKelas, antrean);

    public static void main(String[] args) {
        inisialisasiDataAwal();

        Scanner scanner = new Scanner(System.in);
        boolean berjalan = true;

        System.out.println();
        System.out.println("====================================================");
        System.out.println("      SELAMAT DATANG DI SISTEM GYM NGAWI");
        System.out.println("====================================================");
        System.out.println("Data awal berhasil dimuat (" + bstMember.jumlahNode() + " member, antrean aktif: "
                + antrean.size() + ").");

        while (berjalan) {
            tampilkanMenu();
            Integer pilihan = bacaInt(scanner, "Pilih menu (0-17): ");
            if (pilihan == null) {
                break;
            }

            System.out.println();
            switch (pilihan) {
                case 1:
                    menuTambahMember(scanner);
                    break;
                case 2:
                    menuCariMember(scanner);
                    break;
                case 3:
                    menuTampilkanMember(scanner);
                    break;
                case 4:
                    menuStatistikBST();
                    break;
                case 5:
                    menuNonaktifkanMember(scanner);
                    break;
                case 6:
                    menuHapusMember(scanner);
                    break;
                case 7:
                    menuTambahKelas(scanner);
                    break;
                case 8:
                    menuHapusKelas(scanner);
                    break;
                case 9:
                    mllKelas.tampilkanSemua();
                    break;
                case 10:
                    menuDaftarMemberKeKelas(scanner);
                    break;
                case 11:
                    menuKeluarkanPeserta(scanner);
                    break;
                case 12:
                    menuJadwalMember(scanner);
                    break;
                case 13:
                    fiturKelas.tampilkanAntreanSemuaKelas();
                    break;
                case 14:
                    menuAntreanKelasTertentu(scanner);
                    break;
                case 15:
                    System.out.println("=== Antrean Prioritas Global ===");
                    antrean.tampilkanAntrean();
                    break;
                case 16:
                    menuProsesKursiKosong(scanner);
                    break;
                case 17:
                    fiturKelas.tampilkanInstrukturTerbanyak();
                    break;
                case 0:
                    berjalan = false;
                    System.out.println("Terima kasih telah menggunakan Sistem GYM Ngawi.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid. Masukkan angka 0 sampai 17.");
                    break;
            }
        }

        scanner.close();
    }

    private static void tampilkanMenu() {
        System.out.println();
        System.out.println("----------------------------------------------------");
        System.out.println("                 MENU GYM NGAWI");
        System.out.println("----------------------------------------------------");
        System.out.println("[Manajemen Member - BST]");
        System.out.println(" 1. Tambah Member Baru");
        System.out.println(" 2. Cari Member");
        System.out.println(" 3. Tampilkan Semua Member (In/Pre/Post-Order)");
        System.out.println(" 4. Statistik BST (Min, Max, Tinggi, Jumlah Node)");
        System.out.println(" 5. Nonaktifkan Member");
        System.out.println(" 6. Hapus Member dari BST");
        System.out.println("[Manajemen Kelas & Peserta - MLL]");
        System.out.println(" 7. Tambah Kelas Baru");
        System.out.println(" 8. Hapus Kelas");
        System.out.println(" 9. Tampilkan Semua Kelas & Peserta");
        System.out.println("10. Daftarkan Member ke Kelas");
        System.out.println("11. Keluarkan Peserta dari Kelas (Auto-Isi Antrean)");
        System.out.println("12. Tampilkan Jadwal Mingguan Member");
        System.out.println("[Antrean Prioritas & Fitur Instruktur]");
        System.out.println("13. Tampilkan Daftar Antrean Tunggu Setiap Kelas");
        System.out.println("14. Tampilkan Daftar Antrean Kelas Tertentu");
        System.out.println("15. Tampilkan Antrean Global");
        System.out.println("16. Proses Kursi Kosong dari Antrean");
        System.out.println("17. Tampilkan Instruktur dengan Peserta Terbanyak");
        System.out.println(" 0. Keluar");
        System.out.println("----------------------------------------------------");
    }

    private static void inisialisasiDataAwal() {
        // Data awal member
        bstMember.insert(new Member("M005", "Andi Pratama", Member.PAKET_REGULER, "2027-06-30"));
        bstMember.insert(new Member("M002", "Budi Santoso", Member.PAKET_PREMIUM, "2027-08-15"));
        bstMember.insert(new Member("M008", "Citra Dewi", Member.PAKET_VIP, "2027-12-31"));
        bstMember.insert(new Member("M001", "Dina Rahma", Member.PAKET_REGULER, "2027-05-20"));
        bstMember.insert(new Member("M004", "Eko Saputra", Member.PAKET_PREMIUM, "2027-09-10"));
        bstMember.insert(new Member("M007", "Fajar Nugroho", Member.PAKET_VIP, "2027-11-01"));
        bstMember.insert(new Member("M003", "Gita Lestari", Member.PAKET_REGULER, "2027-04-30"));
        bstMember.insert(new Member("M006", "Hendra Wijaya", Member.PAKET_VIP, "2027-10-15"));

        // Data awal kelas (kapasitas kecil agar simulasi antrean prioritas mudah diamati)
        mllKelas.insertLastParent(new Kelas("K01", "Yoga Pagi", "Coach Rina", "Senin", 2, Member.PAKET_REGULER));
        mllKelas.insertLastParent(new Kelas("K02", "HIIT Kardio", "Coach Bima", "Selasa", 2, Member.PAKET_PREMIUM));
        mllKelas.insertLastParent(new Kelas("K03", "Angkat Beban", "Coach Bima", "Rabu", 2, Member.PAKET_REGULER));
        mllKelas.insertLastParent(new Kelas("K04", "Pilates VIP", "Coach Rina", "Kamis", 1, Member.PAKET_VIP));
        mllKelas.insertLastParent(new Kelas("K05", "Zumba Sore", "Coach Siska", "Jumat", 3, Member.PAKET_REGULER));

        // Simulasi pendaftaran awal (sebagian penuh agar antrean prioritas terbentuk)
        System.out.println("=== Memuat Simulasi Data Awal ===");
        fiturMember.daftarMemberKeKelas("M005", "K01"); // Reguler masuk K01 (1/2)
        fiturMember.daftarMemberKeKelas("M001", "K01"); // Reguler masuk K01 (2/2) -> penuh
        fiturMember.daftarMemberKeKelas("M003", "K01"); // Reguler -> antrean K01 (#1)
        fiturMember.daftarMemberKeKelas("M002", "K01"); // Premium -> antrean K01 (#2)
        fiturMember.daftarMemberKeKelas("M008", "K01"); // VIP -> antrean K01 (#3, teratas!)
        fiturMember.daftarMemberKeKelas("M007", "K01"); // VIP -> antrean K01 (#4, di bawah M008)

        fiturMember.daftarMemberKeKelas("M002", "K02"); // Premium masuk K02 (1/2)
        fiturMember.daftarMemberKeKelas("M004", "K02"); // Premium masuk K02 (2/2) -> penuh
        fiturMember.daftarMemberKeKelas("M006", "K02"); // VIP -> antrean K02

        fiturMember.daftarMemberKeKelas("M004", "K03"); // Premium masuk K03 (1/2)
        fiturMember.daftarMemberKeKelas("M005", "K03"); // Reguler masuk K03 (2/2) -> penuh

        fiturMember.daftarMemberKeKelas("M008", "K04"); // VIP masuk K04 (1/1) -> penuh
        fiturMember.daftarMemberKeKelas("M007", "K04"); // VIP -> antrean K04

        fiturMember.daftarMemberKeKelas("M003", "K05"); // Reguler masuk K05 (1/3)
    }

    private static void menuTambahMember(Scanner scanner) {
        System.out.println("=== Tambah Member Baru ===");
        String nomor = bacaString(scanner, "Nomor Member (mis. M009): ");
        if (nomor == null || nomor.isEmpty()) {
            System.out.println("Gagal: Nomor member tidak boleh kosong.");
            return;
        }
        String nama = bacaString(scanner, "Nama Lengkap: ");
        if (nama == null || nama.isEmpty()) {
            System.out.println("Gagal: Nama member tidak boleh kosong.");
            return;
        }
        String paket = bacaString(scanner, "Jenis Paket (Reguler/Premium/VIP): ");
        if (paket == null || !Member.isPaketValid(paket)) {
            System.out.println("Gagal: Jenis paket tidak valid. Gunakan Reguler, Premium, atau VIP.");
            return;
        }
        String masaAktif = bacaString(scanner, "Masa Aktif (mis. 2027-12-31): ");
        if (masaAktif == null || masaAktif.isEmpty()) {
            System.out.println("Gagal: Masa aktif tidak boleh kosong.");
            return;
        }

        Member memberBaru = new Member(nomor, nama, paket, masaAktif);
        if (bstMember.insert(memberBaru)) {
            System.out.println("Berhasil: Member " + memberBaru.getNama() + " (" + memberBaru.getNomorMember()
                    + ") [" + memberBaru.getJenisPaket() + "] ditambahkan ke BST.");
        } else {
            System.out.println("Gagal: Nomor member " + nomor + " sudah terdaftar.");
        }
    }

    private static void menuCariMember(Scanner scanner) {
        String nomor = bacaString(scanner, "Masukkan Nomor Member: ");
        if (nomor == null || nomor.isEmpty()) {
            System.out.println("Gagal: Nomor member tidak boleh kosong.");
            return;
        }
        Member hasil = bstMember.search(nomor);
        if (hasil == null) {
            System.out.println("Member dengan nomor " + nomor + " tidak ditemukan.");
            return;
        }
        System.out.println("Ditemukan: " + hasil);
        System.out.println("Jumlah kelas diikuti: " + mllKelas.hitungKelasDiikuti(nomor));
    }

    private static void menuTampilkanMember(Scanner scanner) {
        System.out.println("Pilih metode traversal BST:");
        System.out.println("1. In-Order");
        System.out.println("2. Pre-Order");
        System.out.println("3. Post-Order");
        Integer metode = bacaInt(scanner, "Pilihan (1-3): ");
        if (metode == null) {
            return;
        }

        System.out.println();
        switch (metode) {
            case 1:
                System.out.println("=== Daftar Member (In-Order) ===");
                bstMember.inOrder();
                break;
            case 2:
                System.out.println("=== Daftar Member (Pre-Order) ===");
                bstMember.preOrder();
                break;
            case 3:
                System.out.println("=== Daftar Member (Post-Order) ===");
                bstMember.postOrder();
                break;
            default:
                System.out.println("Pilihan traversal tidak valid.");
                break;
        }
    }

    private static void menuStatistikBST() {
        System.out.println("=== Statistik BST Member ===");
        System.out.println("Jumlah Node : " + bstMember.jumlahNode());
        System.out.println("Tinggi Pohon: " + bstMember.tinggi());
        Member min = bstMember.cariMin();
        Member max = bstMember.cariMax();
        System.out.println("Member Min  : " + (min != null ? min.getNomorMember() + " - " + min.getNama() : "-"));
        System.out.println("Member Max  : " + (max != null ? max.getNomorMember() + " - " + max.getNama() : "-"));
    }

    private static void menuNonaktifkanMember(Scanner scanner) {
        String nomor = bacaString(scanner, "Masukkan Nomor Member yang akan dinonaktifkan: ");
        if (nomor == null) {
            return;
        }
        if (fiturMember.nonaktifkanMember(nomor)) {
            int dipindahkan = antrean.isiSemuaKursiKosongSemuaKelas(mllKelas, bstMember);
            if (dipindahkan > 0) {
                System.out.println("Total member promosi dari antrean akibat kursi kosong: " + dipindahkan);
            }
        }
    }

    private static void menuHapusMember(Scanner scanner) {
        String nomor = bacaString(scanner, "Masukkan Nomor Member yang akan dihapus: ");
        if (nomor == null || nomor.isEmpty()) {
            System.out.println("Gagal: Nomor member tidak boleh kosong.");
            return;
        }
        if (!bstMember.hapus(nomor)) {
            System.out.println("Gagal: Member " + nomor + " tidak ditemukan di BST.");
            return;
        }
        int relasiDihapus = mllKelas.hapusMemberDariSemuaKelas(nomor);
        int antreanDihapus = antrean.hapusMember(nomor);
        System.out.println("Berhasil: Member " + nomor + " dihapus dari BST.");
        System.out.println("Relasi kelas dihapus: " + relasiDihapus + " | Entri antrean dihapus: " + antreanDihapus);

        int dipindahkan = antrean.isiSemuaKursiKosongSemuaKelas(mllKelas, bstMember);
        if (dipindahkan > 0) {
            System.out.println("Total member promosi dari antrean akibat kursi kosong: " + dipindahkan);
        }
    }

    private static void menuTambahKelas(Scanner scanner) {
        System.out.println("=== Tambah Kelas Baru ===");
        String kode = bacaString(scanner, "Kode Kelas (mis. K06): ");
        if (kode == null) {
            return;
        }
        String nama = bacaString(scanner, "Nama Kelas: ");
        if (nama == null) {
            return;
        }
        String instruktur = bacaString(scanner, "Nama Instruktur: ");
        if (instruktur == null) {
            return;
        }
        String hari = bacaString(scanner, "Hari (Senin-Minggu): ");
        if (hari == null) {
            return;
        }
        Integer kapasitas = bacaInt(scanner, "Kapasitas Kelas: ");
        if (kapasitas == null) {
            return;
        }
        String paketMin = bacaString(scanner, "Paket Minimum (Reguler/Premium/VIP): ");
        if (paketMin == null) {
            return;
        }

        Kelas kelasBaru = new Kelas(kode, nama, instruktur, hari, kapasitas, paketMin);
        fiturKelas.tambahKelas(kelasBaru);
    }

    private static void menuHapusKelas(Scanner scanner) {
        String kode = bacaString(scanner, "Masukkan Kode Kelas yang akan dihapus: ");
        if (kode == null) {
            return;
        }
        fiturKelas.hapusKelas(kode);
    }

    private static void menuDaftarMemberKeKelas(Scanner scanner) {
        String nomor = bacaString(scanner, "Nomor Member: ");
        if (nomor == null) {
            return;
        }
        String kode = bacaString(scanner, "Kode Kelas: ");
        if (kode == null) {
            return;
        }
        fiturMember.daftarMemberKeKelas(nomor, kode);
    }

    private static void menuKeluarkanPeserta(Scanner scanner) {
        String nomor = bacaString(scanner, "Nomor Member yang dikeluarkan: ");
        if (nomor == null) {
            return;
        }
        String kode = bacaString(scanner, "Kode Kelas: ");
        if (kode == null) {
            return;
        }
        fiturKelas.keluarkanPesertaDanIsiKursi(nomor, kode);
    }

    private static void menuJadwalMember(Scanner scanner) {
        String nomor = bacaString(scanner, "Nomor Member: ");
        if (nomor == null || nomor.isEmpty()) {
            System.out.println("Gagal: Nomor member tidak boleh kosong.");
            return;
        }
        String hari = bacaString(scanner, "Filter Hari (kosongkan untuk semua hari): ");
        if (hari == null || hari.isEmpty()) {
            mllKelas.tampilkanJadwalMemberPerHari(nomor);
        } else {
            mllKelas.tampilkanJadwalMemberPerHari(nomor, hari);
        }
    }

    private static void menuAntreanKelasTertentu(Scanner scanner) {
        String kode = bacaString(scanner, "Masukkan Kode Kelas: ");
        if (kode == null) {
            return;
        }
        fiturKelas.tampilkanAntreanKelas(kode);
    }

    private static void menuProsesKursiKosong(Scanner scanner) {
        System.out.println("1. Proses kursi kosong untuk satu kelas");
        System.out.println("2. Proses kursi kosong untuk semua kelas");
        Integer opsi = bacaInt(scanner, "Pilihan (1-2): ");
        if (opsi == null) {
            return;
        }
        if (opsi == 1) {
            String kode = bacaString(scanner, "Masukkan Kode Kelas: ");
            if (kode != null) {
                fiturKelas.prosesKursiKosongKelas(kode);
            }
        } else if (opsi == 2) {
            fiturKelas.prosesSemuaKursiKosong();
        } else {
            System.out.println("Pilihan tidak valid.");
        }
    }

    private static String bacaString(Scanner scanner, String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextLine()) {
            return null;
        }
        return scanner.nextLine().trim();
    }

    private static Integer bacaInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (!scanner.hasNextLine()) {
                return null;
            }
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka bulat. Silakan coba lagi.");
            }
        }
    }
}
