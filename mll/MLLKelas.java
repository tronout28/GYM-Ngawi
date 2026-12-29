package mll;

import model.Kelas;
import model.Member;

import java.util.ArrayList;
import java.util.List;

/**
 * Multi-Linked List (Bentuk II: 1-N) untuk mengelola relasi antara
 * ParentKelas (data kelas) dan ChildPeserta (nomorMember peserta kelas).
 */
public class MLLKelas {
    private static final String[] URUTAN_HARI = {
            "Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu", "Minggu"
    };

    private ParentKelas firstParent;

    public MLLKelas() {
        this.firstParent = null;
    }

    public ParentKelas getFirstParent() {
        return firstParent;
    }

    public boolean isEmpty() {
        return firstParent == null;
    }

    /**
     * Menyisipkan parent baru (Kelas) di akhir list parent.
     * Menolak jika kelas null, kodeKelas kosong, atau kodeKelas sudah ada.
     */
    public boolean insertLastParent(Kelas kelas) {
        if (kelas == null) {
            return false;
        }
        String kodeKelas = normalisasiId(kelas.getKodeKelas());
        if (kodeKelas.isEmpty() || findParent(kodeKelas) != null) {
            return false;
        }

        ParentKelas nodeBaru = new ParentKelas(kelas);
        if (firstParent == null) {
            firstParent = nodeBaru;
            return true;
        }

        ParentKelas curr = firstParent;
        while (curr.getNext() != null) {
            curr = curr.getNext();
        }
        curr.setNext(nodeBaru);
        return true;
    }

    /**
     * Menyisipkan child baru (nomorMember) di awal list child milik parent tertentu.
     * Menolak jika parent tidak ditemukan, nomorMember kosong, atau sudah terdaftar di kelas tersebut.
     */
    public boolean insertFirstChild(String kodeKelas, String nomorMember) {
        String idKelas = normalisasiId(kodeKelas);
        String idMember = normalisasiId(nomorMember);
        if (idKelas.isEmpty() || idMember.isEmpty()) {
            return false;
        }

        ParentKelas parent = findParent(idKelas);
        if (parent == null || findChild(parent, idMember) != null) {
            return false;
        }

        ChildPeserta childBaru = new ChildPeserta(idMember);
        childBaru.setNext(parent.getFirstChild());
        parent.setFirstChild(childBaru);
        return true;
    }

    /**
     * Alias integrasi untuk mendaftarkan objek Member ke kelas melalui insertFirstChild.
     */
    public boolean tambahPeserta(String kodeKelas, Member member) {
        if (member == null) {
            return false;
        }
        return insertFirstChild(kodeKelas, member.getNomorMember());
    }

    /**
     * Menghapus satu node parent berdasarkan kodeKelas beserta seluruh child-nya.
     */
    public boolean hapusParent(String kodeKelas) {
        String idKelas = normalisasiId(kodeKelas);
        if (idKelas.isEmpty() || firstParent == null) {
            return false;
        }

        ParentKelas prev = null;
        ParentKelas curr = firstParent;
        while (curr != null && (curr.getKelas() == null || !samaId(curr.getKelas().getKodeKelas(), idKelas))) {
            prev = curr;
            curr = curr.getNext();
        }

        if (curr == null) {
            return false;
        }

        hapusSemuaChildDariParent(curr);

        if (prev == null) {
            firstParent = curr.getNext();
        } else {
            prev.setNext(curr.getNext());
        }
        curr.setKelas(null);
        curr.setNext(null);
        return true;
    }

    /**
     * Menghapus seluruh kemunculan child (nomorMember) dari semua parent.
     * Mengembalikan true jika minimal satu relasi dihapus.
     */
    public boolean hapusChild(String nomorMember) {
        return hapusMemberDariSemuaKelas(nomorMember) > 0;
    }

