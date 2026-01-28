package org.example.fiboHeap;


import org.example.generic.NarioTree;
import org.example.generic.Node;
import org.example.generic.TNPrintUtil;
import lombok.Getter;
import lombok.Setter;


import java.util.LinkedList;
import java.util.List;

public class FiboHeap {
    @Getter
    private List<NarioTree<Integer>> trees;
    @Setter
    private NarioTree<Integer> minTree;

    public FiboHeap() {
        trees = new LinkedList<>();
        minTree = null;
    }

    public static FiboHeap createDefaultTest() {
        FiboHeap f = new FiboHeap();
        NarioTree<Integer> t;

        t = new NarioTree<>(15);
        t.updateDegree();
        f.getTrees().add(t);

        t = new NarioTree<>(27);
        t.putChildren(27, 35, 88, 42);
        t.putChildren(42, 70, 67);
        t.updateDegree();
        f.getTrees().add(t);

        t = new NarioTree<>(33);
        t.putChildren(33, 45);
        t.updateDegree();
        f.getTrees().add(t);

        t = new NarioTree<>(13);
        t.putChildren(13, 22, 46);
        t.putChildren(46, 52);
        t.updateDegree();
        f.getTrees().add(t);
        f.setMinTree(t);

        t = new NarioTree<>(18);
        t.putChildren(18, 76);
        t.updateDegree();
        f.getTrees().add(t);

        return f;
    }

    public void insert(Integer value) {
        NarioTree<Integer> t = new NarioTree<>(value);
        trees.add(t);
        if (minTree == null || value < minTree.getRoot().getValue())
            minTree = t;
    }

    public Integer getMin() {
        if (minTree == null)
            return null;
        return minTree.getRoot().getValue();
    }

    //
    public Integer extractMin() {
        if (minTree == null)
            return null;
        Integer result = minTree.getRoot().getValue();

        //Eliminacion del nodo con menor valor
        List<Node<Integer>> children = minTree.removeAndGetChildrenFromRoot();
        for (Node<Integer> child : children) {
            NarioTree<Integer> t = new NarioTree<>(child);
            t.updateDegree();
            trees.add(t);
        }
        trees.remove(minTree);
        minTree = null;

        // Reestructuracion
        cleanUp();

        return result;
    }

    private void cleanUp() {
        NarioTree<Integer>[] array = new NarioTree[trees.size() * 2];
        for (NarioTree<Integer> t : trees) {
            //Si el espacio en el arreglo no esta ocupado se le agrega al arreglo
            if (array[t.getDegree()] == null) {
                array[t.getDegree()] = t;
            } else {
                //Lo almacena en una variable
                int degreePrev = t.getDegree();
                //Y hace el mergue, es decir junta los dos arboles
                NarioTree<Integer> tm = mergeTrees(array[degreePrev], t);

                //Actualiza el grado
                tm.updateDegree();

                //Elimina los elementos en esa posicion por que el grado ya no es el mismo
                array[degreePrev] = null;

                //Recorre la lista mientras tenga espacio
                while (array[tm.getDegree()] != null) {
                    //Tm es el treemerge osea obtiene el grado de el arbol hecho merge
                    degreePrev = tm.getDegree();
                    //Hace lo mismo hasta que pille una posicion nula
                    tm = mergeTrees(array[tm.getDegree()], tm);
                    tm.updateDegree();
                    array[degreePrev] = null;
                }

                //Actualiza la posicion del array.
                array[tm.getDegree()] = tm;
            }
        }
        //Elimina todos los arboles almacenados antes del mergue
        trees.clear();

        //Recorre el arreglo con los arboles mergue y crea un nuevo arbol
        for (NarioTree<Integer> t : array) {
            if (t != null)
                trees.add(t);
        }

        actualizarPunteroMinimo();
    }

    //Recibe los dos arboles
    private NarioTree<Integer> mergeTrees(NarioTree<Integer> t1, NarioTree<Integer> t2) {
        //Si el valor de la raiz es menor que la raiz del 2do , agrega la raiz al arbol
        if (t1.getRoot().getValue() < t2.getRoot().getValue()) {
            t1.getRoot().getChildren().add(t2.getRoot());
            return t1;
        }
        //Si no agrega la raiz 1 en el arbol 2
        t2.getRoot().getChildren().add(t1.getRoot());
        return t2;
    }


    public void print() {
        actualizarPunteroMinimo();
        for (NarioTree<Integer> t : trees) {
            TNPrintUtil.print(t);
        }
        System.out.println("minTree: " + (minTree != null ? minTree.getRoot().getValue() : null));
    }


    public void actualizarPunteroMinimo() {
        if (trees.isEmpty()) {
            minTree = null;
            return;
        }
        NarioTree<Integer> minimo = trees.get(0);
        for (NarioTree<Integer> t : trees) {
            if (t.getRoot().getValue() < minimo.getRoot().getValue()) {
                minimo = t;
            }
        }
        minTree = minimo;
    }

    public int getMaxDegree() {
        if (trees.isEmpty()) {
            return 0;
        }
        int max = 0;
        for (NarioTree<Integer> t : trees) {
            if (t.getDegree() > max) {
                max = t.getDegree();
            }
        }
        return max;
    }

    public boolean cortarNodo(Integer n) {
        for (NarioTree<Integer> tree : new LinkedList<>(trees)) { // evitamos ConcurrentModification
            if (cortarNodoRec(tree.getRoot(), null, n, tree)) {
                actualizarPunteroMinimo();
                return true;
            }
        }
        return false;
    }

    private boolean cortarNodoRec(Node<Integer> nodo, Node<Integer> padre, Integer valor, NarioTree<Integer> arbolRaiz) {
        if (nodo == null) return false;

        //evaluamos el nodo y vamos si es igual al valor que estamos ingresando
        if (nodo.getValue().equals(valor)) {
            //eliminamos la raiz del arbol
            trees.remove(arbolRaiz);


            // agregamos los hijos como arboles nuevos
            List<Node<Integer>> hijos = new LinkedList<>(nodo.getChildren());
            for (Node<Integer> hijo : hijos) {
                NarioTree<Integer> nuevo = new NarioTree<>(hijo);
                nuevo.updateDegree();
                trees.add(nuevo);
            }

            nodo.getChildren().clear();
            return true;
        }

        // Recorrer hijos
        for (Node<Integer> hijo : nodo.getChildren()) {
            if (cortarNodoRec(hijo, nodo, valor, arbolRaiz)) {
                return true;
            }
        }

        return false;
    }

    public Node<Integer> getMinRoot() {
        return minTree != null ? minTree.getRoot() : null;
    }


    public static void main(String[] args) {
        FiboHeap f = createDefaultTest();

        //f.print();
        //TNPrintUtil.prinT((List)f.getTrees());
        TNPrintUtil.print1((List) f.getTrees());
        System.out.println();
        System.out.println("-------");
//        f.extractMin();
//        TNPrintUtil.print1((List)f.getTrees());

        f.cortarNodo(42);
        System.out.println("MaxDegree: " + f.getMaxDegree());
        TNPrintUtil.print1((List) f.getTrees());
        System.out.println("minTree: " + (f.getMin() != null ? f.getMinRoot().getValue() : null));

    }
}