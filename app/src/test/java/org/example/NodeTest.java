package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class NodeTest {
    @Test
    void newNodeStoresDataAndHasNoChildren() {
        Squirrel s = new Squirrel("Acorn");
        Node<Squirrel> node = new Node<>(s);
        assertSame(s, node.getData());
        assertNull(node.left());
        assertNull(node.right());
        assertTrue(node.isLeaf());
    }

    @Test
    void canAttachLeftChild() {
        Node<Squirrel> root = new Node<>(new Squirrel("Root"));
        Node<Squirrel> child = new Node<>(new Squirrel("Left"));
        root.attachLeft(child);
        assertSame(child, root.left());
        assertNull(root.right());
        assertFalse(root.isLeaf());
    }

    @Test
    void canAttachRightChild() {
        Node<Squirrel> root = new Node<>(new Squirrel("Root"));
        Squirrel s = new Squirrel("Right");
        Node<Squirrel> child = root.attachRight(s);
        assertSame(child, root.right());
        assertSame(s, root.right().getData());
        assertNull(root.left());
    }

    @Test
    void canTraverseFromRootToLeaves() {
        Node<Squirrel> root = new Node<>(new Squirrel("A"));
        root.attachLeft(new Squirrel("B")).attachRight(new Squirrel("C"));
        assertEquals("C", root.left().right().getData().getName());
        assertTrue(root.left().right().isLeaf());
    }

    @Test
    void nodesAreGeneric() {
        Node<String> node = new Node<>("hello");
        node.attachLeft("world");
        assertEquals("world", node.left().getData());
    }
}
