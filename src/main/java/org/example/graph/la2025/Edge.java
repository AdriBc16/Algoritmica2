package org.example.graph.la2025;


import lombok.*;

/**
 * Arista
 *
 * @author Marcos Quispe
 * @since 1.0
 */
@Getter
@Setter
@ToString
@NoArgsConstructor
//@AllArgsConstructor
public class Edge {

    //Origen
    private Vertex source;

    //Destino
    private Vertex target;

    private boolean marcado;

    private Double weight;
    private Double ffweight;

    public boolean isValueTarget(String value) {
        return target.getValue().equalsIgnoreCase(value);
    }

    public Edge(Vertex source, Vertex target, Double weight) {
        this.target = target;
        this.source = source;
        this.weight = weight;
    }

    public void marcar(){
        marcado = true;
    }

    public void marcarBi(){
        marcado = true;
        for (Edge edge : target.getEdges() ) {
            if(edge.getTarget().equals(source)){
                edge.setMarcado(true);
            }
        }
    }


    public void desmarcarBI() {
        marcado = false;
        for (Edge edge : target.getEdges()) {
            if (edge.getTarget().equals(source)) {
                edge.setMarcado(false);
            }
        }
    }
    @Override
    public String toString() {
        return "Edge{" +
                "source=" + (source != null ? source.getValue() : null) +
                ", target=" + (target != null ? target.getValue() : null) +
                ", weight=" + weight +
                '}';
    }

}

