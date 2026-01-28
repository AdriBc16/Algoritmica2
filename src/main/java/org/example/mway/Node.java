package org.example.mway;


import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Arrays;
import java.util.UUID;

/**
 * mways
 *
 * @author Marcos Quispe
 * @since 1.0
 */
@ToString
public class Node {

    private Integer[] values; // los valores de los nodos

    private Node[] ways; // cantidad de valores entre las vias (m)

    @Getter
    private String id; // solo para el print del docente
    @Getter
    @Setter
    private boolean viewed; // solo para el print del docente

    public Node(int m) {
        this.ways = new Node[m];
        this.values = new Integer[m - 1];

        this.id = UUID.randomUUID().toString(); // agregar esta linea
    }

    public Node(int m, Integer firstValue) {
        this.ways = new Node[m];
        this.values = new Integer[m - 1];
        values[0] = firstValue;

        this.id = UUID.randomUUID().toString(); // agregar esta linea
    }

    public int getM() {
        return ways.length;
    }

    public Integer getValue(int pos) {
        if (pos > -1 && pos < values.length)
            return values[pos];
        return null;
    }

    public void setValue(int pos, Integer value) {
        if (pos > -1 && pos < values.length)
            values[pos] = value;
    }

    public Node getWay(int pos) {
        if (pos > -1 && pos < ways.length)
            return ways[pos];
        return null;
    }

    public void setWay(int pos, Node way) {
        if (pos > -1 && pos < ways.length)
            ways[pos] = way;
    }

    public boolean isLeaf() {
        return Arrays.stream(ways).allMatch(x -> x == null);
    }

    public boolean isFullValues() {
        return Arrays.stream(values).allMatch(x -> x != null);
    }

    public int getChildrenLenght() {
        return (int) Arrays.stream(ways).filter(x -> x != null).count();
    }

    public int sumValues() {
        return Arrays.stream(values).filter(x -> x != null).mapToInt(Integer::intValue).sum();
        //return Arrays.stream(values).filter(x -> x != null).reduce(0, Integer::sum);
    }

    public int max() {
        return Arrays.stream(values).filter(x -> x != null).mapToInt(Integer::intValue).max().orElse(0);
    }

    public String getValueToPrint() {
        String result = ways[0] != null ? "‖" : "|";
        for (int i = 0; i < values.length; i++) {
            result += (values[i] != null ? values[i] : "_")
                    + (ways[i + 1] != null ? "‖" : "|");
        }
        return result;
    }
}

