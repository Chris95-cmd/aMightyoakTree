package org.example;

public class Node<T> {
    private T data;
    private Node<T> left;
    private Node<T> right;

    public Node(T data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public Node<T> left() {
        return left;
    }

    public Node<T> right() {
        return right;
    }

    public void attachLeft(Node<T> child) {
        this.left = child;
    }

    public void attachRight(Node<T> child) {
        this.right = child;
    }

    public Node<T> attachLeft(T data) {
        Node<T> child = new Node<>(data);
        this.left = child;
        return child;
    }

    public Node<T> attachRight(T data) {
        Node<T> child = new Node<>(data);
        this.right = child;
        return child;
    }

    public boolean isLeaf() {
        return left == null && right == null;
    }
}