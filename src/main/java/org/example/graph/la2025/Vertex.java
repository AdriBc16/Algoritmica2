package org.example.graph.la2025;


import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

/**
 * Vertice
 *
 * @author Marcos Quispe
 * @since 1.0
 */
@Getter
@Setter
@ToString
public class Vertex {

    private String value;

    private List<Edge> edges;

    private boolean marcado;

    // para Dijsktra
    private Double dijPesoAcumulado;
    private Vertex dijPredecesor;
    private int dijLongitudAcumulada;

    public Vertex(String value) {
        this.value = value;
        edges = new ArrayList<>();
    }

    public boolean existEdge(String valueTarget) {
        return edges.stream().map(Edge::getTarget).anyMatch(t -> t.getValue().equalsIgnoreCase(valueTarget));
    }

    public boolean equalValue(String value) {
        return this.value.equalsIgnoreCase(value);
    }

    public void setDijkstraValues(Double pesoAcumulado, Vertex predecesor, int longitudAcumulada) {
        this.dijPesoAcumulado = pesoAcumulado;
        this.dijPredecesor = predecesor;
        this.dijLongitudAcumulada = longitudAcumulada;
    }
}

