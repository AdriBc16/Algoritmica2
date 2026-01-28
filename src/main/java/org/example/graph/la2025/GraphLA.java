package org.example.graph.la2025;


import org.example.generic.NarioTree;

import java.util.*;

/**
 * GraphLA3
 *
 * @author Marcos Quispe
 * @since 1.0
 */
public class GraphLA {

    private List<Vertex> vertices;

    public GraphLA() {
        vertices = new ArrayList<>();
    }

    private void explicacionEstructura() {
        // EXPLICACION ESTRUCTURA GRAFO
        // vertices                                         Lista
        // vertices.get(0)                                  Vertice
        // vertices.get(0).getValue()                       String
        // vertices.get(0).getEdges()                       Lista de aristas
        // vertices.get(0).getEdges().get(1)                Arista
        // vertices.get(0).getEdges().get(1).getTarget()    Vertice
        // vertices.get(0).getEdges().get(1).getWeight()    Double

        // iterando los vertices
        // cantidadVertices define la cantidad de vertices en el grafo
        for (Vertex v : vertices) {
            String value = v.getValue();
            System.out.println(value);
        }

        // iterando las aristas del Vertice en la posicion 0
        for (Edge edge : vertices.get(0).getEdges()) {
            System.out.println(edge.getTarget().getValue());
        }

        // iterando los vertices
        for (Vertex v : vertices) {
            // iterando las aristas para cada vertice
            for (Edge edge : v.getEdges()) {

            }
        }

    }

    public int getCantVertices() {
        return vertices.size();
    }

    public Vertex getVertex(int pos) {
        return vertices.get(pos);
    }

    public void marcar(int pos) {
        vertices.get(pos).setMarcado(true);
    }

    public boolean existVertice(String value) {
        return vertices.stream().anyMatch(v -> v.equalValue(value));
    }

    public void addVertices(String... vertices) {
        for (String vertex : vertices) {
            addVertice(vertex);
        }
    }

    public void addVertice(String value) {
        if (!existVertice(value)) vertices.add(new Vertex(value));
    }

    public boolean existArista(String vSource, String vTarget) {
        Vertex source = getVertex(vSource);
        Vertex target = getVertex(vTarget);
        if (source == null || target == null) {
            System.err.println("ERROR: alguno de los vertices no fue encontrado vSource: " + vSource + " vTarget: " + vTarget);
            return false;
        }

        return source.existEdge(vTarget);
    }

    public void addAristas(String vOrigen, String... vDestinos) {
        for (String vDestino : vDestinos) {
            addArista(vOrigen, vDestino);
        }
    }

    public void addArista(String vOrigen, String vDestino) {
        addArista(vOrigen, vDestino, null);
    }

    public void addArista(String vSource, String vTarget, Double weight) {
        Vertex source = getVertex(vSource);
        Vertex target = getVertex(vTarget);
        if (source == null || target == null) {
            System.err.println("ERROR: alguno de los vertices no fue encontrado vSource: " + vSource + " vTarget: " + vTarget);
            return;
        }

        if (!source.existEdge(vTarget)) source.getEdges().add(new Edge(source, target, weight));
    }

    public void addAristasBI(String vSource, String... vTargets) {
        Vertex source = getVertex(vSource);
        if (source == null) {
            System.err.println("ERROR: el vertice vSource: " + vSource + " no fue encontrado");
            return;
        }
        for (String vTarget : vTargets) {
            Vertex target = getVertex(vTarget);
            if (target == null) {
                System.err.println("ERROR: el vertice vTarget: " + vTarget + " no fue encontrado");
                continue;
            }

            if (!source.existEdge(vTarget)) source.getEdges().add(new Edge(source, target, null));

            if (!target.existEdge(vSource)) target.getEdges().add(new Edge(target, source, null));
        }
    }

    public void addAristaBI(String vSource, String vTarget, Double weight) {
        Vertex source = getVertex(vSource);
        Vertex target = getVertex(vTarget);
        if (source == null || target == null) {
            System.err.println("ERROR: alguno de los vertices no fue encontrado vSource: " + vSource + " vTarget: " + vTarget);
            return;
        }

        if (!source.existEdge(vTarget)) source.getEdges().add(new Edge(source, target, weight));

        if (!target.existEdge(vSource)) target.getEdges().add(new Edge(target, source, weight));
    }

