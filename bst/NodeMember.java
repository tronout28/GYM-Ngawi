package bst;

import model.Member;

public class NodeMember {

    private String key;
    private Member data;
    private NodeMember left;
    private NodeMember right;

    // Membuat node baru dengan key nomor member dan data Member
    public NodeMember(String key, Member data) {
        this.key = key;
        this.data = data;
        this.left = null;
        this.right = null;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public Member getData() {
        return data;
    }

    public void setData(Member data) {
        this.data = data;
    }

    public NodeMember getLeft() {
        return left;
    }

    public void setLeft(NodeMember left) {
        this.left = left;
    }

    public NodeMember getRight() {
        return right;
    }

    public void setRight(NodeMember right) {
        this.right = right;
    }
}