package queue;

import bst.BSTMember;
import feature.FiturMember;
import mll.MLLKelas;
import mll.ParentKelas;
import model.Kelas;
import model.Member;

/**
 * Antrean prioritas (linked list terurut) untuk waiting list kelas gym.
 * Urutan prioritas: VIP (3) > Premium (2) > Reguler (1).
 * Jika prioritas sama, urutan mengikuti waktuDaftar (first come, first served).
 */
public class PriorityQueue {
    private NodeQueue head;
    private int size;
    private long counterWaktu;

    /*
     * I.S. Objek PriorityQueue belum terbentuk.
     * F.S. Terbentuk PriorityQueue kosong dengan head bernilai null, size 0, dan counterWaktu 0.
     */
    public PriorityQueue() {
        this.head = null;
        this.size = 0;
        this.counterWaktu = 0;
    }

    public NodeQueue getHead() {
        return head;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public int size() {
        return size;
    }

    /*
     * I.S. PriorityQueue terdefinisi; objek member dan kelas diberikan.
     * F.S. Jika valid dan belum ada entri duplikat (nomorMember, kodeKelas),
     *      node baru disisipkan sesuai prioritas dan waktuDaftar lalu mengembalikan true.
     *      Jika tidak valid atau duplikat, antrean tidak berubah dan mengembalikan false.
     */
    public boolean enqueue(Member member, Kelas kelas) {
        if (member == null || kelas == null) {
            return false;
        }
        return enqueue(member.getNomorMember(), kelas.getKodeKelas(), member.getJenisPaket());
    }

    /*
     * I.S. PriorityQueue terdefinisi; nomorMember, kodeKelas, dan jenisPaket diberikan.
     * F.S. Waktu daftar ditetapkan secara monotonik (counterWaktu + 1), lalu node disisipkan
     *      secara terurut berdasarkan prioritas dan waktuDaftar.
     */
    public boolean enqueue(String nomorMember, String kodeKelas, String jenisPaket) {
        long waktuBerikutnya = counterWaktu + 1;
        boolean berhasil = enqueue(nomorMember, kodeKelas, jenisPaket, waktuBerikutnya);
        if (berhasil && waktuBerikutnya > counterWaktu) {
            counterWaktu = waktuBerikutnya;
        }
        return berhasil;
    }

    /*
     * I.S. PriorityQueue terdefinisi; nomorMember, kodeKelas, jenisPaket, dan waktuDaftar diberikan.
     * F.S. Jika input valid dan pasangan (nomorMember, kodeKelas) belum ada di antrean,
     *      node baru disisipkan sesuai urutan VIP > Premium > Reguler, lalu waktuDaftar terkecil (FCFS).
     */
    public boolean enqueue(String nomorMember, String kodeKelas, String jenisPaket, long waktuDaftar) {
        String idMember = normalisasiId(nomorMember);
        String idKelas = normalisasiId(kodeKelas);
        String paketNormal = Member.normalisasiPaket(jenisPaket);

        if (idMember.isEmpty() || idKelas.isEmpty() || !Member.isPaketValid(paketNormal)) {
            return false;
        }
        if (contains(idMember, idKelas)) {
            return false;
        }

        if (waktuDaftar > counterWaktu) {
            counterWaktu = waktuDaftar;
        }

        NodeQueue nodeBaru = new NodeQueue(idMember, idKelas, paketNormal, waktuDaftar);
        if (head == null || isLebihPrioritas(nodeBaru, head)) {
            nodeBaru.setNext(head);
            head = nodeBaru;
        } else {
            NodeQueue curr = head;
            while (curr.getNext() != null && !isLebihPrioritas(nodeBaru, curr.getNext())) {
                curr = curr.getNext();
            }
            nodeBaru.setNext(curr.getNext());
            curr.setNext(nodeBaru);
        }

        size++;
        return true;
    }

    /*
     * I.S. PriorityQueue terdefinisi.
     * F.S. Menghapus dan mengembalikan node teratas (prioritas tertinggi dan paling awal mendaftar),
     *      atau null jika antrean kosong.
     */
    public NodeQueue dequeue() {
        if (head == null) {
            return null;
        }
        NodeQueue teratas = head;
        head = head.getNext();
        teratas.setNext(null);
        size--;
        return teratas;
    }

    /*
     * I.S. PriorityQueue terdefinisi dan kodeKelas diberikan.
     * F.S. Menghapus dan mengembalikan node dengan prioritas tertinggi dan waktuDaftar terkecil
     *      yang menunggu pada kelas tersebut, atau null jika tidak ditemukan.
     */
    public NodeQueue dequeueUntukKelas(String kodeKelas) {
        String idKelas = normalisasiId(kodeKelas);
        if (idKelas.isEmpty() || head == null) {
            return null;
        }

        NodeQueue prev = null;
        NodeQueue curr = head;
        while (curr != null && !samaId(curr.getKodeKelas(), idKelas)) {
            prev = curr;
            curr = curr.getNext();
        }

        if (curr == null) {
            return null;
        }

        if (prev == null) {
            head = curr.getNext();
        } else {
            prev.setNext(curr.getNext());
        }
        curr.setNext(null);
        size--;
        return curr;
    }

    /*
     * I.S. PriorityQueue terdefinisi.
     * F.S. Mengembalikan node teratas tanpa menghapusnya, atau null jika kosong.
     */
    public NodeQueue peek() {
        return head;
    }

    /*
     * I.S. PriorityQueue terdefinisi dan kodeKelas diberikan.
     * F.S. Mengembalikan node teratas untuk kodeKelas tanpa menghapusnya, atau null jika tidak ada.
     */
    public NodeQueue peekUntukKelas(String kodeKelas) {
        String idKelas = normalisasiId(kodeKelas);
        if (idKelas.isEmpty()) {
            return null;
        }
        NodeQueue curr = head;
        while (curr != null) {
            if (samaId(curr.getKodeKelas(), idKelas)) {
                return curr;
            }
            curr = curr.getNext();
        }
        return null;
    }

    /*
     * I.S. PriorityQueue terdefinisi; nomorMember dan kodeKelas diberikan.
     * F.S. Mengembalikan true jika pasangan (nomorMember, kodeKelas) sudah berada di antrean.
     */
    public boolean contains(String nomorMember, String kodeKelas) {
        String idMember = normalisasiId(nomorMember);
        String idKelas = normalisasiId(kodeKelas);
        if (idMember.isEmpty() || idKelas.isEmpty()) {
            return false;
        }

        NodeQueue curr = head;
        while (curr != null) {
            if (samaId(curr.getNomorMember(), idMember) && samaId(curr.getKodeKelas(), idKelas)) {
                return true;
            }
            curr = curr.getNext();
        }
        return false;
    }

    /*
     * I.S. PriorityQueue terdefinisi dan nomorMember diberikan.
     * F.S. Menghapus seluruh entri antrean milik nomorMember dan mengembalikan jumlah entri yang dihapus.
     */
    public int hapusMember(String nomorMember) {
        String idMember = normalisasiId(nomorMember);
        if (idMember.isEmpty() || head == null) {
            return 0;
        }

        int jumlahDihapus = 0;
        NodeQueue prev = null;
        NodeQueue curr = head;
        while (curr != null) {
            NodeQueue next = curr.getNext();
            if (samaId(curr.getNomorMember(), idMember)) {
                if (prev == null) {
                    head = next;
                } else {
                    prev.setNext(next);
                }
                curr.setNext(null);
                size--;
                jumlahDihapus++;
            } else {
                prev = curr;
            }
            curr = next;
        }
        return jumlahDihapus;
    }

    /*
     * I.S. PriorityQueue terdefinisi dan kodeKelas diberikan.
     * F.S. Menghapus seluruh entri antrean untuk kodeKelas dan mengembalikan jumlah entri yang dihapus.
     */
    public int hapusKelas(String kodeKelas) {
        String idKelas = normalisasiId(kodeKelas);
        if (idKelas.isEmpty() || head == null) {
            return 0;
        }

        int jumlahDihapus = 0;
        NodeQueue prev = null;
        NodeQueue curr = head;
        while (curr != null) {
            NodeQueue next = curr.getNext();
            if (samaId(curr.getKodeKelas(), idKelas)) {
                if (prev == null) {
                    head = next;
                } else {
                    prev.setNext(next);
                }
                curr.setNext(null);
                size--;
                jumlahDihapus++;
            } else {
                prev = curr;
            }
            curr = next;
        }
        return jumlahDihapus;
    }

    /*
     * I.S. PriorityQueue terdefinisi; nomorMember dan kodeKelas diberikan.
     * F.S. Menghapus entri tertentu milik pasangan (nomorMember, kodeKelas) dan mengembalikan
     *      true jika berhasil dihapus atau false jika tidak ditemukan.
     */
    public boolean hapusEntri(String nomorMember, String kodeKelas) {
        String idMember = normalisasiId(nomorMember);
        String idKelas = normalisasiId(kodeKelas);
        if (idMember.isEmpty() || idKelas.isEmpty() || head == null) {
            return false;
        }

        NodeQueue prev = null;
        NodeQueue curr = head;
        while (curr != null) {
            if (samaId(curr.getNomorMember(), idMember) && samaId(curr.getKodeKelas(), idKelas)) {
                if (prev == null) {
                    head = curr.getNext();
                } else {
                    prev.setNext(curr.getNext());
                }
                curr.setNext(null);
                size--;
                return true;
            }
            prev = curr;
            curr = curr.getNext();
        }
        return false;
    }

    /*
     * I.S. PriorityQueue terdefinisi dan kodeKelas diberikan.
     * F.S. Mengembalikan jumlah member yang sedang menunggu pada kelas tersebut.
     */
    public int hitungAntreanKelas(String kodeKelas) {
        String idKelas = normalisasiId(kodeKelas);
        if (idKelas.isEmpty()) {
            return 0;
        }
        int total = 0;
        NodeQueue curr = head;
        while (curr != null) {
            if (samaId(curr.getKodeKelas(), idKelas)) {
                total++;
            }
            curr = curr.getNext();
        }
        return total;
    }

    /*
     * I.S. PriorityQueue, mllKelas, dan bstMember terdefinisi; kodeKelas diberikan.
     * F.S. Jika terdapat kursi kosong di kelas tersebut, memindahkan satu member teratas
     *      yang valid dari antrean tunggu ke kelas (MLLKelas) lalu mengembalikan node tersebut.
     *      Kandidat yang tidak lagi valid (nonaktif/terhapus/tidak memenuhi syarat) dilewati
     *      dan dikeluarkan dari antrean. Mengembalikan null jika tidak ada member yang dipindahkan.
     */
    public NodeQueue prosesKursiKosong(String kodeKelas, MLLKelas mllKelas, BSTMember bstMember) {
        String idKelas = normalisasiId(kodeKelas);
        if (idKelas.isEmpty() || mllKelas == null || bstMember == null) {
            return null;
        }

        Kelas kelas = mllKelas.cariKelas(idKelas);
        if (kelas == null) {
            return null;
        }

        int jumlahPeserta = mllKelas.hitungPesertaKelas(idKelas);
        if (jumlahPeserta >= kelas.getKapasitas()) {
            return null;
        }

        while (true) {
            NodeQueue kandidat = dequeueUntukKelas(idKelas);
            if (kandidat == null) {
                return null;
            }

            Member member = bstMember.search(kandidat.getNomorMember());
            if (member == null) {
                System.out.println("Lewati antrean: Member " + kandidat.getNomorMember()
                        + " tidak ditemukan di BST.");
                continue;
            }
            if (!member.isStatusAktif()) {
                System.out.println("Lewati antrean: Member " + member.getNama()
                        + " (" + member.getNomorMember() + ") berstatus nonaktif.");
                continue;
            }
            if (!Member.isPaketValid(member.getJenisPaket())
                    || !kelas.bisaDiaksesOleh(member.getJenisPaket())) {
                System.out.println("Lewati antrean: Paket member " + member.getNama()
                        + " (" + member.getJenisPaket() + ") tidak memenuhi paket minimum kelas "
                        + kelas.getPaketMinimum() + ".");
                continue;
            }
            if (mllKelas.isMemberTerdaftarDiKelas(idKelas, member.getNomorMember())) {
                System.out.println("Lewati antrean: Member " + member.getNama()
                        + " sudah terdaftar di kelas " + kelas.getKodeKelas() + ".");
                continue;
            }
            if (Member.PAKET_REGULER.equalsIgnoreCase(member.getJenisPaket())
                    && mllKelas.hitungKelasDiikuti(member.getNomorMember()) >= FiturMember.BATAS_KELAS_REGULER) {
                System.out.println("Lewati antrean: Member Reguler " + member.getNama()
                        + " (" + member.getNomorMember() + ") sudah mencapai batas maksimal "
                        + FiturMember.BATAS_KELAS_REGULER + " kelas.");
                continue;
            }

            boolean berhasilMasuk = mllKelas.tambahPeserta(idKelas, member);
            if (!berhasilMasuk) {
                System.out.println("Lewati antrean: Gagal menambahkan member "
                        + member.getNama() + " ke kelas " + kelas.getKodeKelas() + ".");
                continue;
            }

            int totalBaru = mllKelas.hitungPesertaKelas(idKelas);
            System.out.println("Promosi antrean: Member " + member.getNama()
                    + " (" + member.getNomorMember() + ") [" + member.getJenisPaket()
                    + ", Waktu Daftar #" + kandidat.getWaktuDaftar()
                    + "] otomatis masuk ke kelas " + kelas.getNamaKelas()
                    + " (" + kelas.getKodeKelas() + ") [" + totalBaru + "/" + kelas.getKapasitas() + "].");
            return kandidat;
        }
    }

    /*
     * I.S. PriorityQueue, mllKelas, dan bstMember terdefinisi; kodeKelas diberikan.
     * F.S. Memindahkan member teratas yang valid dari antrean tunggu ke kelas selama
     *      masih tersedia kursi kosong. Mengembalikan jumlah member yang berhasil dipindahkan.
     */
    public int isiSemuaKursiKosong(String kodeKelas, MLLKelas mllKelas, BSTMember bstMember) {
        int dipindahkan = 0;
        while (prosesKursiKosong(kodeKelas, mllKelas, bstMember) != null) {
            dipindahkan++;
        }
        return dipindahkan;
    }

    /*
     * I.S. PriorityQueue, mllKelas, dan bstMember terdefinisi.
     * F.S. Memeriksa seluruh kelas di MLLKelas dan mengisi setiap kursi kosong dari antrean tunggu.
     *      Mengembalikan total seluruh member yang berhasil dipindahkan ke kelas.
     */
    public int isiSemuaKursiKosongSemuaKelas(MLLKelas mllKelas, BSTMember bstMember) {
        if (mllKelas == null || bstMember == null) {
            return 0;
        }

        int totalDipindahkan = 0;
        ParentKelas curr = mllKelas.getFirstParent();
        while (curr != null) {
            if (curr.getKelas() != null) {
                totalDipindahkan += isiSemuaKursiKosong(
                        curr.getKelas().getKodeKelas(), mllKelas, bstMember);
            }
            curr = curr.getNext();
        }
        return totalDipindahkan;
    }

    /*
     * I.S. PriorityQueue terdefinisi.
     * F.S. Menampilkan seluruh isi antrean tunggu global sesuai urutan prioritas.
     */
    public void tampilkanAntrean() {
        if (head == null) {
            System.out.println("(Antrean tunggu kosong)");
            return;
        }

        NodeQueue curr = head;
        int posisi = 1;
        while (curr != null) {
            System.out.println(posisi + ". " + curr.getNomorMember()
                    + " | Kelas: " + curr.getKodeKelas()
                    + " | Paket: " + curr.getJenisPaket()
                    + " (Prio " + curr.getPrioritas() + ")"
                    + " | Waktu Daftar: #" + curr.getWaktuDaftar());
            curr = curr.getNext();
            posisi++;
        }
    }

    /*
     * I.S. PriorityQueue terdefinisi dan kodeKelas diberikan.
     * F.S. Menampilkan isi antrean tunggu khusus untuk kelas tersebut sesuai urutan prioritas.
     */
    public void tampilkanAntreanKelas(String kodeKelas) {
        String idKelas = normalisasiId(kodeKelas);
        if (idKelas.isEmpty()) {
            System.out.println("Gagal: Kode kelas tidak boleh kosong.");
            return;
        }

        NodeQueue curr = head;
        int posisi = 1;
        while (curr != null) {
            if (samaId(curr.getKodeKelas(), idKelas)) {
                System.out.println(posisi + ". " + curr.getNomorMember()
                        + " | Paket: " + curr.getJenisPaket()
                        + " (Prio " + curr.getPrioritas() + ")"
                        + " | Waktu Daftar: #" + curr.getWaktuDaftar());
                posisi++;
            }
            curr = curr.getNext();
        }

        if (posisi == 1) {
            System.out.println("(Tidak ada antrean tunggu untuk kelas " + idKelas + ")");
        }
    }

    /*
     * Mengembalikan true jika node a harus berada di depan node b:
     * prioritas lebih tinggi terlebih dahulu, lalu waktuDaftar lebih kecil (FCFS).
     */
    private boolean isLebihPrioritas(NodeQueue a, NodeQueue b) {
        if (a.getPrioritas() != b.getPrioritas()) {
            return a.getPrioritas() > b.getPrioritas();
        }
        return a.getWaktuDaftar() < b.getWaktuDaftar();
    }

    private static String normalisasiId(String value) {
        return value == null ? "" : value.trim();
    }

    private static boolean samaId(String a, String b) {
        return normalisasiId(a).equalsIgnoreCase(normalisasiId(b));
    }
}