    /**
     * Menghapus seluruh relasi keikutsertaan member di semua parent dan
     * mengembalikan jumlah relasi yang berhasil dihapus.
     */
    public int hapusMemberDariSemuaKelas(String nomorMember) {
        String idMember = normalisasiId(nomorMember);
        if (idMember.isEmpty()) {
            return 0;
        }

        int jumlahDihapus = 0;
        ParentKelas curr = firstParent;
        while (curr != null) {
            if (hapusChildDariParent(curr, idMember)) {
                jumlahDihapus++;
            }
            curr = curr.getNext();
        }
        return jumlahDihapus;
    }

    /**
     * Menghapus relasi tertentu antara parent (kodeKelas) dan child (nomorMember).
     */
    public boolean hapusRelasi(String kodeKelas, String nomorMember) {
        String idKelas = normalisasiId(kodeKelas);
        String idMember = normalisasiId(nomorMember);
        if (idKelas.isEmpty() || idMember.isEmpty()) {
            return false;
        }

        ParentKelas parent = findParent(idKelas);
        if (parent == null) {
            return false;
        }
        return hapusChildDariParent(parent, idMember);
    }

    /**
     * Mencari node ParentKelas berdasarkan kodeKelas.
     */
    public ParentKelas findParent(String kodeKelas) {
        String idKelas = normalisasiId(kodeKelas);
        if (idKelas.isEmpty()) {
            return null;
        }

        ParentKelas curr = firstParent;
        while (curr != null) {
            if (curr.getKelas() != null && samaId(curr.getKelas().getKodeKelas(), idKelas)) {
                return curr;
            }
            curr = curr.getNext();
        }
        return null;
    }

    /**
     * Mencari objek Kelas berdasarkan kodeKelas.
     */
    public Kelas cariKelas(String kodeKelas) {
        ParentKelas parent = findParent(kodeKelas);
        return parent != null ? parent.getKelas() : null;
    }

    /**
     * Mencari node ChildPeserta pada parent tertentu berdasarkan nomorMember.
     */
    public ChildPeserta findChild(ParentKelas parent, String nomorMember) {
        String idMember = normalisasiId(nomorMember);
        if (parent == null || idMember.isEmpty()) {
            return null;
        }

        ChildPeserta curr = parent.getFirstChild();
        while (curr != null) {
            if (samaId(curr.getNomorMember(), idMember)) {
                return curr;
            }
            curr = curr.getNext();
        }
        return null;
    }

    /**
     * Mencari node ChildPeserta berdasarkan kodeKelas dan nomorMember.
     */
    public ChildPeserta findChild(String kodeKelas, String nomorMember) {
        ParentKelas parent = findParent(kodeKelas);
        return findChild(parent, nomorMember);
    }

    /**
     * Mencari kemunculan pertama node ChildPeserta di seluruh parent berdasarkan nomorMember.
     */
    public ChildPeserta findChildGlobal(String nomorMember) {
        String idMember = normalisasiId(nomorMember);
        if (idMember.isEmpty()) {
            return null;
        }

        ParentKelas curr = firstParent;
        while (curr != null) {
            ChildPeserta ditemukan = findChild(curr, idMember);
            if (ditemukan != null) {
                return ditemukan;
            }
            curr = curr.getNext();
        }
        return null;
    }

    /**
     * Memeriksa apakah parent (kodeKelas) dan child (nomorMember) saling berelasi.
     */
    public boolean isBerelasi(String kodeKelas, String nomorMember) {
        return findChild(kodeKelas, nomorMember) != null;
    }

    /**
     * Alias integrasi untuk mengecek apakah member sudah terdaftar pada kelas tertentu.
     */
    public boolean isMemberTerdaftarDiKelas(String kodeKelas, String nomorMember) {
        return isBerelasi(kodeKelas, nomorMember);
    }

    /**
     * Menghitung jumlah child yang terdaftar pada satu parent (kodeKelas).
     */
    public int hitungJumlahChild(String kodeKelas) {
        ParentKelas parent = findParent(kodeKelas);
        return hitungChildPadaParent(parent);
    }

    /**
     * Alias integrasi untuk menghitung jumlah peserta pada kelas tertentu.
     */
    public int hitungPesertaKelas(String kodeKelas) {
        return hitungJumlahChild(kodeKelas);
    }