    public Vertex getVertex(String value) {
        return vertices.stream().filter(v -> v.equalValue(value)).findFirst().orElse(null);
    }

    public void deleteVertice(String value) {
        if (!existVertice(value)) {
            System.err.println("El vertice: " + value + " no se encuentra");
            return;
        }

        // eliminar aristas con destino igual a value
        for (Vertex v : vertices) {
            v.getEdges().removeIf(e -> e.isValueTarget(value));
        }

        // recorrer hacia atras desde posVerticeDelete + 1
        vertices.removeIf(v -> v.equalValue(value));
    }

    //Quienes lo apuntan
    public List<Vertex> aqsa(String value) {
        List<Vertex> result = new ArrayList<>();
        for (Vertex v : vertices) {
            for (Edge edge : v.getEdges()) {
                if (edge.isValueTarget(value)) {
                    result.add(v);
                    break;
                }
            }
        }
        return result;
    }

    public List<String> solitarios() {
        List<String> result = new ArrayList<>();
        for (Vertex v : vertices) {
            if (aqsa(v.getValue()).isEmpty()) {
                result.add(v.getValue());
            }
        }
        return result;
    }

    public boolean esGrafoNoDirigido() {
        for (Vertex v : vertices) {
            for (Edge edge : v.getEdges()) {
                //Creamos un vertice destino, no te olvides de hacer eso con otros metodos adri
                Vertex destino = edge.getTarget();

                // Verificamos si en el vértice destino existe la arista inversa
                boolean existeInversa = false;
                for (Edge edgeDestino : destino.getEdges()) {
                    if (edgeDestino.getTarget().equalValue(v.getValue())) {
                        existeInversa = true;
                        break;
                    }
                }

                // Si no existe la arista inversa, el grafo es dirigido
                if (!existeInversa) {
                    return false;
                }
            }
        }
        return true;
    }


    public void deleteBucles() {
        for (Vertex v : vertices) {

            //Lo elimina si la arista tiene el mismo destino que el source
            v.getEdges().removeIf(edge -> edge.isValueTarget(v.getValue()));
        }
    }


    public int countAristasBI() {
        int contador = 0;

        for (Vertex v : vertices) {
            for (Edge edge : v.getEdges()) {
                Vertex destino = edge.getTarget();

                // Verificamos si existe la arista inversa
                boolean existeInversa = destino.getEdges().stream().anyMatch(e -> e.getTarget().equalValue(v.getValue()));

                if (existeInversa) {
                    contador++;
                }
            }
        }


        return contador / 2;
    }


    public void desmarcarTodos() {
        vertices.forEach(v -> v.setMarcado(false));
    }

    private boolean estanTodosMarcados() {
        return vertices.stream().allMatch(Vertex::isMarcado);
    }

    public void dfs() {
        desmarcarTodos();
        for (Vertex v : vertices) {
            if (!v.isMarcado()) {
                System.out.println("dfs principal: " + v.getValue());
                dfs(v);
            }
        }
    }

    public void dfs(String value) {
        dfs(getVertex(value));
    }

    private void dfs(Vertex v) {
        v.setMarcado(true);
        for (Edge edge : v.getEdges()) {
            if (!edge.getTarget().isMarcado()) dfs(edge.getTarget());
        }
    }

    public boolean hayCamino(String valueU, String valueV) {
        desmarcarTodos();
        dfs(getVertex(valueU));
        return getVertex(valueV).isMarcado();
    }

    public void dfsConectados(Vertex v) {
        v.setMarcado(true);
        for (Edge edge : v.getEdges()) {
            if (!edge.getTarget().isMarcado()) dfsConectados(edge.getTarget());
        }

        for (Vertex w : aqsa(v.getValue())) {
            if (!w.isMarcado()) dfsConectados(w);
        }
    }

    // estanTodosConectados
    public boolean esConexo() {
        desmarcarTodos();
        dfsConectados(vertices.get(0));
        return estanTodosMarcados();
    }

    public boolean hayCircuito(String value) {
        Vertex source = getVertex(value);
        if (source == null) return false;

        desmarcarTodos();
        source.setMarcado(true);
        for (Edge edge : source.getEdges()) {
            if (hayCircuito(edge.getTarget(), source, 0)) return true;
        }
        return false;
    }

