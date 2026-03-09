package org.example;

class Node {
    int key;
    Employee employee;
    int degree;
    Node parent;
    Node leftChild;
    Node rightSibling;

    public Node(int key) {
        this.key = key;
        this.employee = null;
        this.degree = 0;
        this.parent = null;
        this.leftChild = null;
        this.rightSibling = null;
    }

    public void LinkTree(Node other) {
        other.parent = this;
        other.rightSibling = leftChild;
        leftChild = other;
        degree++;
    }
}
