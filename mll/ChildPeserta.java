package mll;

/**
 * Node child pada Multi-Linked List (Bentuk II) yang merepresentasikan
 * peserta (member) yang terdaftar pada suatu ParentKelas.
 */
public class ChildPeserta {
    private String nomorMember;
    private ChildPeserta next;

    public ChildPeserta(String nomorMember) {
        this.nomorMember = nomorMember;
        this.next = null;
    }

    public String getNomorMember() {
        return nomorMember;
    }

    public void setNomorMember(String nomorMember) {
        this.nomorMember = nomorMember;
    }

    public ChildPeserta getNext() {
        return next;
    }

    public void setNext(ChildPeserta next) {
        this.next = next;
    }
}
