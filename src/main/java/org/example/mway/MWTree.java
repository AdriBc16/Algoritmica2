package org.example.mway;

import lombok.Getter;

/**
 * MWTree
 *
 * @author Marcos Quispe
 * @since 1.0
 */
public class MWTree implements TMWPrint {

    @Getter
    private Node root; //raiz

    private int m; // cantidad de vias (los || )

    private int size; // cantidad nodos

    public MWTree(int m) {
        this.m = m;
    }

    public void insertAll(Integer... values) {
        for (Integer value : values) {
            insert(value);
        }
    }

    public void insert(Integer value) {
        if (root == null) {
            root = new Node(m, value);
            size++;
            return;
        }

        Node node = root;
        while (node != null) {
            if (!node.isFullValues()) { // hay campo
                insertSorted(node, value);
                break;
            } else {
                int nroVia = m - 1;
                for (int i = 0; i < m - 1; i++) {
                    if (value < node.getValue(i)) {
                        nroVia = i;
                        break;
                    }
                }
                if (node.getWay(nroVia) == null) {
                    node.setWay(nroVia, new Node(m, value));
                    size++;
                    return;
                }
                node = node.getWay(nroVia);
            }
        }
    }

    private void insertSorted(Node node, int value) {
        for (int i = 0; i < m - 1; i++) {
            if (node.getValue(i) == null) {
                node.setValue(i, value);
                for (int j = i; j > 0; j--) {
                    if (node.getValue(j) < node.getValue(j - 1)) {
                        Integer aux = node.getValue(j);
                        node.setValue(j, node.getValue(j - 1));
                        node.setValue(j - 1, aux);
                    }
                }
                return;
            }
        }
    }

    public void print(Node node) {
        if (node == null)
            return;

        System.out.println(node.getValueToPrint());
        for (int i = 0; i < m; i++) {
            print(node.getWay(i));
        }
    }

    public int sumValues(Node node) {
        if (node == null)
            return 0;
        if (node.isLeaf())
            return node.sumValues();

        int result = node.sumValues();
        for (int i = 0; i < m; i++) {
            result += sumValues(node.getWay(i));
        }
        return result;
    }

    public int getSize(Node node) {
        if (node == null)
            return 0;
        if (node.isLeaf())
            return 1;

        int result = 1;
        for (int i = 0; i < m; i++) {
            result += getSize(node.getWay(i));
        }
        return result;
    }


    public Node getNode(int value) {
        Node node = root;

        while (node != null) {
            for (int i = 0; i < m - 1; i++) {
                Integer current = node.getValue(i);
                if (current != null && current == value) {
                    return node;
                }
            }


            int nroVia = m - 1;
            for (int i = 0; i < m - 1; i++) {
                Integer current = node.getValue(i);
                if (current != null && value < current) {
                    nroVia = i;
                    break;
                }
            }


            node = node.getWay(nroVia);
        }

        return null;
    }


    public int max(Node node) {
        if (node == null)
            return 0;
        if (node.isLeaf())
            return node.max();

        int result = node.max();
        for (int i = 0; i < m; i++) {
            result = max(node.getWay(i));
        }
        return result;
    }


    public boolean sameFather(Node node, Integer v1, Integer v2) {
        if (node == null) {
            return false;
        }

        boolean flagv1 = false;
        boolean flagv2 = false;
        for (int i = 0; i < m; i++) {
            Node child = node.getWay(i);
            if (child != null) {
                for (int j = 0; j < m - 1; j++) {
                    Integer hijo = child.getValue(j);
                    if (hijo != null) {
                        if (hijo.equals(v1)) {
                            flagv1 = true;
                        }
                        if (hijo.equals(v2)) {
                            flagv2 = true;
                        }
                    }
                }

                if (flagv1 && flagv2) {
                    return true;
                }

                if (sameFather(child, v1, v2)) {
                    return true;
                }
            }
        }

        return false;
    }


    private void deleteLeaves(Node node) {
        if (node == null) return;

        if (root == null) return;

        for (int i = 0; i < m; i++) {
            Node child = node.getWay(i);
            if (child != null) {
                if (child.isLeaf()) {
                    // Si el hijo es hoja, lo eliminamos
                    node.setWay(i, null);
                } else {
                    // Si no es hoja, seguimos bajando
                    deleteLeaves(child);
                }
            }
        }
    }


