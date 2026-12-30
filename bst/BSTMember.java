package bst;

import model.Member;

public class BSTMember {
    private NodeMember root;

    public BSTMember() {
        this.root = null;
    }

    public NodeMember getRoot() {
        return root;
    }

    public boolean isEmpty() {
        return root == null;
    }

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

    public Member search(String nomorMember) {
        NodeMember hasil = cariNode(nomorMember);
        if (hasil == null) {
            return null;
        }
        return hasil.getData();
    }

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

    public void inOrder() {
        if (root == null) {
            System.out.println("(BST kosong)");
        } else {
            inOrderRekursif(root);
        }
    }

    private void inOrderRekursif(NodeMember node) {
        if (node != null) {
            inOrderRekursif(node.getLeft());
            cetakNode(node);
            inOrderRekursif(node.getRight());
        }
    }

    public void preOrder() {
        if (root == null) {
            System.out.println("(BST kosong)");
        } else {
            preOrderRekursif(root);
        }
    }

    private void preOrderRekursif(NodeMember node) {
        if (node != null) {
            cetakNode(node);
            preOrderRekursif(node.getLeft());
            preOrderRekursif(node.getRight());
        }
    }

    public void postOrder() {
        if (root == null) {
            System.out.println("(BST kosong)");
        } else {
            postOrderRekursif(root);
        }
    }

    private void postOrderRekursif(NodeMember node) {
        if (node != null) {
            postOrderRekursif(node.getLeft());
            postOrderRekursif(node.getRight());
            cetakNode(node);
        }
    }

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

    public Member cariMin() {
        if (root == null) {
            return null;
        }
        NodeMember nodeMin = cariNodeMin(root);
        return nodeMin.getData();
    }

    private NodeMember cariNodeMin(NodeMember node) {
        if (node.getLeft() == null) {
            return node;
        }
        return cariNodeMin(node.getLeft());
    }

    public Member cariMax() {
        if (root == null) {
            return null;
        }
        NodeMember nodeMax = cariNodeMax(root);
        return nodeMax.getData();
    }

    private NodeMember cariNodeMax(NodeMember node) {
        if (node.getRight() == null) {
            return node;
        }
        return cariNodeMax(node.getRight());
    }

    public int tinggi() {
        return tinggiRekursif(root);
    }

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