    /**
     * Menghitung jumlah parent (kelas) yang diikuti oleh satu child (nomorMember).
     */
    public int hitungJumlahParent(String nomorMember) {
        String idMember = normalisasiId(nomorMember);
        if (idMember.isEmpty()) {
            return 0;
        }

        int total = 0;
        ParentKelas curr = firstParent;
        while (curr != null) {
            if (findChild(curr, idMember) != null) {
                total++;
            }
            curr = curr.getNext();
        }
        return total;
    }

    /**
     * Alias integrasi untuk menghitung jumlah kelas yang diikuti oleh satu member.
     */
    public int hitungKelasDiikuti(String nomorMember) {
        return hitungJumlahParent(nomorMember);
    }

    /**
     * Menampilkan seluruh parent (Kelas) beserta daftar child (nomorMember) masing-masing.
     */
    public void tampilkanSemua() {
        if (firstParent == null) {
            System.out.println("Belum ada kelas yang terdaftar.");
            return;
        }

        ParentKelas currParent = firstParent;
        int nomor = 1;
        while (currParent != null) {
            Kelas kelas = currParent.getKelas();
            int jumlahPeserta = hitungChildPadaParent(currParent);
            System.out.println(nomor + ". [" + kelas.getKodeKelas() + "] " + kelas.getNamaKelas()
                    + " | Hari: " + kelas.getHari()
                    + " | Instruktur: " + kelas.getInstruktur()
                    + " | Paket Min: " + kelas.getPaketMinimum()
                    + " | Peserta: " + jumlahPeserta + "/" + kelas.getKapasitas());

            ChildPeserta currChild = currParent.getFirstChild();
            if (currChild == null) {
                System.out.println("   -> (Belum ada peserta)");
            } else {
                System.out.print("   -> Peserta: ");
                while (currChild != null) {
                    System.out.print(currChild.getNomorMember());
                    if (currChild.getNext() != null) {
                        System.out.print(", ");
                    }
                    currChild = currChild.getNext();
                }
                System.out.println();
            }

            currParent = currParent.getNext();
            nomor++;
        }
    }

    /**
     * Mengambil daftar kelas yang diikuti oleh seorang member pada hari tertentu.
     */
    public List<Kelas> getJadwalMemberPerHari(String nomorMember, String hari) {
        List<Kelas> hasil = new ArrayList<>();
        String idMember = normalisasiId(nomorMember);
        String targetHari = normalisasiId(hari);
        if (idMember.isEmpty() || targetHari.isEmpty()) {
            return hasil;
        }

        ParentKelas curr = firstParent;
        while (curr != null) {
            Kelas kelas = curr.getKelas();
            if (kelas != null && samaId(kelas.getHari(), targetHari) && findChild(curr, idMember) != null) {
                hasil.add(kelas);
            }
            curr = curr.getNext();
        }
        return hasil;
    }

    /**
     * Menampilkan jadwal kelas lengkap per hari (Senin - Minggu) untuk satu member.
     */
    public void tampilkanJadwalMemberPerHari(String nomorMember) {
        String idMember = normalisasiId(nomorMember);
        if (idMember.isEmpty()) {
            System.out.println("Gagal: Nomor member tidak boleh kosong.");
            return;
        }

        System.out.println("=== Jadwal Kelas Mingguan Member: " + idMember + " ===");
        int totalKelas = 0;

        for (String hari : URUTAN_HARI) {
            List<Kelas> jadwalHari = getJadwalMemberPerHari(idMember, hari);
            System.out.print(hari + ": ");
            if (jadwalHari.isEmpty()) {
                System.out.println("-");
            } else {
                cetakDaftarKelasSebaris(jadwalHari);
                totalKelas += jadwalHari.size();
            }
        }

        List<Kelas> hariLain = kumpulkanKelasHariLain(idMember);
        if (!hariLain.isEmpty()) {
            System.out.print("Hari Lainnya: ");
            cetakDaftarKelasSebaris(hariLain);
            totalKelas += hariLain.size();
        }

        if (totalKelas == 0) {
            System.out.println("Member " + idMember + " belum terdaftar pada kelas mana pun.");
        } else {
            System.out.println("Total kelas diikuti: " + totalKelas);
        }
    }

