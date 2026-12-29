package model;

public class Member {
    public static final String PAKET_REGULER = "Reguler";
    public static final String PAKET_PREMIUM = "Premium";
    public static final String PAKET_VIP = "VIP";

    private String nomorMember;
    private String nama;
    private String jenisPaket;
    private String masaAktif;
    private boolean statusAktif;

    public Member(String nomorMember, String nama, String jenisPaket, String masaAktif) {
        this(nomorMember, nama, jenisPaket, masaAktif, true);
    }

    public Member(String nomorMember, String nama, String jenisPaket, String masaAktif, boolean statusAktif) {
        this.nomorMember = nomorMember;
        this.nama = nama;
        this.jenisPaket = normalisasiPaket(jenisPaket);
        this.masaAktif = masaAktif;
        this.statusAktif = statusAktif;
    }

    public String getNomorMember() {
        return nomorMember;
    }

    public void setNomorMember(String nomorMember) {
        this.nomorMember = nomorMember;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getJenisPaket() {
        return jenisPaket;
    }

    public void setJenisPaket(String jenisPaket) {
        this.jenisPaket = normalisasiPaket(jenisPaket);
    }

    public String getMasaAktif() {
        return masaAktif;
    }

    public void setMasaAktif(String masaAktif) {
        this.masaAktif = masaAktif;
    }

    public boolean isStatusAktif() {
        return statusAktif;
    }

    public void setStatusAktif(boolean statusAktif) {
        this.statusAktif = statusAktif;
    }

    public int getPrioritasPaket() {
        return getLevelPaket(this.jenisPaket);
    }

    public static String normalisasiPaket(String paket) {
        if (paket == null) {
            return "";
        }
        String trimmed = paket.trim();
        if (trimmed.equalsIgnoreCase(PAKET_REGULER)) {
            return PAKET_REGULER;
        }
        if (trimmed.equalsIgnoreCase(PAKET_PREMIUM)) {
            return PAKET_PREMIUM;
        }
        if (trimmed.equalsIgnoreCase(PAKET_VIP)) {
            return PAKET_VIP;
        }
        return trimmed;
    }

    public static int getLevelPaket(String paket) {
        String normal = normalisasiPaket(paket);
        switch (normal) {
            case PAKET_REGULER:
                return 1;
            case PAKET_PREMIUM:
                return 2;
            case PAKET_VIP:
                return 3;
            default:
                return 0;
        }
    }

    public static boolean isPaketValid(String paket) {
        return getLevelPaket(paket) > 0;
    }

    @Override
    public String toString() {
        return "Member{" +
                "nomorMember='" + nomorMember + '\'' +
                ", nama='" + nama + '\'' +
                ", jenisPaket='" + jenisPaket + '\'' +
                ", masaAktif='" + masaAktif + '\'' +
                ", statusAktif=" + (statusAktif ? "Aktif" : "Nonaktif") +
                '}';
    }
}