    private boolean hayCircuito(Vertex actual, Vertex source, int contador) {
        actual.setMarcado(true);
        contador = contador + 1;

        for (Edge edge : actual.getEdges()) {
            if (edge.isValueTarget(actual.getValue())) // bucle
                continue;

            if (edge.isValueTarget(source.getValue()) && contador + 1 >= 3) // circuito encontrado con mas de 2 aristas
                return true;

            if (!edge.getTarget().isMarcado())
                if (hayCircuito(edge.getTarget(), source, contador)) // recorrer adyacentes no marcados
                    return true;
        }
        return false;
    }

    public int caminoLargo(String vSource, String vTarget) {
        Vertex source = getVertex(vSource);
        Vertex target = getVertex(vTarget);
        if (source == null || target == null) return -1;

        desmarcarTodos();
        return dfsCaminoLargo(source, target, 0);
    }

    public int dfsCaminoLargo(Vertex actual, Vertex target, int contador) {
        if (actual.equalValue(target.getValue())) return contador;

        actual.setMarcado(true);
        int result = 0;
        for (Edge edge : actual.getEdges()) {
            if (!edge.getTarget().isMarcado()) {
                int caminoAdyacente = dfsCaminoLargo(edge.getTarget(), target, contador + 1);
                result = Math.max(result, caminoAdyacente);
                edge.getTarget().setMarcado(false);
            }
        }
        return result;
    }

    public Vertex getVConMenorPesoAcum() {
        Vertex result = null;
        Double pesoMinResult = Double.MAX_VALUE;
        for (Vertex v : vertices) {
            if (!v.isMarcado() && v.getDijPesoAcumulado() != null) {
                if (v.getDijPesoAcumulado() < pesoMinResult) {
                    pesoMinResult = v.getDijPesoAcumulado();
                    result = v;
                }
            }
        }
        return result;
    }

    public Double dijkstra(String vSource, String vTarget) {
        Vertex source = getVertex(vSource);
        Vertex target = getVertex(vTarget);
        if (source == null || target == null) return null;

        desmarcarTodos();
        source.setDijkstraValues(0d, null, 0);

        Vertex u = source;
        while (u != null) {
            for (Edge edge : u.getEdges()) {
                Vertex v = edge.getTarget();
                if (edge.getTarget().isMarcado()) continue;


                Double nuevoPesoAcum = u.getDijPesoAcumulado() + edge.getWeight();
                if (v.getDijPesoAcumulado() == null || nuevoPesoAcum < v.getDijPesoAcumulado()) {
                    v.setDijkstraValues(nuevoPesoAcum, u, u.getDijLongitudAcumulada() + 1);
                }
            }
            u.setMarcado(true);

            u = getVConMenorPesoAcum();
        }

        return target.getDijPesoAcumulado();
    }

    public void print() {
        String line;
        for (Vertex v : vertices) {
            String aristas = "";
            for (Edge edge : v.getEdges()) {
                aristas += (edge.isMarcado() ? " => " : " -> ") + edge.getTarget().getValue();
            }
            line = String.format("[%s]%s", v.getValue(), aristas);
            String dij = "[ , ]( )";
            if (v.getDijPesoAcumulado() != null) {
                String predecesor = " ";
                if (v.getDijPredecesor() != null) predecesor = v.getDijPredecesor().getValue();
                dij = String.format("[%s,%s](%s)", v.getDijPesoAcumulado(), predecesor, v.getDijLongitudAcumulada());
            }
            line = (v.isMarcado() ? "." : " ")
                    //+ dij
                    + line;
            System.out.println(line);
        }
    }


    public List<Edge> caminoMasPesado() {
        List<Edge> result = new ArrayList<>();
        Edge eMax = null;
        Vertex v = vertices.get(0);
        while (v != null) {
            for (Edge edge : v.getEdges()) {

                if (edge.getWeight() == 0) {
                    continue;
                }
                if (eMax == null) {
                    eMax = edge;
                }
                if (eMax.getWeight() < edge.getWeight()) {
                    eMax = edge;
                }
            }
            result.add(eMax);
            v = eMax != null ? eMax.getTarget() : null;
            eMax = null;
        }
        return result;
    }