    /**
     * Menampilkan jadwal kelas untuk satu member pada satu hari tertentu.
     */
    public void tampilkanJadwalMemberPerHari(String nomorMember, String hari) {
        String idMember = normalisasiId(nomorMember);
        String targetHari = normalisasiId(hari);
        if (idMember.isEmpty() || targetHari.isEmpty()) {
            System.out.println("Gagal: Nomor member dan hari tidak boleh kosong.");
            return;
        }

        List<Kelas> jadwal = getJadwalMemberPerHari(idMember, targetHari);
        System.out.println("=== Jadwal Kelas Member " + idMember + " Hari " + targetHari + " ===");
        if (jadwal.isEmpty()) {
            System.out.println("Tidak ada kelas yang diikuti pada hari " + targetHari + ".");
            return;
        }

        for (int i = 0; i < jadwal.size(); i++) {
            Kelas kelas = jadwal.get(i);
            System.out.println((i + 1) + ". [" + kelas.getKodeKelas() + "] " + kelas.getNamaKelas()
                    + " (Instruktur: " + kelas.getInstruktur()
                    + ", Paket Min: " + kelas.getPaketMinimum() + ")");
        }
    }

    private List<Kelas> kumpulkanKelasHariLain(String idMember) {
        List<Kelas> hasil = new ArrayList<>();
        ParentKelas curr = firstParent;
        while (curr != null) {
            Kelas kelas = curr.getKelas();
            if (kelas != null && !isHariStandar(kelas.getHari()) && findChild(curr, idMember) != null) {
                hasil.add(kelas);
            }
            curr = curr.getNext();
        }
        return hasil;
    }

    private boolean isHariStandar(String hari) {
        String normal = normalisasiId(hari);
        for (String h : URUTAN_HARI) {
            if (h.equalsIgnoreCase(normal)) {
                return true;
            }
        }
        return false;
    }

    private void cetakDaftarKelasSebaris(List<Kelas> daftarKelas) {
        for (int i = 0; i < daftarKelas.size(); i++) {
            Kelas k = daftarKelas.get(i);
            System.out.print("[" + k.getKodeKelas() + "] " + k.getNamaKelas()
                    + " (Instruktur: " + k.getInstruktur() + ")");
            if (i < daftarKelas.size() - 1) {
                System.out.print("; ");
            }
        }
        System.out.println();
    }

    private boolean hapusChildDariParent(ParentKelas parent, String idMember) {
        ChildPeserta prev = null;
        ChildPeserta curr = parent.getFirstChild();
        while (curr != null && !samaId(curr.getNomorMember(), idMember)) {
            prev = curr;
            curr = curr.getNext();
        }

        if (curr == null) {
            return false;
        }

        if (prev == null) {
            parent.setFirstChild(curr.getNext());
        } else {
            prev.setNext(curr.getNext());
        }
        curr.setNext(null);
        return true;
    }

    private void hapusSemuaChildDariParent(ParentKelas parent) {
        ChildPeserta curr = parent.getFirstChild();
        while (curr != null) {
            ChildPeserta next = curr.getNext();
            curr.setNext(null);
            curr = next;
        }
        parent.setFirstChild(null);
    }

    private int hitungChildPadaParent(ParentKelas parent) {
        if (parent == null) {
            return 0;
        }
        int total = 0;
        ChildPeserta curr = parent.getFirstChild();
        while (curr != null) {
            total++;
            curr = curr.getNext();
        }
        return total;
    }

    private static String normalisasiId(String value) {
        return value == null ? "" : value.trim();
    }

    private static boolean samaId(String a, String b) {
        return normalisasiId(a).equalsIgnoreCase(normalisasiId(b));
    }
}
