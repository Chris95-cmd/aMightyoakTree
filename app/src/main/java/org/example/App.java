package org.example;

public class App {
    public static void main(String[] args) {
        Node<Squirrel> root = new Node<>(new Squirrel("Acorn"));
        Node<Squirrel> left = root.attachLeft(new Squirrel("Hazel"));
        Node<Squirrel> right = root.attachRight(new Squirrel("Pecan"));

        left.attachLeft(new Squirrel("Chestnut"));
        left.attachRight(new Squirrel("Walnut"));
        right.attachRight(new Squirrel("Almond"));

        System.out.println("Root: " + root.getData());
        System.out.println("Root's left child: " + root.left().getData());
        System.out.println("Root's right child: " + root.right().getData());
        System.out.println("Left-left grandchild: " + root.left().left().getData());
        System.out.println("Left-right grandchild: " + root.left().right().getData());
        System.out.println("Right-right grandchild: " + root.right().right().getData());
        System.out.println("Right-left grandchild: " + root.right().left());

        System.out.println();
        System.out.println("Full tree:");
        print(root, 0);
    }
    private static void print(Node<Squirrel> node, int depth) {
        if (node == null) {
            return;
        }
        System.out.println("  ".repeat(depth) + node.getData());
        print(node.left(), depth + 1);
        print(node.right(), depth + 1);
    }
}