    public List<Edge> caminoMasPesadorec(String source, String target) {
        if (source.equals(target))
            return new ArrayList<>();

        List<Edge> res = new ArrayList<>();
        Vertex v = getVertex(source);

        Double pesoMax = Double.MIN_VALUE;
        Edge masPesado = null;
        List<Edge> aux2 = null;
        List<Edge> res2 = new ArrayList<>();
        for (Edge edge : v.getEdges()) {
            if (edge.getWeight() == 0)
                continue;
            if (edge.getWeight().equals(pesoMax)) {
                aux2 = caminoMasPesadorec(edge.getTarget().getValue(), target);
                res2.addAll(aux2);
            }
            if (edge.getWeight() > pesoMax) {
                masPesado = edge;
                pesoMax = edge.getWeight();
            }
        }

        if (masPesado != null) {
            res.add(masPesado);
            List<Edge> aux = caminoMasPesadorec(masPesado.getTarget().getValue(), target);
            if (!aux.isEmpty() && aux.getLast().getTarget().getValue().equals(target)) {
                if (!aux.isEmpty()) {
                    res.addAll(aux);
                }
            } else {
                if (!res2.isEmpty()) {
                    res.addAll(res2);
                }
            }
        }

        return res;
    }

    //Metodos inge toma en cuenta camino con 0 y agarra el mayor camino
    private List<Edge> aristasMayorPesoRec(Vertex v, Vertex target) {
        if (v.getValue().equals(target.getValue()))
            return new ArrayList<>();

        if (v.getEdges().isEmpty())
            return null;

        List<Edge> edges = v.getEdges().stream()
                .sorted(Comparator.comparing(Edge::getFfweight).reversed())
                .toList();
        for (Edge edge : edges) {
            if (edge.getFfweight() == 0)
                continue;
            List<Edge> way = aristasMayorPesoRec(edge.getTarget(), target);
            if (way == null)
                continue;
            way.add(0, edge);
            return way;
        }
        return null;
    }

    public List<Edge> aristasMayorPeso(Vertex vSource, Vertex vTarget) {
        List<Edge> edges = aristasMayorPesoRec(vSource, vTarget);
        return edges != null ? edges : new ArrayList<>(0);
    }




    public double fordFA(Vertex source, Vertex target) {
        double result = 0;
        for (Vertex vertex : vertices) {
            for (Edge edge : vertex.getEdges()) {
                edge.setFfweight(edge.getWeight());
            }
        }
        while (true) {
            double min = Double.MAX_VALUE;
            List<Edge> edges = aristasMayorPeso(source, target);
            System.out.println(edges);

            if (edges.isEmpty()) break;


            for (Edge edge : edges) {
                if (edge == null) continue;
                if (edge.getFfweight() > 0)
                    min = Math.min(min, edge.getFfweight());
            }
            System.out.println(min);


            for (Edge edge : edges) {
                if (edge == null) continue;
                edge.setFfweight(edge.getFfweight() - min);
            }

            System.out.println(edges);

            result += min;
        }

        return result;
    }

    public Edge getEdge(Double weight) {
        for (Vertex v : vertices) {
            for (Edge e : v.getEdges()) {
                if (e.getWeight().equals(weight))
                    return e;
            }
        }
        return null;
    }



    public boolean hayCircuitoMarcadoRec(Vertex act, Vertex target, Vertex last) {
        if (act.getValue().equals(target.getValue())) {
            return true;
        }

        for (Edge e : act.getEdges()) {
            if (e.isMarcado()) {
                Vertex auxSig = e.getTarget();

                if (last != null && auxSig.getValue().equals(last.getValue())) {
                    continue;
                }

                if (hayCircuitoMarcadoRec(auxSig, target, act)) {
                    return true;
                }
            }
        }

        return false;
    }


    public boolean hayCircuitoMarcado(Edge edgeNew) {
        Vertex source = edgeNew.getSource();
        Vertex target = edgeNew.getTarget();

        return hayCircuitoMarcadoRec(source, target, null);
    }

    public void desmarcarArista(Double weight) {
        Edge e = getEdge(weight);
        if (e != null)
            e.desmarcarBI();
    }


