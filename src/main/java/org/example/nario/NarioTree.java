package org.example.nario;


import lombok.Getter;
import lombok.Setter;

/**
 * BinaryTree
 *
 * @author Marcos Quispe
 * @since 1.0
 */
public class NarioTree<T> {

    @Getter
    @Setter
    private Node<T> root;

    @Getter
    private int size;

    public NarioTree() {
        root = null;
        size = 0;
    }
    public NarioTree(T value) {
        root = new Node(value);
        size = 1;
    }

    public void putChildren(T valueParent, T ...children) {
        Node parent = getNode(valueParent, root);
        if (parent == null)
            return;
        for (T valueChild : children) {
            parent.getChildren().add(new Node(valueChild));
            size++;
        }
    }

    public Node<T> getNode(T valueToSearch, Node<T> node) {
        if (node == null)
            return null;
        if (node.getValue() == valueToSearch)
            return node;

        for (Node child : node.getChildren()) {
            Node aux = getNode(valueToSearch, child);
            if (aux != null)
                return aux;
        }
        return null;
    }

    public void print(Node<T> node) {
        if (node == null)
            return;

        System.out.println(node);
        for (Node<T> child : node.getChildren()) {
            print(child);
        }
    }

    public static void main(String[] args) {
        NarioTree t;

        t = new NarioTree(1);
        t.putChildren(1, 10, 20, 30);
        t.putChildren(10, 11, 14, 17);
        t.putChildren(30, 33, 39);
        t.print(t.root);
        System.out.println();

        t = new NarioTree("1");
        t.putChildren("1", "10", "20", "30");
        t.putChildren("10", "11", "14", "17");
        t.putChildren("30", "33", "39");
        t.print(t.root);
    }
}
