package model;

public class Kelas {
    private String kodeKelas;
    private String namaKelas;
    private String instruktur;
    private String hari;
    private int kapasitas;
    private String paketMinimum;

    public Kelas(String kodeKelas, String namaKelas, String instruktur, String hari, int kapasitas) {
        this(kodeKelas, namaKelas, instruktur, hari, kapasitas, Member.PAKET_REGULER);
    }

    public Kelas(String kodeKelas, String namaKelas, String instruktur, String hari, int kapasitas, String paketMinimum) {
        this.kodeKelas = kodeKelas;
        this.namaKelas = namaKelas;
        this.instruktur = instruktur;
        this.hari = hari;
        this.kapasitas = kapasitas;
        this.paketMinimum = Member.normalisasiPaket(paketMinimum);
    }

    public String getKodeKelas() {
        return kodeKelas;
    }

    public void setKodeKelas(String kodeKelas) {
        this.kodeKelas = kodeKelas;
    }

    public String getNamaKelas() {
        return namaKelas;
    }

    public void setNamaKelas(String namaKelas) {
        this.namaKelas = namaKelas;
    }

    public String getInstruktur() {
        return instruktur;
    }

    public void setInstruktur(String instruktur) {
        this.instruktur = instruktur;
    }

    public String getHari() {
        return hari;
    }

    public void setHari(String hari) {
        this.hari = hari;
    }

    public int getKapasitas() {
        return kapasitas;
    }

    public void setKapasitas(int kapasitas) {
        this.kapasitas = kapasitas;
    }

    public String getPaketMinimum() {
        return paketMinimum;
    }

    public void setPaketMinimum(String paketMinimum) {
        this.paketMinimum = Member.normalisasiPaket(paketMinimum);
    }

    public boolean bisaDiaksesOleh(String jenisPaketMember) {
        if (!Member.isPaketValid(jenisPaketMember) || !Member.isPaketValid(this.paketMinimum)) {
            return false;
        }
        return Member.getLevelPaket(jenisPaketMember) >= Member.getLevelPaket(this.paketMinimum);
    }

    @Override
    public String toString() {
        return "Kelas{" +
                "kodeKelas='" + kodeKelas + '\'' +
                ", namaKelas='" + namaKelas + '\'' +
                ", instruktur='" + instruktur + '\'' +
                ", hari='" + hari + '\'' +
                ", kapasitas=" + kapasitas +
                ", paketMinimum='" + paketMinimum + '\'' +
                '}';
    }
}