    public Edge ayb(String a, String b) {
        for (Vertex v : vertices) {
            if (a.equals(v.getValue()) || b.equals(v.getValue())) {
                v.setMarcado(true);
            }
        }

        Edge aristas = new Edge();
        aristas.setWeight(Double.MAX_VALUE);

        for (Vertex v : vertices) {
            if (v.isMarcado()) {
                for (Edge edge : v.getEdges()) {
                    if (!edge.getTarget().isMarcado()) {
                        if (edge.getWeight() < aristas.getWeight()) {
                            aristas = edge;
                        }
                    }

                }
            }
        }
        return aristas;
    }

    //Metodo matias
    public Edge getVertexMin() {

        Edge res = null;
        for (Vertex vertex : vertices) {
            if (vertex.isMarcado()) {
                for (Edge edge : vertex.getEdges()) {
                    if (!edge.getTarget().isMarcado()) {
                        if (res == null || edge.getWeight() < res.getWeight()) {
                            res = edge;

                        }
                    }

                }
            }
        }
        return res;
    }

    public void prim() {
        vertices.get(0).setMarcado(true);
        while (true) {
            Edge e = getVertexMin();
            if (e == null) {
                break;
            }
            e.marcarBi();
            //Marco el destino al que llega
            e.getTarget().setMarcado(true);

        }

    }

    public NarioTree<String> getTreePrim(String raiz) {
        Vertex inicio = getVertex(raiz);

        if (inicio == null) {
            System.out.println("No hay raíz " + raiz);
            return null;
        }


        NarioTree<String> t = new NarioTree<>(inicio.getValue());
        //t.putChildren(inicio.getValue());

        desmarcarTodos();
        inicio.setMarcado(true);

        while (true) {
            Edge e = getVertexMin();
            if (e == null) {
                break;
            }
            e.marcarBi();
            e.getTarget().setMarcado(true);
            t.putChildren(e.getSource().getValue(), e.getTarget().getValue());

        }

        return t;
    }

    private void desmarcarTodasLasAristas() {
        for (Vertex v : vertices) {
            for (Edge e : v.getEdges()) {
                e.setMarcado(false);
            }
        }
    }




    public boolean hayCircuito(Vertex raiz) {
        int totalAristas = contarTodasLasAristas();
        desmarcarTodasLasAristas();
        return hayCircuitoRec(raiz, raiz, 0, totalAristas);
    }

    private boolean hayCircuitoRec(Vertex actual, Vertex raiz, int aRecorridas, int totalA) {
        if (aRecorridas == totalA && actual.equalValue(raiz.getValue())) {
            return true;
        }

        for (Edge e : actual.getEdges()) {
           // System.out.println(e.getTarget().getValue());
            if (!e.isMarcado() ) {
                e.marcarBi();
                if (hayCircuitoRec(e.getTarget(), raiz, aRecorridas + 1, totalA)) {
                    return true;
                }
                e.desmarcarBI();
            }
        }

        return false;
    }

    private int contarTodasLasAristas() {
        int contador = 0;
        for (Vertex v : vertices) {
            //System.out.println(v.getValue());
            contador += v.getEdges().size();
            System.out.println(contador);
        }
        return contador / 2;
    }