    public boolean esLineal(Node node) {
        if (node == null) {
            return true;
        }

        int hijosNoNulos = 0;
        Node unicoHijo = null;


        for (int i = 0; i < m; i++) {
            Node child = node.getWay(i);
            if (child != null) {
                hijosNoNulos++;
                unicoHijo = child;
            }
        }


        if (hijosNoNulos > 1) {
            return false;
        }


        if (unicoHijo != null) {
            return esLineal(unicoHijo);
        }

        return true;
    }


    public boolean existeNodoTodosPares(Node node) {
        if (node == null)
            return false;

        boolean pares = true;


        for (int i = 0; i < m - 1; i++) {
            Integer value = node.getValue(i);
            if (value != null) {
                if (value % 2 != 0) {
                    pares = false;
                    break;
                }
            }
        }


        if (pares)
            return true;


        for (int i = 0; i < m; i++) {
            if (existeNodoTodosPares(node.getWay(i)))
                return true;
        }

        return false;
    }

    public int hijos(Node node) {
        if (node == null) return 0;

        int cantidad = 0;

        for (int j = 0; j < m; j++) {
            Node child = node.getWay(j);
            if (child != null) {
                cantidad++;

                cantidad += hijos(child);
            }
        }

        return cantidad;
    }

    public int contarValores(Node node) {
        if (node == null) return 0;

        int total = 0;

        for (int i = 0; i < m; i++) {
            if (node.getValue(i) != null) {
                total++;
            }
        }

        for (int j = 0; j < m; j++) {
            Node child = node.getWay(j);
            total += contarValores(child);
        }


        return total;
    }

    public void prueba(Node node){
        for (int i = 0; i <= m; i++) {
            Node child = node.getWay(i);
            System.out.println(i + ": " + child);
        }

        for (int j = 0; j < m; j++) {
            Node child = node.getWay(j);
            if(child != null){
                prueba(child);
            }

        }
    }


    public int contarHojas(Node node){
        if(node == null) return 0;

        if(node.isLeaf()){
            return 1;
        }

        int total = 0;

        for (int i = 0; i <= m; i++) {
            Node child = node.getWay(i);
            if(child != null){
                total += contarHojas(child);
            }
        }

        return total;
    }

    public boolean existe(Node node, int value) {
        if (node == null) return false;

        for (int i = 0; i < m - 1; i++) {
            Integer current = node.getValue(i);
            if (current != null && current == value) return true;
            if (current != null && value < current)
                return existe(node.getWay(i), value);
        }
        return existe(node.getWay(m - 1), value);
    }



    public static void main(String[] args) {
        MWTree t = new MWTree(3);
//        t.insertAll(40, 80, 10, 20, 70, 60, 90);
//
//        sumValues:
//        737, depth:4, sizeRecursivo:9 (nodos)
          t.insertAll(40, 80, 10, 20, 70, 60, 90, 45, 61 , 42, 84, 15, 47, 73, 100);
//        t.insertAll(10, 20, 30, 40, 50, 60);

//        sumValues:
//        295, depth:3, sizeRecursivo:4 (nodos)
//                t.insertAll(40, 80, 10, 20, 60, 70, 15);

//        t.print(t.root);
//        TMWPrintUtil.print(t);
//        System.out.println();
//        System.out.println("sumValues: " + t.sumValues(t.root));
//        System.out.println("Size: " + t.getSize(t.root));
//        System.out.println("GetNode: " + t.getNode(47));
//        System.out.println("Max: " + t.max(t.root));
//        System.out.println("SameFather: " + t.sameFather(t.root, 10, 20));
//        System.out.println("Es lineal:" + t.esLineal(t.root));
//        t.deleteLeaves(t.root);

       // t.insertAll(10, 25, 40, 13, 18, 22, 27, 33, 37, 28, 30, 31);
//        System.out.println("Boolean: " + t.existeNodoTodosPares(t.root));

//        System.out.println(t.hijos(t.root));
//        System.out.println(t.contarValores(t.root));
//        t.prueba(t.root);
//        System.out.println(t.contarHojas(t.root));
        System.out.println(t.existe(t.root,101));
        TMWPrintUtil.print(t);

    }
}
