package bst;

import model.Member;

public class BSTMember {
    private NodeMember root;

    /*
     * I.S. Objek BSTMember belum terbentuk.
     * F.S. Terbentuk objek BSTMember kosong dengan root bernilai null.
     */
    public BSTMember() {
        this.root = null;
    }

    /*
     * I.S. BSTMember sudah terdefinisi.
     * F.S. Mengembalikan node akar (root) dari BST, atau null jika BST kosong.
     */
    public NodeMember getRoot() {
        return root;
    }

    /*
     * I.S. BSTMember sudah terdefinisi.
     * F.S. Mengembalikan true jika BST kosong (root == null), atau false jika tidak kosong.
     */
    public boolean isEmpty() {
        return root == null;
    }

    /*
     * I.S. BSTMember terdefinisi dan nomorMember diberikan.
     * F.S. Mengembalikan NodeMember yang key-nya cocok dengan nomorMember (tanpa spasi tepi
     *      dan tidak peka huruf besar/kecil), atau null jika nomorMember null, kosong,
     *      atau tidak ditemukan di BST.
     */
    public NodeMember cariNode(String nomorMember) {
        if (nomorMember == null) {
            return null;
        }
        String key = nomorMember.trim();
        if (key.isEmpty()) {
            return null;
        }
        return cariNodeRekursif(root, key);
    }

    /*
     * I.S. Subtree dengan akar node terdefinisi (bisa null) dan key pencarian tidak kosong.
     * F.S. Mengembalikan NodeMember yang memiliki key sesuai secara rekursif,
     *      atau null jika tidak ditemukan pada subtree tersebut.
     */
    private NodeMember cariNodeRekursif(NodeMember node, String key) {
        if (node == null) {
            return null;
        }
        int hasilBanding = key.compareToIgnoreCase(node.getKey());
        if (hasilBanding == 0) {
            return node;
        } else if (hasilBanding < 0) {
            return cariNodeRekursif(node.getLeft(), key);
        } else {
            return cariNodeRekursif(node.getRight(), key);
        }
    }

    /*
     * I.S. BSTMember terdefinisi dan nomorMember diberikan.
     * F.S. Mengembalikan objek Member jika ditemukan di BST, atau null jika nomorMember
     *      null, kosong, atau tidak ditemukan.
     */
    public Member search(String nomorMember) {
        NodeMember hasil = cariNode(nomorMember);
        if (hasil == null) {
            return null;
        }
        return hasil.getData();
    }

    /*
     * I.S. BSTMember terdefinisi dan nomorMember diberikan.
     * F.S. Jika member ditemukan dan berstatus aktif, statusAktif member diubah menjadi false
     *      dan mengembalikan true. Jika nomorMember null/kosong, tidak ditemukan, atau sudah
     *      nonaktif, BST tidak berubah dan mengembalikan false.
     */
    public boolean nonaktifkanMember(String nomorMember) {
        Member member = search(nomorMember);
        if (member == null) {
            return false;
        }
        if (!member.isStatusAktif()) {
            return false;
        }
        member.setStatusAktif(false);
        return true;
    }

    /*
     * I.S. BSTMember terdefinisi dan objek member diberikan.
     * F.S. Jika member valid, nomor member tidak null/kosong, dan key belum ada di BST,
     *      node baru disisipkan sesuai aturan BST dan mengembalikan true. Jika tidak,
     *      BST tidak berubah dan mengembalikan false.
     */
    public boolean insert(Member member) {
        if (member == null) {
            return false;
        }
        if (member.getNomorMember() == null) {
            return false;
        }
        String key = member.getNomorMember().trim();
        if (key.isEmpty()) {
            return false;
        }
        if (cariNode(key) != null) {
            return false;
        }
        root = insertRekursif(root, key, member);
        return true;
    }

    /*
     * I.S. Subtree dengan akar node terdefinisi (bisa null), key belum ada di subtree,
     *      dan objek member valid.
     * F.S. Node baru dengan key dan data member tersisipkan pada posisi BST yang tepat
     *      dan mengembalikan akar subtree yang diperbarui.
     */
    private NodeMember insertRekursif(NodeMember node, String key, Member member) {
        if (node == null) {
            return new NodeMember(key, member);
        }
        int hasilBanding = key.compareToIgnoreCase(node.getKey());
        if (hasilBanding < 0) {
            node.setLeft(insertRekursif(node.getLeft(), key, member));
        } else if (hasilBanding > 0) {
            node.setRight(insertRekursif(node.getRight(), key, member));
        }
        return node;
    }

