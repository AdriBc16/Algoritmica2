package org.example.geometry.graph;


import org.example.geometry.Line;
import org.example.geometry.Point;
import lombok.Data;

/**
 * Arista
 *
 * @author Marcos Quispe
 * @since 1.0
 */
@Data
public class Edge {
    private Point source;
    private Point target;
    private Line line; // line delaunay
    private Double peso; // distance between points
    private boolean checked;


    public Edge(Point source, Point target, Line line) {
        this.source = source;
        this.target = target;
        this.line = line;
    }
    public Edge(Point source, Point target, Line line, boolean checked) {
        this.source = source;
        this.target = target;
        this.line = line;
        this.checked = checked;
    }
    public Edge(Integer posVSource, Integer posVTarget, Line line, Double peso) {
        this.source = source;
        this.target = target;
        this.line = line;
        this.peso = peso;
    }

    public void checkBI() {
        checked = true;
        for (Edge edge : target.getEdges()) {
            if (edge.getTarget().equals(source)) {
                edge.setChecked(true);
            }
        }
    }

    @Override
    public String toString() {
        return "Arista{" +
            "source=" + source.getName() +
            ", target=" + target.getName() +
            ", w=" + peso +
            ", marcado=" + checked +
            '}';
    }
}
