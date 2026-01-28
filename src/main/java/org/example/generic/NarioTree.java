package org.example.generic;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

/**
 * BinaryTree
 *
 * @author Marcos Quispe
 * @since 1.0
 */
public class NarioTree<T> implements TNPrint{

    @Getter
    @Setter
    private Node<T> root;

    @Getter
    private int size;

    @Getter
    private int degree;

    public NarioTree() {
        root = null;
        size = 0;
    }

    public NarioTree(T value) {
        root = new Node(value);
        size = 1;
        degree = 0;

    }

    public NarioTree(Node<T> root) {
        this.root = root;
    }

    public void putChildren(T valueParent, T... children) {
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


    //Retorna lista de  hijos del root y elimina los hijos del nodo root
    //Saca todos los hijos de la raiz, los almanacena en una lista y los desenlaza de la raiz
    public List<Node<T>> removeAndGetChildrenFromRoot() {
        if (root == null) {
            return new ArrayList<>(0);
        }

        List<Node<T>> children = root.getChildren();
        root.setChildren(new ArrayList<>(0));

        return children;
    }

    public void updateDegree() {
        degree = depth(root) - 1;
    }

    public int depth(Node<T> node) {
        if (node == null) {
            return 0;
        }

        if (node.isLeaf()) {
            return 1;
        }

        int max = 1;
        for (Node<T> child : node.getChildren()) {
            max = Math.max(max, depth(child));
        }

        return max + 1;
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

        TNPrintUtil.print(t);
        System.out.println();

        t.updateDegree();
        System.out.println("Degree:" + t.getDegree());
        List<Node> children = t.removeAndGetChildrenFromRoot();

        System.out.println(children);
        System.out.println();

//        t = new NarioTree("1");
//        t.putChildren("1", "10", "20", "30");
//        t.putChildren("10", "11", "14", "17");
//        t.putChildren("30", "33", "39");
//        t.print(t.root);
    }
}

