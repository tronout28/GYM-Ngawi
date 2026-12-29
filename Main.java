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
        System.out.println("Data awal member dan kelas berhasil dimuat ke MLL.");

        while (berjalan) {
            tampilkanMenu();
            Integer pilihan = bacaInt(scanner, "Pilih menu (0-8): ");
            if (pilihan == null) {
                break;
            }

            System.out.println();
            switch (pilihan) {
                case 1:
                    menuTambahMember(scanner);
                    break;
                case 2:
                    menuCariAtauLihatMember(scanner);
                    break;
                case 3:
                    menuHapusAtauNonaktifkanMember(scanner);
                    break;
                case 4:
                    menuTambahKelas(scanner);
                    break;
                case 5:
                    menuHapusKelas(scanner);
                    break;
                case 6:
                    menuLihatKelasDanPeserta(scanner);
                    break;
                case 7:
                    menuDaftarMemberKeKelas(scanner);
                    break;
                case 8:
                    menuKeluarkanPeserta(scanner);
                    break;
                case 0:
                    berjalan = false;
                    System.out.println("Terima kasih telah menggunakan Sistem GYM Ngawi.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid. Masukkan angka 0 sampai 8.");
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
        System.out.println(" 1. Tambah Member");
        System.out.println(" 2. Cari / Lihat Member");
        System.out.println(" 3. Hapus / Nonaktifkan Member");
        System.out.println(" 4. Tambah Kelas");
        System.out.println(" 5. Hapus Kelas");
        System.out.println(" 6. Lihat Kelas & Peserta (termasuk jadwal member)");
        System.out.println(" 7. Daftarkan Member ke Kelas");
        System.out.println(" 8. Keluarkan Member dari Kelas");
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

        // Data awal kelas (ParentKelas pada MLL One-to-Many)
        mllKelas.insertLastParent(new Kelas("K01", "Yoga Pagi", "Coach Rina", "Senin", 2, Member.PAKET_REGULER));
        mllKelas.insertLastParent(new Kelas("K02", "HIIT Kardio", "Coach Bima", "Selasa", 2, Member.PAKET_PREMIUM));
        mllKelas.insertLastParent(new Kelas("K03", "Angkat Beban", "Coach Bima", "Rabu", 2, Member.PAKET_REGULER));
        mllKelas.insertLastParent(new Kelas("K04", "Pilates VIP", "Coach Rina", "Kamis", 1, Member.PAKET_VIP));
        mllKelas.insertLastParent(new Kelas("K05", "Zumba Sore", "Coach Siska", "Jumat", 3, Member.PAKET_REGULER));

        // Simulasi pendaftaran awal relasi Parent (Kelas) -> Child (Member)
        System.out.println("=== Memuat Simulasi Data Awal ===");
        fiturMember.daftarMemberKeKelas("M005", "K01");
        fiturMember.daftarMemberKeKelas("M001", "K01");
        fiturMember.daftarMemberKeKelas("M003", "K01");
        fiturMember.daftarMemberKeKelas("M002", "K01");
        fiturMember.daftarMemberKeKelas("M008", "K01");
        fiturMember.daftarMemberKeKelas("M007", "K01");

        fiturMember.daftarMemberKeKelas("M002", "K02");
        fiturMember.daftarMemberKeKelas("M004", "K02");
        fiturMember.daftarMemberKeKelas("M006", "K02");

        fiturMember.daftarMemberKeKelas("M004", "K03");
        fiturMember.daftarMemberKeKelas("M005", "K03");

        fiturMember.daftarMemberKeKelas("M008", "K04");
        fiturMember.daftarMemberKeKelas("M007", "K04");

        fiturMember.daftarMemberKeKelas("M003", "K05");
    }

    private static void menuTambahMember(Scanner scanner) {
        System.out.println("=== Tambah Member ===");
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
                    + ") [" + memberBaru.getJenisPaket() + "] ditambahkan.");
        } else {
            System.out.println("Gagal: Nomor member " + nomor + " sudah terdaftar.");
        }
    }

    private static void menuCariAtauLihatMember(Scanner scanner) {
        System.out.println("=== Cari / Lihat Member ===");
        System.out.println("1. Cari Member berdasarkan Nomor Member");
        System.out.println("2. Lihat Semua Member (In-Order)");
        Integer opsi = bacaInt(scanner, "Pilihan (1-2): ");
        if (opsi == null) {
            return;
        }

        System.out.println();
        if (opsi == 1) {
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
        } else if (opsi == 2) {
            System.out.println("=== Daftar Semua Member ===");
            bstMember.inOrder();
        } else {
            System.out.println("Pilihan tidak valid.");
        }
    }

    private static void menuHapusAtauNonaktifkanMember(Scanner scanner) {
        System.out.println("=== Hapus / Nonaktifkan Member ===");
        System.out.println("1. Nonaktifkan Member");
        System.out.println("2. Hapus Member Permanen");
        Integer opsi = bacaInt(scanner, "Pilihan (1-2): ");
        if (opsi == null) {
            return;
        }

        System.out.println();
        if (opsi == 1) {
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
        } else if (opsi == 2) {
            String nomor = bacaString(scanner, "Masukkan Nomor Member yang akan dihapus permanen: ");
            if (nomor == null || nomor.isEmpty()) {
                System.out.println("Gagal: Nomor member tidak boleh kosong.");
                return;
            }
            if (!bstMember.hapus(nomor)) {
                System.out.println("Gagal: Member " + nomor + " tidak ditemukan.");
                return;
            }
            int relasiDihapus = mllKelas.hapusMemberDariSemuaKelas(nomor);
            int antreanDihapus = antrean.hapusMember(nomor);
            System.out.println("Berhasil: Member " + nomor + " dihapus permanen.");
            System.out.println("Relasi kelas dihapus dari MLL: " + relasiDihapus
                    + " | Entri antrean dihapus: " + antreanDihapus);

            int dipindahkan = antrean.isiSemuaKursiKosongSemuaKelas(mllKelas, bstMember);
            if (dipindahkan > 0) {
                System.out.println("Total member promosi dari antrean akibat kursi kosong: " + dipindahkan);
            }
        } else {
            System.out.println("Pilihan tidak valid.");
        }
    }

    private static void menuTambahKelas(Scanner scanner) {
        System.out.println("=== Tambah Kelas ===");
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
        System.out.println("=== Hapus Kelas ===");
        String kode = bacaString(scanner, "Masukkan Kode Kelas yang akan dihapus: ");
        if (kode == null) {
            return;
        }
        fiturKelas.hapusKelas(kode);
    }

    private static void menuLihatKelasDanPeserta(Scanner scanner) {
        System.out.println("=== Lihat Kelas & Peserta ===");
        System.out.println("1. Tampilkan Semua Kelas & Peserta");
        System.out.println("2. Tampilkan Jadwal Kelas Member (Per Hari)");
        Integer opsi = bacaInt(scanner, "Pilihan (1-2): ");
        if (opsi == null) {
            return;
        }

        System.out.println();
        if (opsi == 1) {
            mllKelas.tampilkanSemua();
        } else if (opsi == 2) {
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
        } else {
            System.out.println("Pilihan tidak valid.");
        }
    }

    private static void menuDaftarMemberKeKelas(Scanner scanner) {
        System.out.println("=== Daftarkan Member ke Kelas ===");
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
        System.out.println("=== Keluarkan Member dari Kelas ===");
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
