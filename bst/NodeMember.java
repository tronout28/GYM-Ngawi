package bst;

import model.Member;

public class NodeMember {
    private String key;
    private Member data;
    private NodeMember left;
    private NodeMember right;

    /*
     * I.S. Objek NodeMember belum terbentuk; parameter key dan data terdefinisi.
     * F.S. Terbentuk objek NodeMember dengan atribut key dan data sesuai parameter,
     *      serta left dan right bernilai null.
     */
    public NodeMember(String key, Member data) {
        this.key = key;
        this.data = data;
        this.left = null;
        this.right = null;
    }

    /*
     * I.S. NodeMember sudah terdefinisi.
     * F.S. Mengembalikan nilai key (nomor member) dari node ini.
     */
    public String getKey() {
        return key;
    }

    /*
     * I.S. NodeMember sudah terdefinisi dan parameter key diberikan.
     * F.S. Nilai atribut key pada node ini berubah sesuai parameter key.
     */
    public void setKey(String key) {
        this.key = key;
    }

    /*
     * I.S. NodeMember sudah terdefinisi.
     * F.S. Mengembalikan objek Member yang tersimpan pada node ini.
     */
    public Member getData() {
        return data;
    }

    /*
     * I.S. NodeMember sudah terdefinisi dan parameter data diberikan.
     * F.S. Nilai atribut data pada node ini berubah sesuai parameter data.
     */
    public void setData(Member data) {
        this.data = data;
    }

    /*
     * I.S. NodeMember sudah terdefinisi.
     * F.S. Mengembalikan referensi child kiri (left) dari node ini.
     */
    public NodeMember getLeft() {
        return left;
    }

    /*
     * I.S. NodeMember sudah terdefinisi dan parameter left diberikan.
     * F.S. Referensi child kiri (left) pada node ini berubah sesuai parameter left.
     */
    public void setLeft(NodeMember left) {
        this.left = left;
    }

    /*
     * I.S. NodeMember sudah terdefinisi.
     * F.S. Mengembalikan referensi child kanan (right) dari node ini.
     */
    public NodeMember getRight() {
        return right;
    }

    /*
     * I.S. NodeMember sudah terdefinisi dan parameter right diberikan.
     * F.S. Referensi child kanan (right) pada node ini berubah sesuai parameter right.
     */
    public void setRight(NodeMember right) {
        this.right = right;
    }
}
