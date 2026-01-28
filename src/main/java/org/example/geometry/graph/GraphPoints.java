package org.example.geometry.graph;


import org.example.geometry.*;
import lombok.Getter;
import lombok.Setter;
import org.example.geometry.convexhull.JarvisMarch;

import java.util.ArrayList;
import java.util.List;


/**
 * GraphPoints
 *
 * @author Marcos Quispe
 * @since 1.0
 */
public class GraphPoints {

    @Getter
    private List<Point> points; // cada punto es un vertice

    @Getter
    @Setter
    private boolean showLinesEdges = true;

    public GraphPoints() {
        points = new ArrayList<>();
    }

    public void clear() {
        for (Point p : points) {
            p.getEdges().clear();
        }
        points.clear();
        showLinesEdges = true;
    }

    public List<Point> getPoints() {
        return points;
    }

    public Point getPoint(String name) {
        for (int i = 0; i < points.size(); i++) {
            if (points.get(i).getName().equalsIgnoreCase(name))
                return points.get(i);
        }
        return null;
    }

    public void insertarVertice(String vertice, Double x, Double y) {
        points.add(new Point(vertice, x, y));
    }

    public void insertarVertice(Point point) {
        points.add(point);
    }

    public void insertarVertices(List<Point> points) {
        this.points.addAll(points);
    }

    public void insertarArista(String verticeOrigen, String verticeDestino, boolean checked) {
        Point source = getPoint(verticeOrigen);
        Point target = getPoint(verticeDestino);
        if (source == null || target == null) {
            System.err.println("No existe alguno de los puntos");
            return;
        }

        if (!hayArista(source, target)) {
            Line line = new Line(source, target);
            line.setSegment(true);
            Edge edge = new Edge(source, target, line, checked);
            source.getEdges().add(edge);

        }
    }

    public void insertarArista(String verticeOrigen, String verticeDestino) {
        insertarArista(verticeOrigen, verticeDestino, false);
    }

    public boolean hayArista(Point source, Point target) {
        for (Edge edge : source.getEdges()) {
            if (edge.getTarget().equals(target))
                return true;
        }
        return false;
    }

    public void insertarAristaBI(Point source, Point target, boolean checked) {
        insertarArista(source, target, checked);
        insertarArista(target, source, checked);
    }

    public void insertarAristaBI(String verticeOrigen, String verticeDestino, boolean checked) {
        insertarArista(verticeOrigen, verticeDestino, checked);
        insertarArista(verticeDestino, verticeOrigen, checked);
    }

    public void insertarAristaBI(String verticeOrigen, String verticeDestino) {
        insertarArista(verticeOrigen, verticeDestino);
        insertarArista(verticeDestino, verticeOrigen);
    }

    public void insertarArista(Point source, Point target, boolean checked) {
        if (!hayArista(source, target)) {
            Line line = new Line(source, target);
            Edge edge = new Edge(source, target, line, checked);
            line.setSegment(true);
            source.getEdges().add(edge);
        }
    }


    @Override
    public String toString() {
        String result = "";
        for (Point point : points) {
            String aristasSrt = "";
            for (Edge edge : point.getEdges()) {
                aristasSrt += " -> " + edge.getTarget().getName();
            }
            result += "[" + point.getName() + "]" + aristasSrt + "\n";
        }
        return "\n" + result;
    }

    public static void main(String[] args) {
        GraphPoints g;

        g = GenerationData.generateGrafo();
        System.out.println(g);
    }

    public void convexHull() {
        List<Point> pointsConvex = JarvisMarch.convexHull(getPoints());
        for (Point p : pointsConvex) {
            p.setChecked(true);
        }
        for (int i = 0; i < pointsConvex.size() - 1; i++) {
            insertarArista(pointsConvex.get(i), pointsConvex.get(i + 1), true);
        }

        insertarArista(pointsConvex.get(0), pointsConvex.get(pointsConvex.size() - 1), true);
    }

