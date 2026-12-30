package queue;

import bst.BSTMember;
import feature.FiturMember;
import mll.MLLKelas;
import mll.ParentKelas;
import model.Kelas;
import model.Member;

public class PriorityQueue {
    private NodeQueue head;
    private int size;
    private long counterWaktu;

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

    public boolean enqueue(Member member, Kelas kelas) {
        if (member == null || kelas == null) {
            return false;
        }
        return enqueue(member.getNomorMember(), kelas.getKodeKelas(), member.getJenisPaket());
    }

    public boolean enqueue(String nomorMember, String kodeKelas, String jenisPaket) {
        long waktuBerikutnya = counterWaktu + 1;
        boolean berhasil = enqueue(nomorMember, kodeKelas, jenisPaket, waktuBerikutnya);
        if (berhasil && waktuBerikutnya > counterWaktu) {
            counterWaktu = waktuBerikutnya;
        }
        return berhasil;
    }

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

    public NodeQueue peek() {
        return head;
    }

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

    public int isiSemuaKursiKosong(String kodeKelas, MLLKelas mllKelas, BSTMember bstMember) {
        int dipindahkan = 0;
        while (prosesKursiKosong(kodeKelas, mllKelas, bstMember) != null) {
            dipindahkan++;
        }
        return dipindahkan;
    }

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
