package mll;

import model.Kelas;

/**
 * Node parent pada Multi-Linked List (Bentuk II) yang menyimpan data Kelas,
 * pointer ke ChildPeserta pertama, dan pointer ke ParentKelas berikutnya.
 */
public class ParentKelas {
    private Kelas kelas;
    private ChildPeserta firstChild;
    private ParentKelas next;

    public ParentKelas(Kelas kelas) {
        this.kelas = kelas;
        this.firstChild = null;
        this.next = null;
    }

    public Kelas getKelas() {
        return kelas;
    }

    public void setKelas(Kelas kelas) {
        this.kelas = kelas;
    }

    public ChildPeserta getFirstChild() {
        return firstChild;
    }

    public void setFirstChild(ChildPeserta firstChild) {
        this.firstChild = firstChild;
    }

    public ParentKelas getNext() {
        return next;
    }

    public void setNext(ParentKelas next) {
        this.next = next;
    }
}
