package org.example.trie;

import org.example.trie.print.TNPrint;
import org.example.trie.print.TNPrintUtil;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.IllegalFormatCodePointException;
import java.util.LinkedList;
import java.util.List;

/**
 * BinaryTree
 *
 * @author Marcos Quispe
 * @since 1.0
 */
public class Trie implements TNPrint {

    @Getter
    @Setter
    private Node root;

    @Getter
    private int size;

    public Trie() {
        root = new Node('#');
        size = 1;
    }

    public Node getNode(char valueToSearch, Node node) {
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

    public void insert(String word) {
        Node node = root;
        for (int i = 0; i < word.length(); i++) {
            int pos = (int) word.charAt(i) - 65;
            if (node.getChildren()[pos] == null) {
                node.getChildren()[pos] = new Node(word.charAt(i));
                size++;
            }
            node = node.getChildren()[pos];
        }
        node.setChecked(true);
    }

    public void insert(String... words) {
        for (String word : words) {
            insert(word);
        }
    }

    public void print(Node node) {
        if (node == null)
            return;

        System.out.println(node);
        for (Node child : node.getChildren()) {
            print(child);
        }
    }

    public int countWords(Node node) {
        if (node.isLeaf()) {
            return 1;
        }
        int result = node.isChecked() ? 1 : 0;
        for (Node child : node.getChildren()) {
            if (child != null) {
                result += countWords(child);
            }
        }

        return result;
    }


    public int wordsByPrefix(String prefix) {
        Node node = root;
        for (int i = 0; i < prefix.length(); i++) {
            int pos = prefix.charAt(i) - 'A';
            if (node.getChildren()[pos] == null) {
                return 0;
            }
            node = node.getChildren()[pos];
        }


        return countWords(node);
    }


    public boolean existWordP(String word) {
        if (wordsByPrefix(word) >= 1) {
            return true;
        }
        return false;
    }


    public boolean existWord(String word) {
        Node node = root;
        for (int i = 0; i < word.length(); i++) {
            int pos = word.charAt(i) - 'A';
            if (node.getChildren()[pos] == null) {
                return false;
            }
            node = node.getChildren()[pos];

        }
        return true;
    }


    public void delete1(String word) {
        Node node = root;
        List<Node> aux = new ArrayList<>();

        // se guardan nodos
        for (int i = 0; i < word.length(); i++) {
            int pos = word.charAt(i) - 'A';
            if (node.getChildren()[pos] == null) {
                return;
            }
            node = node.getChildren()[pos];
            aux.add(node);
        }


        node.setChecked(false);

        // Recorrer de atrás hacia adelante para eliminar nodos huérfanos
        for (int i = word.length() - 1; i >= 0; i--) {
            Node actual = aux.get(i);
            if (actual.isLeaf() && !actual.isChecked()) {
                // Eliminamos el nodo de su padre
                Node parent = (i == 0) ? root : aux.get(i - 1);
                int pos = actual.getValue() - 'A';
                parent.getChildren()[pos] = null;
            } else {
                break;
            }
        }
    }


    public List<String> getPrefijos() {
        List<String> prefijos = new ArrayList<>();
        getPrefijosRec(root, prefijos, "");
        return prefijos;
    }


    private void getPrefijosRec(Node node, List<String> pref, String palabraAnalizar) {
        if (node == null) return;

        //Exc
        if (node.getValue() != '#')
            palabraAnalizar += node.getValue();

        int tieneHijos = 0;
        for (Node child : node.getChildren()) {
            if (child != null)
                tieneHijos++;
        }

        if (tieneHijos > 1 && node != root) {
            pref.add(palabraAnalizar);
        }

        for (Node child : node.getChildren()) {
            if (child != null)
                getPrefijosRec(child, pref, palabraAnalizar);
        }
    }

    public List<String> palabras() {
        List<String> palabras = new ArrayList<>();
        palabrasRec(root, palabras, "");
        return palabras;
    }

    public void palabrasRec(Node node, List<String> palabras, String palabraAnalizar) {
        if (node == null) return;

        if (node.getValue() != '#') {
            palabraAnalizar += node.getValue();
        }

        if (node.isChecked()) {
            palabras.add(palabraAnalizar);
        }

        for (Node child : node.getChildren()) {
            if (child != null) {
                palabrasRec(child, palabras, palabraAnalizar);

            }

        }
    }

    public List<String> palabrasPrefijo(String prefijo) {
        List<String> palabras = new ArrayList<>();
        Node node = root;

        // Paso 1: avanzar hasta el nodo que representa el prefijo
        for (int i = 0; i < prefijo.length(); i++) {
            int pos = prefijo.charAt(i) - 'A';
            if (node.getChildren()[pos] == null) {
                return palabras;
            }
            node = node.getChildren()[pos];
        }

        // Paso 2: desde ese nodo, recolectar todas las palabras completas
        recolectarPalabras(node, prefijo, palabras);

        return palabras;
    }


    private void recolectarPalabras(Node node, String actual, List<String> lista) {
        if (node == null) return;

        if (node.isChecked()) {
            lista.add(actual);
        }

        for (Node child : node.getChildren()) {
            if (child != null) {
                recolectarPalabras(child, actual + child.getValue(), lista);
            }
        }
    }

    public String contar() {
        String prefijo = "";
        Node node = root;

        while (true) {
            Node unicoHijo = null;
            int contadorHijos = 0;

            // contar hijos no nulos y guardar el único si existe
            for (Node child : node.getChildren()) {
                if (child != null) {
                    contadorHijos++;
                    unicoHijo = child;
                }
            }

            // detener si hay más de un hijo o si el nodo marca fin de palabra
            if (contadorHijos != 1 || node.isChecked()) {
                break;
            }

            // agregar el carácter del único hijo
            prefijo = prefijo + unicoHijo.getValue();

            // avanzar al siguiente nodo
            node = unicoHijo;
        }

        return prefijo;
    }

    public String palabraMasLarga() {
        return palabraMasLargaRec(root, "", "");
    }

    private String palabraMasLargaRec(Node node, String actual, String masLarga) {
        if (node == null) return masLarga;

        // armar palabra actual
        if (node.getValue() != '#') {
            actual += node.getValue();
        }

        // si es palabra completa y es más larga que la anterior, actualizar
        if (node.isChecked() && actual.length() > masLarga.length()) {
            masLarga = actual;
        }

        // recorrer los hijos
        for (Node child : node.getChildren()) {
            if (child != null) {
                masLarga = palabraMasLargaRec(child, actual, masLarga);
            }
        }

        return masLarga;
    }




    public static void main(String[] args) {
        Trie t;

        t = new Trie();
        //  t.insert("DEDO", "DEBER", "DEBAJO", "PAR", "PRADE", "DE", "YA", "YATE");
//        System.out.println((int)'A'); // 65
        //System.out.println(t.countWords(t.root));
//        System.out.println(t.wordsByPrefix("DE"));
//        System.out.println(t.existWordP("YA"));
        TNPrintUtil.print(t);


//        System.out.println("Existe:" + t.existWord("HOLA"));
        // t.delete1("DEDO");

        t.insert("DE", "DEBER", "DEDO", "DEBERAS", "DEBERIAS");
        // System.out.println(t.getPrefijos());

        //System.out.println(t.palabras());
        // System.out.println("Prefijo:" + t.wordsByPrefix("DE"));
        //System.out.println(t.palabrasPrefijo("DE"));
        System.out.println(t.contar());
        System.out.println(t.palabraMasLarga());

        TNPrintUtil.print(t);
    }
}