    /*
     * I.S. BSTMember terdefinisi dan nomorMember diberikan.
     * F.S. Jika node dengan key yang cocok ditemukan, node tersebut dihapus dari BST dengan
     *      menjaga sifat BST (kasus 0 anak, 1 anak, atau 2 anak) dan mengembalikan true.
     *      Jika nomorMember null/kosong atau tidak ditemukan, BST tidak berubah dan
     *      mengembalikan false.
     */
    public boolean hapus(String nomorMember) {
        if (nomorMember == null) {
            return false;
        }
        String key = nomorMember.trim();
        if (key.isEmpty()) {
            return false;
        }
        if (cariNode(key) == null) {
            return false;
        }
        root = hapusRekursif(root, key);
        return true;
    }

    /*
     * I.S. Subtree dengan akar node terdefinisi (bisa null) dan key yang akan dihapus diberikan.
     * F.S. Node dengan key yang cocok dihapus dari subtree (menangani kasus daun, satu anak,
     *      dan dua anak dengan in-order successor) lalu mengembalikan akar subtree baru.
     */
    private NodeMember hapusRekursif(NodeMember node, String key) {
        if (node == null) {
            return null;
        }
        int hasilBanding = key.compareToIgnoreCase(node.getKey());
        if (hasilBanding < 0) {
            node.setLeft(hapusRekursif(node.getLeft(), key));
        } else if (hasilBanding > 0) {
            node.setRight(hapusRekursif(node.getRight(), key));
        } else {
            if (node.getLeft() == null && node.getRight() == null) {
                node.setData(null);
                return null;
            } else if (node.getLeft() == null) {
                NodeMember pengganti = node.getRight();
                node.setRight(null);
                node.setData(null);
                return pengganti;
            } else if (node.getRight() == null) {
                NodeMember pengganti = node.getLeft();
                node.setLeft(null);
                node.setData(null);
                return pengganti;
            } else {
                NodeMember pengganti = cariNodeMin(node.getRight());
                node.setKey(pengganti.getKey());
                node.setData(pengganti.getData());
                node.setRight(hapusRekursif(node.getRight(), pengganti.getKey()));
            }
        }
        return node;
    }

    /*
     * I.S. BSTMember sudah terdefinisi.
     * F.S. Menampilkan seluruh data member secara in-order (kiri, akar, kanan),
     *      atau mencetak "(BST kosong)" jika BST kosong.
     */
    public void inOrder() {
        if (root == null) {
            System.out.println("(BST kosong)");
        } else {
            inOrderRekursif(root);
        }
    }

    /*
     * I.S. Subtree dengan akar node terdefinisi (bisa null).
     * F.S. Menampilkan isi seluruh node pada subtree secara in-order.
     */
    private void inOrderRekursif(NodeMember node) {
        if (node != null) {
            inOrderRekursif(node.getLeft());
            cetakNode(node);
            inOrderRekursif(node.getRight());
        }
    }

    /*
     * I.S. BSTMember sudah terdefinisi.
     * F.S. Menampilkan seluruh data member secara pre-order (akar, kiri, kanan),
     *      atau mencetak "(BST kosong)" jika BST kosong.
     */
    public void preOrder() {
        if (root == null) {
            System.out.println("(BST kosong)");
        } else {
            preOrderRekursif(root);
        }
    }

    /*
     * I.S. Subtree dengan akar node terdefinisi (bisa null).
     * F.S. Menampilkan isi seluruh node pada subtree secara pre-order.
     */
    private void preOrderRekursif(NodeMember node) {
        if (node != null) {
            cetakNode(node);
            preOrderRekursif(node.getLeft());
            preOrderRekursif(node.getRight());
        }
    }

