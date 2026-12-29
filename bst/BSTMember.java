package bst;

import model.Member;

public class BSTMember {
    private NodeMember root;

    // Inisialisasi BST kosong
    public BSTMember() {
        this.root = null;
    }

    // Mengambil node root
    public NodeMember getRoot() {
        return root;
    }

    // Mengecek apakah BST kosong
    public boolean isEmpty() {
        return root == null;
    }

    // Mencari node berdasarkan nomor member (iteratif dengan while)
    public NodeMember cariNode(String nomorMember) {
        if (nomorMember == null || nomorMember.trim().isEmpty()) {
            return null;
        }

        String key = nomorMember.trim();
        NodeMember current = root;
        boolean ketemu = false;

        while (current != null && !ketemu) {
            int cmp = key.compareToIgnoreCase(current.getKey());
            if (cmp == 0) {
                ketemu = true;
            } else if (cmp < 0) {
                current = current.getLeft();
            } else {
                current = current.getRight();
            }
        }
        return current;
    }

    // Mencari data Member berdasarkan nomor member (dipakai FiturMember)
    public Member search(String nomorMember) {
        NodeMember hasil = cariNode(nomorMember);
        if (hasil == null) {
            return null;
        }
        return hasil.getData();
    }

    // Menonaktifkan status member (dipakai FiturMember)
    public boolean nonaktifkanMember(String nomorMember) {
        Member member = search(nomorMember);
        if (member == null || !member.isStatusAktif()) {
            return false;
        }
        member.setStatusAktif(false);
        return true;
    }

    // Menambahkan member baru ke BST (iteratif dengan while)
    public boolean insert(Member member) {
        if (member == null || member.getNomorMember() == null || member.getNomorMember().trim().isEmpty()) {
            return false;
        }

        String key = member.getNomorMember().trim();
        NodeMember baru = new NodeMember(key, member);

        if (root == null) {
            root = baru;
            return true;
        }

        NodeMember current = root;
        NodeMember parent = null;
        boolean duplikat = false;

        while (current != null && !duplikat) {
            parent = current;
            int cmp = key.compareToIgnoreCase(current.getKey());
            if (cmp == 0) {
                duplikat = true;
            } else if (cmp < 0) {
                current = current.getLeft();
            } else {
                current = current.getRight();
            }
        }

        if (duplikat) {
            return false;
        }

        if (key.compareToIgnoreCase(parent.getKey()) < 0) {
            parent.setLeft(baru);
        } else {
            parent.setRight(baru);
        }
        return true;
    }

    // Menghapus node member dari BST berdasarkan nomor member
    public boolean hapus(String nomorMember) {
        if (cariNode(nomorMember) == null) {
            return false;
        }
        root = hapusRekursif(root, nomorMember.trim());
        return true;
    }

    // Rekursi hapus untuk kasus daun, satu anak, dan dua anak
    private NodeMember hapusRekursif(NodeMember node, String key) {
        if (node == null) {
            return null;
        }

        int cmp = key.compareToIgnoreCase(node.getKey());
        if (cmp < 0) {
            node.setLeft(hapusRekursif(node.getLeft(), key));
            return node;
        }
        if (cmp > 0) {
            node.setRight(hapusRekursif(node.getRight(), key));
            return node;
        }

        // Kasus 1 (daun) dan Kasus 2 (satu anak)
        if (node.getLeft() == null) {
            return node.getRight();
        }
        if (node.getRight() == null) {
            return node.getLeft();
        }

        // Kasus 3 (dua anak): ganti dengan node terkecil di subtree kanan
        NodeMember pengganti = cariNodeMin(node.getRight());
        node.setKey(pengganti.getKey());
        node.setData(pengganti.getData());
        node.setRight(hapusRekursif(node.getRight(), pengganti.getKey()));
        return node;
    }

    // Traversal in-order: kiri - akar - kanan
    public void inOrder() {
        if (root == null) {
            System.out.println("(BST kosong)");
            return;
        }
        inOrderRekursif(root);
    }

    private void inOrderRekursif(NodeMember node) {
        if (node != null) {
            inOrderRekursif(node.getLeft());
            cetakNode(node);
            inOrderRekursif(node.getRight());
        }
    }

    // Traversal pre-order: akar - kiri - kanan
    public void preOrder() {
        if (root == null) {
            System.out.println("(BST kosong)");
            return;
        }
        preOrderRekursif(root);
    }

    private void preOrderRekursif(NodeMember node) {
        if (node != null) {
            cetakNode(node);
            preOrderRekursif(node.getLeft());
            preOrderRekursif(node.getRight());
        }
    }

    // Traversal post-order: kiri - kanan - akar
    public void postOrder() {
        if (root == null) {
            System.out.println("(BST kosong)");
            return;
        }
        postOrderRekursif(root);
    }

    private void postOrderRekursif(NodeMember node) {
        if (node != null) {
            postOrderRekursif(node.getLeft());
            postOrderRekursif(node.getRight());
            cetakNode(node);
        }
    }

    // Menampilkan satu baris data member
    private void cetakNode(NodeMember node) {
        Member data = node.getData();
        String status = "Nonaktif";
        if (data.isStatusAktif()) {
            status = "Aktif";
        }
        System.out.println(
            data.getNomorMember()
            + " | " + data.getNama()
            + " | Paket: " + data.getJenisPaket()
            + " | Masa Aktif: " + data.getMasaAktif()
            + " | Status: " + status
        );
    }

    // Mengambil member dengan key terkecil (iteratif dengan while)
    public Member cariMin() {
        if (root == null) {
            return null;
        }
        return cariNodeMin(root).getData();
    }

    // Mencari node paling kiri pada subtree
    private NodeMember cariNodeMin(NodeMember node) {
        NodeMember current = node;
        while (current.getLeft() != null) {
            current = current.getLeft();
        }
        return current;
    }

    // Mengambil member dengan key terbesar (iteratif dengan while)
    public Member cariMax() {
        if (root == null) {
            return null;
        }
        NodeMember current = root;
        while (current.getRight() != null) {
            current = current.getRight();
        }
        return current.getData();
    }

    // Menghitung tinggi pohon (kosong = 0, satu node = 1)
    public int tinggi() {
        return tinggiRekursif(root);
    }

    private int tinggiRekursif(NodeMember node) {
        if (node == null) {
            return 0;
        }
        int kiri = tinggiRekursif(node.getLeft());
        int kanan = tinggiRekursif(node.getRight());
        if (kiri > kanan) {
            return kiri + 1;
        }
        return kanan + 1;
    }

    // Menghitung total node di BST
    public int jumlahNode() {
        return jumlahNodeRekursif(root);
    }

    private int jumlahNodeRekursif(NodeMember node) {
        if (node == null) {
            return 0;
        }
        return 1 + jumlahNodeRekursif(node.getLeft()) + jumlahNodeRekursif(node.getRight());
    }
}