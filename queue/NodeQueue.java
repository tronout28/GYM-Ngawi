package queue;

import model.Member;

public class NodeQueue {
    private String nomorMember;
    private String kodeKelas;
    private String jenisPaket;
    private long waktuDaftar;
    private NodeQueue next;

    public NodeQueue(String nomorMember, String kodeKelas, String jenisPaket, long waktuDaftar) {
        this.nomorMember = nomorMember == null ? "" : nomorMember.trim();
        this.kodeKelas = kodeKelas == null ? "" : kodeKelas.trim();
        this.jenisPaket = Member.normalisasiPaket(jenisPaket);
        this.waktuDaftar = waktuDaftar;
        this.next = null;
    }

    public String getNomorMember() {
        return nomorMember;
    }

    public void setNomorMember(String nomorMember) {
        this.nomorMember = nomorMember == null ? "" : nomorMember.trim();
    }

    public String getKodeKelas() {
        return kodeKelas;
    }

    public void setKodeKelas(String kodeKelas) {
        this.kodeKelas = kodeKelas == null ? "" : kodeKelas.trim();
    }

    public String getJenisPaket() {
        return jenisPaket;
    }

    public void setJenisPaket(String jenisPaket) {
        this.jenisPaket = Member.normalisasiPaket(jenisPaket);
    }

    public long getWaktuDaftar() {
        return waktuDaftar;
    }

    public void setWaktuDaftar(long waktuDaftar) {
        this.waktuDaftar = waktuDaftar;
    }

    public NodeQueue getNext() {
        return next;
    }

    public void setNext(NodeQueue next) {
        this.next = next;
    }

    public int getPrioritas() {
        return Member.getLevelPaket(this.jenisPaket);
    }

    @Override
    public String toString() {
        return "NodeQueue{" +
                "nomorMember='" + nomorMember + '\'' +
                ", kodeKelas='" + kodeKelas + '\'' +
                ", jenisPaket='" + jenisPaket + '\'' +
                ", waktuDaftar=" + waktuDaftar +
                '}';
    }
}
