package org.example.generic;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Node
 *
 * @author Marcos Quispe
 * @since 1.0
 */
@Getter
@Setter
@AllArgsConstructor
public class Node<T> {

    private T value;
    private List<Node<T>> children;


    @Getter
    private String id; // solo para el print del docente
    @Getter @Setter
    private boolean viewed; // solo para el print del docente

    public Node(T value) {
        this.value = value;
        children = new ArrayList<>(0);
        this.id = UUID.randomUUID().toString();
    }

    public boolean isLeaf() {
        return children.isEmpty();
    }

    @Override
    public String toString() {
        String childrenStr = "";
        for (Node child : children) {
            childrenStr += child.getValue() + " ";
        }
        childrenStr = childrenStr.trim();
        return "Node{" +
                "value=" + value +
                ", children=[" + childrenStr + "]" +
                '}';
    }
}