    /*
     * I.S. BSTMember sudah terdefinisi.
     * F.S. Menampilkan seluruh data member secara post-order (kiri, kanan, akar),
     *      atau mencetak "(BST kosong)" jika BST kosong.
     */
    public void postOrder() {
        if (root == null) {
            System.out.println("(BST kosong)");
        } else {
            postOrderRekursif(root);
        }
    }

    /*
     * I.S. Subtree dengan akar node terdefinisi (bisa null).
     * F.S. Menampilkan isi seluruh node pada subtree secara post-order.
     */
    private void postOrderRekursif(NodeMember node) {
        if (node != null) {
            postOrderRekursif(node.getLeft());
            postOrderRekursif(node.getRight());
            cetakNode(node);
        }
    }

    /*
     * I.S. Parameter node terdefinisi dan tidak null.
     * F.S. Informasi member pada node (nomor member, nama, jenis paket, masa aktif,
     *      dan status Aktif/Nonaktif) tercetak ke layar.
     */
    private void cetakNode(NodeMember node) {
        Member data = node.getData();
        if (data == null) {
            System.out.println(node.getKey() + " | (Data member kosong)");
            return;
        }
        String status;
        if (data.isStatusAktif()) {
            status = "Aktif";
        } else {
            status = "Nonaktif";
        }
        System.out.println(
                data.getNomorMember()
                        + " | " + data.getNama()
                        + " | Paket: " + data.getJenisPaket()
                        + " | Masa Aktif: " + data.getMasaAktif()
                        + " | Status: " + status
        );
    }

    /*
     * I.S. BSTMember sudah terdefinisi.
     * F.S. Mengembalikan objek Member dengan key terkecil di BST,
     *      atau null jika BST kosong.
     */
    public Member cariMin() {
        if (root == null) {
            return null;
        }
        NodeMember nodeMin = cariNodeMin(root);
        return nodeMin.getData();
    }

    /*
     * I.S. Subtree dengan akar node tidak null.
     * F.S. Mengembalikan NodeMember dengan key terkecil (paling kiri) pada subtree.
     */
    private NodeMember cariNodeMin(NodeMember node) {
        if (node.getLeft() == null) {
            return node;
        }
        return cariNodeMin(node.getLeft());
    }

    /*
     * I.S. BSTMember sudah terdefinisi.
     * F.S. Mengembalikan objek Member dengan key terbesar di BST,
     *      atau null jika BST kosong.
     */
    public Member cariMax() {
        if (root == null) {
            return null;
        }
        NodeMember nodeMax = cariNodeMax(root);
        return nodeMax.getData();
    }

    /*
     * I.S. Subtree dengan akar node tidak null.
     * F.S. Mengembalikan NodeMember dengan key terbesar (paling kanan) pada subtree.
     */
    private NodeMember cariNodeMax(NodeMember node) {
        if (node.getRight() == null) {
            return node;
        }
        return cariNodeMax(node.getRight());
    }

    /*
     * I.S. BSTMember sudah terdefinisi.
     * F.S. Mengembalikan tinggi pohon BST (0 jika kosong, 1 jika hanya terdiri dari satu node).
     */
    public int tinggi() {
        return tinggiRekursif(root);
    }

    /*
     * I.S. Subtree dengan akar node terdefinisi (bisa null).
     * F.S. Mengembalikan tinggi subtree secara rekursif.
     */
    private int tinggiRekursif(NodeMember node) {
        if (node == null) {
            return 0;
        }
        int tinggiKiri = tinggiRekursif(node.getLeft());
        int tinggiKanan = tinggiRekursif(node.getRight());
        if (tinggiKiri > tinggiKanan) {
            return tinggiKiri + 1;
        } else {
            return tinggiKanan + 1;
        }
    }

    /*
     * I.S. BSTMember sudah terdefinisi.
     * F.S. Mengembalikan total jumlah node yang ada di dalam BST.
     */
    public int jumlahNode() {
        return jumlahNodeRekursif(root);
    }

    /*
     * I.S. Subtree dengan akar node terdefinisi (bisa null).
     * F.S. Mengembalikan total jumlah node pada subtree secara rekursif.
     */
    private int jumlahNodeRekursif(NodeMember node) {
        if (node == null) {
            return 0;
        }
        return 1 + jumlahNodeRekursif(node.getLeft()) + jumlahNodeRekursif(node.getRight());
    }
}