    public void revisarTriangulos(Point center) {
        for (Edge e1 : center.getEdges()) {
            Point u = e1.getTarget();
            for (Edge e2 : u.getEdges()) {
                if (e2.getTarget() == center) continue;
                Point v = e2.getTarget();
                for (Edge e3 : v.getEdges()) {
                    if (e3.getTarget().equalsXY(center)) {
                        //System.out.println("triangulo");
                        Circle c = GeometryUtil.createCircle(center, u, v);
                        //System.out.println(c);
                        if (!GeometryUtil.algunPuntoEstaDentro(c, points)) {
//                            e3.checkBI();
//                            e2.checkBI();
//                            e1.checkBI();
                            System.out.println(center + "" + u + "" + v);
                           // System.out.println("circulo cumple: " + c);
                        }
                    }
                }
            }
        }
    }

    public void algoritmo2() {
        convexHull();
        getPoint("C").setChecked(true);
        getPoint("F").setChecked(true);
        getPoint("D").setChecked(true);
        insertarAristaBI("B", "F", true);
        insertarAristaBI("B", "C", true);
        insertarAristaBI("F", "J", true);
        insertarAristaBI("F", "C", true);
        insertarAristaBI("C", "I", true);
        insertarAristaBI("C", "D", true);
        insertarAristaBI("D", "E", true);
        insertarAristaBI("D", "I", true);

//        Point source = getPoint("H");
//        Point b = getPoint("B");
//        Line line = new Line(source, b);
//        line.setSegment(true);
//        for (Edge e : getPoint("F").getEdges()) {
//            if (e.getTarget().getName().equals("C")) {
//                System.out.println("arista F-C");
//                Point pi = GeometryUtil.getIntersection(line, e.getLine());
//                System.out.println(pi);
//            }
//        }

        Point source = getPoint("H");
        for (Point p : points) {
            if (p.isChecked()) {
                Line line = new Line(source, p);
                line.setSegment(true);
                if (!hayInterseccionConArista(line)) {
                    insertarAristaBI(source, p, false);

                }
            }
        }
        revisarTriangulos(source);
    }





    public void marcarAristas(Point source) {
        for (Point p : points) {
            if (p.isChecked()) {
                Line line = new Line(source, p);
                line.setSegment(true);
                if (!hayInterseccionConArista(line)) {
                    insertarAristaBI(source, p, false);

                }
            }
        }
        revisarTriangulos(source);
    }

    public boolean hayInterseccionConArista(Line line) {
        for (Point p : points) {
            for (Edge e : p.getEdges()) {
                e.getLine();
                Point pi = GeometryUtil.getIntersection(line, e.getLine());
                if (pi != null) {
                    return true;
                }

            }
        }
        return false;
    }

    public void delaunay() {
        convexHull();
//        List<Point> puntosNoMarcados = derecha();
//
//
//        for (int i = 0; i < puntosNoMarcados.size(); i++) {
//            System.out.println(puntosNoMarcados.get(i));
//            marcarAristas(puntosNoMarcados.get(i));
//            puntosNoMarcados.get(i).setChecked(true);
//            eliminarAristasNoMarcadas();
//        }

        while(true){
            int pos = JarvisMarch.getPosMinX(points);
            if(pos == 0){
                break;
            }
            //System.out.println(pos);
            Point p = getPoint(derechaMin(pos));
            marcarAristas(p);
            p.setChecked(true);
            eliminarAristasNoMarcadas();

        }

    }

    public void eliminarAristasNoMarcadas() {
        for (Point p : points) {
            for (int i = 0; i < p.getEdges().size(); i++) {
                Edge e = p.getEdges().get(i);
                if (!e.isChecked()) {
                    p.getEdges().remove(i);
                    i--;
                }
            }
        }
    }



    public String derechaMin(int pos) {
        List<Point> points = getPoints();
        for (int i = 0; i < points.size(); i++) {
            if (points.get(i) == null) continue;
            if (!points.get(i).isChecked()) {
                return points.get(i).getName();
            }
        }
        return null;
    }

    public void trianguloGrafo(){
        for (Point p : points) {
            revisarTriangulos(p);


        }
    }

    public int  countAristas(List<Point> points){
        int count = 0;
        for (Point p : points) {
            count += p.getEdges().size();
        }

        return count/2;
    }




}