    public static void main(String[] args) {
        GraphLA g;

//        g = new GraphLA();
//        g.addVertices("A", "B", "C", "D", "E", "F", "G", "H");
//        g.addAristaBI("A", "C", 1d);
//        g.addAristaBI("A", "B", 3d);
//        g.addAristaBI("B", "D", 1d);
//        g.addAristaBI("B", "G", 5d);
//        g.addAristaBI("C", "D", 2d);
//        g.addAristaBI("C", "F", 5d);
//        g.addAristaBI("D", "F", 2d);
//        g.addAristaBI("D", "E", 4d);
//        g.addAristaBI("E", "G", 2d);
//        g.addAristaBI("E", "H", 1d);
//        g.addAristaBI("F", "H", 3d);
//        System.out.println("dij menor distancia: " + g.dijkstra("A", "H"));
//        g.print();

//        g = new GraphLA();
//        g.addVertices("A", "B", "C", "D", "E", "F", "G");
//        g.addAristaBI("A", "B", 5d);
//        g.addAristaBI("A", "C", 8d);
//        g.addAristaBI("A", "D", 7d);
//        g.addAristaBI("B", "D", 9d);
//        g.addAristaBI("B", "F", 3d);
//        g.addAristaBI("C", "D", 6d);
//        g.addAristaBI("C", "G", 4d);
//        g.addAristaBI("D", "E", 3d);
//        g.addAristaBI("D", "G", 5d);
//        g.addAristaBI("D", "F", 6d);
//        g.addAristaBI("E", "G", 9d);
//        g.addAristaBI("E", "F", 5d);
        // g.prim();
        // g.print();

//        NarioTree<String> tree = g.getTreePrim("E");
//        TNPrintUtil.print(tree);
        // System.out.println(g.solitarios());
        System.out.println();


//        g = new GraphLA();
//        System.out.println();
//        g.addVertices("A", "B", "C", "D", "E", "F", "G", "H");
//        g.addArista("A", "B", 8d);
//        g.addArista("A", "C", 5d);
//        g.addArista("A", "D", 9d);
//        g.addArista("B", "E", 9d);
//        g.addArista("C", "B", 3d);
//        g.addArista("C", "F", 4d);
//        g.addArista("D", "C", 6d);
//        g.addArista("D", "G", 2d);
//        g.addArista("E", "F", 3d);
//        g.addArista("E", "H", 8d);
//        g.addArista("F", "H", 5d);
//        g.addArista("G", "H", 9d);
//        g.addArista("G", "F", 2d);
//        g.print();
//        System.out.println(g.fordFA(g.getVertex("A"),g.getVertex("H")));

//
        g = new GraphLA();
        g.addVertices("A", "B", "C", "D", "E", "F", "G");
        g.addArista("A", "B", 5d);
        g.addArista("A", "C", 4d);
        g.addArista("A", "D", 8d);
        g.addArista("B", "E", 3d);
        g.addArista("B", "D", 1d);
        g.addArista("C", "D", 2d);
        g.addArista("C", "F", 4d);
        g.addArista("D", "E", 4d);
        g.addArista("D", "F", 6d);
        g.addArista("E", "F", 1d);
        g.addArista("E", "G", 6d);
        g.addArista("F", "G", 10d);
        g.print();
        g.prim();

//
        //System.out.println("fordFulkerson: " + g.fordFA(g.getVertex("A"), g.getVertex("G")));

         System.out.println(g.caminoMasPesado());
         System.out.println(g.ayb("A", "B"));

//        g = new GraphLA();
//        g.addVertices("A", "B", "C", "D", "E", "F", "G", "H");
//        g.addAristaBI("A", "B", 1d);
//        g.addAristaBI("A", "F", 5d);
//        g.addAristaBI("A", "D", 6d);
//        g.addAristaBI("A", "C", 13d);
//        g.addAristaBI("B", "D", 14d);
//        g.addAristaBI("B", "C", 5d);
//        g.addAristaBI("B", "E", 3d);
//        g.addAristaBI("C", "H", 15d);
//        g.addAristaBI("C", "E", 4d);
//        g.addAristaBI("D", "G", 9d);
//        g.addAristaBI("D", "F", 7d);
//        g.addAristaBI("E", "G", 11d);
//        g.addAristaBI("E", "H", 8d);
//        g.addAristaBI("F", "G", 2d);
//        g.addAristaBI("F", "H", 16d);
//        g.addAristaBI("G", "H", 10d);
//        g.print();
//        g.prim();
//        System.out.println("----------------------------------------------------------");
//       // g.eliminarAristasDesmarcadas();
//        g.print();
//


//        System.out.println(g.hayCircuitoMarcado(g.getEdge(9d)));
//        System.out.println(g.hayCircuitoMarcado(g.getEdge(11d)));
//        System.out.println(g.hayCircuitoMarcado(g.getEdge(13d)));
//        g.desmarcarArista(8d);
//        System.out.println(g.hayCircuitoMarcado(g.getEdge(9d)));

//        g = new GraphLA();
//        g.addVertices("A", "B", "C", "D", "E", "F");
//        g.addAristaBI("A", "B", 0d);
//        g.addAristaBI("A", "C", 0d);
//        g.addAristaBI("B", "D", 0d);
//        g.addAristaBI("C", "D", 0d);
//        g.addAristaBI("C", "E", 0d);
//        g.addAristaBI("C", "F", 0d);
//        g.addAristaBI("D", "E", 0d);
//        g.addAristaBI("F", "D", 0d);
//        //g.addAristaBI("A", "E", 0d);
//
//
//        g.print();
//        System.out.println(g.hayCircuito(g.getVertex("A")));


    }
}
