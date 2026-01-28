package org.example.geometry;

import org.example.geometry.graph.Edge;
import org.example.geometry.graph.GraphPoints;

import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


/**
 * GenerationData
 *
 * @author Marcos Quispe
 * @since 1.0
 */
public class GenerationData {

    public static List<Point> generatePoints() {
        List<Point> points = Arrays.asList(
//                new PointK("A", 11d, 6.5)
//                , new PointK("B", 2.2, 7d)
//                , new PointK("C", 4d, 5.7)
            new Point("A", 11, 6)
            , new Point("B", 2, 7)
            , new Point("C", 4, 5)
            , new Point("D", 6, 3)
            , new Point("E", 8, 2)
            , new Point("F", 5, 8)
            , new Point("G", 7, 5)
            , new Point("H", 6, 7)
            , new Point("I", 5, 1)
            , new Point("J", 7, 10)
            , new Point("K", 10, 9)
            , new Point("L", 10, 7)
        );
        return points;
    }

    public static List<String> getPuntosEstaticos() {
        String pointsStr;
        List<String> result = new ArrayList<>();

        pointsStr = "[A|11.0|1.0, B|2.0|1.0, C|11.0|10.0, D|2.0|10.0, E|6.0|5.0]";
        result.add(pointsStr);
        pointsStr = "[A|11.0|6.0, B|2.0|7.0, C|4.0|5.0, D|6.0|3.0, E|8.0|2.0, F|5.0|8.0, G|7.0|5.0, H|6.0|7.0, I|5.0|1.0, J|7.0|10.0, K|10.0|9.0, L|10.0|7.0]";
        result.add(pointsStr);
        pointsStr = "[A|6.0|17.0, B|19.0|16.0, C|20.0|2.0, D|16.0|8.0, E|5.0|19.0, F|8.0|15.0, H|4.0|15.0, I|19.0|9.0, J|9.0|18.0, K|8.0|12.0, L|4.0|10.0, M|2.0|5.0, N|15.0|6.0, O|19.0|2.0, P|18.0|1.0, Q|7.0|2.0, R|17.0|9.0, S|3.0|8.0, T|19.0|15.0, U|17.0|12.0, V|16.0|6.0, W|8.0|6.0, X|8.0|2.0, Y|20.0|16.0]";
        result.add(pointsStr);
        pointsStr = "[A|16.0|3.0, B|7.0|20.0, C|16.0|18.0, D|5.0|19.0, E|20.0|6.0, F|4.0|1.0, G|2.0|15.0, H|12.0|8.0, I|9.0|17.0, J|19.0|11.0, K|13.0|9.0, L|1.0|13.0, M|16.0|1.0, N|17.0|13.0, O|1.0|2.0, P|7.0|10.0, Q|10.0|9.0, R|20.0|1.0, S|17.0|9.0, T|12.0|15.0, U|7.0|19.0, V|9.0|20.0, W|11.0|12.0, X|4.0|14.0, Y|6.0|1.0]";
        result.add(pointsStr);
        pointsStr = "[A|10.0|20.0, B|18.0|12.0, C|10.0|19.0, D|12.0|6.0, E|12.0|9.0, F|7.0|2.0, G|3.0|9.0, H|17.0|2.0, I|11.0|4.0, J|17.0|5.0, K|19.0|5.0, L|3.0|11.0, M|19.0|6.0, N|10.0|1.0, O|1.0|13.0, P|9.0|9.0, Q|7.0|19.0, R|20.0|18.0, S|1.0|16.0, T|15.0|13.0, U|5.0|1.0, V|11.0|20.0, W|17.0|8.0, X|16.0|4.0, Y|10.0|3.0]";
        result.add(pointsStr);
        pointsStr = "[A|7.0|14.0, B|17.0|13.0, C|5.0|1.0, D|18.0|4.0, E|3.0|5.0, F|11.0|19.0, G|5.0|7.0, H|10.0|2.0, I|7.0|18.0, J|20.0|8.0, K|1.0|12.0, L|13.0|7.0, M|10.0|17.0, N|7.0|11.0, O|13.0|13.0, P|9.0|18.0, Q|5.0|2.0, R|1.0|8.0, S|6.0|8.0, T|18.0|20.0, U|13.0|6.0, V|12.0|3.0, W|4.0|15.0, X|13.0|15.0, Y|8.0|17.0]";
        result.add(pointsStr);
        pointsStr = "[A|2.0|16.0, B|10.0|18.0, C|11.0|4.0, D|18.0|5.0, E|19.0|1.0, F|3.0|3.0, G|1.0|8.0, H|19.0|17.0, I|3.0|9.0, J|20.0|5.0, K|4.0|8.0, L|8.0|12.0, M|8.0|16.0, N|20.0|19.0, O|11.0|19.0, P|12.0|9.0, Q|20.0|6.0, R|18.0|20.0, S|18.0|7.0, T|9.0|19.0, U|18.0|9.0, V|13.0|9.0, W|12.0|7.0, X|9.0|14.0, Y|5.0|10.0]";
        result.add(pointsStr);
        pointsStr = "[A|13.0|5.0, B|18.0|10.0, C|8.0|7.0, D|18.0|18.0, E|8.0|15.0, F|10.0|12.0, G|4.0|17.0, H|17.0|15.0, I|7.0|11.0, J|1.0|1.0, K|18.0|20.0, L|7.0|18.0, M|1.0|17.0, N|2.0|20.0, O|1.0|19.0, P|15.0|7.0, Q|9.0|2.0, R|5.0|9.0, S|12.0|14.0, T|4.0|2.0, U|15.0|18.0, V|14.0|7.0, W|8.0|2.0, X|20.0|4.0, Y|13.0|16.0]";
        result.add(pointsStr);
        pointsStr = "[A|16.0|12.0, B|16.0|10.0, C|12.0|3.0, D|5.0|5.0, E|18.0|2.0, F|1.0|10.0, G|4.0|10.0, H|9.0|16.0, I|12.0|20.0, J|1.0|20.0, K|17.0|3.0, L|1.0|19.0, M|2.0|9.0, N|18.0|19.0, O|9.0|7.0, P|3.0|20.0, Q|15.0|16.0, R|3.0|5.0, S|18.0|6.0, T|9.0|8.0, U|12.0|2.0, V|4.0|3.0, W|14.0|20.0, X|16.0|16.0, Y|20.0|16.0]";
        result.add(pointsStr);
        pointsStr = "[A|2.0|14.0, B|17.0|4.0, C|4.0|19.0, D|8.0|9.0, E|7.0|3.0, F|18.0|9.0, G|4.0|4.0, H|12.0|14.0, I|9.0|2.0, J|8.0|12.0, K|7.0|19.0, L|17.0|14.0, M|11.0|8.0, N|19.0|16.0, O|7.0|13.0, P|18.0|14.0, Q|11.0|6.0, R|20.0|1.0, S|15.0|18.0, T|5.0|4.0, U|9.0|10.0, V|19.0|11.0, W|16.0|16.0, X|20.0|11.0, Y|5.0|16.0]";
        result.add(pointsStr);
        pointsStr = "[A|12.0|15.0, B|20.0|16.0, C|12.0|4.0, D|4.0|18.0, E|3.0|1.0, F|7.0|16.0, G|10.0|16.0, H|16.0|11.0, I|4.0|12.0, J|15.0|5.0, K|4.0|19.0, L|19.0|3.0, M|19.0|18.0, N|7.0|17.0, O|18.0|1.0, P|16.0|19.0, Q|13.0|2.0, R|8.0|18.0, S|18.0|14.0, T|16.0|5.0, U|17.0|5.0, V|15.0|2.0, W|6.0|16.0, X|10.0|12.0, Y|17.0|8.0]";
        result.add(pointsStr); // ultimo caso esta fallando en convex hull y triangulo superior
        pointsStr = "[A|13.0|19.0, B|6.0|3.0, C|2.0|17.0, D|20.0|12.0, E|5.0|16.0, F|1.0|15.0, G|19.0|8.0, H|13.0|4.0, I|13.0|6.0, J|4.0|1.0, K|5.0|11.0, L|13.0|20.0, M|6.0|11.0, N|18.0|5.0, O|8.0|11.0, P|19.0|13.0, Q|7.0|3.0, R|11.0|19.0, S|7.0|9.0, T|6.0|5.0, U|1.0|5.0, V|19.0|2.0, W|3.0|9.0, X|11.0|6.0, Y|7.0|20.0]";
        result.add(pointsStr); // ultimo caso esta fallando en triangulo superior
        pointsStr = "[A|10.0|14.0, B|20.0|8.0, C|20.0|19.0, D|6.0|6.0, E|3.0|14.0, F|16.0|15.0, G|14.0|6.0, H|8.0|4.0, I|5.0|6.0, J|11.0|9.0, K|19.0|3.0, L|2.0|9.0, M|19.0|13.0, N|14.0|4.0, O|16.0|19.0, P|16.0|16.0, Q|8.0|8.0, R|6.0|5.0, S|7.0|13.0, T|6.0|8.0, U|10.0|13.0, V|1.0|3.0, W|2.0|19.0, X|4.0|11.0, Y|7.0|19.0]";
        result.add(pointsStr);
        pointsStr = "[A|9.0|7.0, B|5.0|1.0, C|2.0|5.0, D|15.0|12.0, E|1.0|4.0, F|2.0|8.0, G|16.0|1.0, H|18.0|6.0, I|13.0|14.0, J|4.0|13.0, K|8.0|10.0, L|4.0|2.0, M|14.0|3.0, N|12.0|4.0, O|5.0|2.0, P|7.0|17.0, Q|3.0|13.0, R|10.0|19.0, S|1.0|20.0, T|16.0|18.0, U|17.0|7.0, V|11.0|8.0, W|19.0|20.0, X|3.0|16.0, Y|15.0|17.0]";
        result.add(pointsStr);
        pointsStr = "[A|6.0|4.0, B|18.0|13.0, C|15.0|8.0, D|6.0|5.0, E|19.0|5.0, F|8.0|10.0, G|20.0|3.0, H|2.0|3.0, I|16.0|11.0, J|20.0|16.0, K|16.0|12.0, L|4.0|13.0, M|13.0|18.0, N|4.0|8.0, O|13.0|4.0, P|10.0|17.0, Q|2.0|4.0, R|13.0|1.0, S|2.0|7.0, T|12.0|5.0, U|15.0|9.0, V|3.0|15.0, W|3.0|2.0, X|6.0|1.0, Y|4.0|7.0]";
        result.add(pointsStr);
        pointsStr = "[A|16.0|6.0, B|13.0|17.0, C|10.0|13.0, D|16.0|19.0, E|6.0|1.0, F|14.0|8.0, G|6.0|6.0, H|16.0|5.0, I|15.0|1.0, J|6.0|18.0, K|15.0|17.0, L|17.0|5.0, M|15.0|18.0, N|1.0|17.0, O|16.0|16.0, P|7.0|20.0, Q|18.0|14.0, R|5.0|17.0, S|16.0|18.0, T|3.0|14.0, U|11.0|18.0, V|18.0|15.0, W|2.0|13.0, X|16.0|9.0, Y|3.0|12.0]";
        result.add(pointsStr);

        return result;
    }

    public static List<Point> puntosAleatorios() {
        List<String> puntos = GenerationData.getPuntosEstaticos();

        int index = (int) (Math.random() * puntos.size());

        String selected = puntos.get(index);

        selected = selected.substring(1, selected.length() - 1);
        String[] parts = selected.split(",");

        List<Point> newPoints = new ArrayList<>();
        for (String p : parts) {
            p = p.trim();
            String[] data = p.split("\\|");
            if (data.length == 3) {
                String name = data[0];
                double x = Double.parseDouble(data[1]);
                double y = Double.parseDouble(data[2]);
                newPoints.add(new Point(name, x, y));
            }
        }
        return newPoints;
    }

    public void conectarSiSinAristas(List<Point> marcados, GraphPoints g) {
        Point p = g.getPoint("H");
        List<Edge> edges = p.getEdges();
        if (edges.isEmpty()) {
            for (Point p1 : marcados) {
                g.insertarAristaBI("H", p1.getName(), false);
            }
        }
    }

    public static GraphPoints generateGeafoPoints(){

        GraphPoints g = new GraphPoints();

        List<Point> points = generatePoints();
        for (Point point : points) {
            g.insertarVertice(point);
        }

        return g;
    }

    public static GraphPoints generateGrafo() {
        GraphPoints g = new GraphPoints();

        List<Point> points = generatePoints();
        for (Point point : points) {
            g.insertarVertice(point);
        }


        g.insertarAristaBI("I", "D" );
        g.insertarAristaBI("B", "F");
        g.insertarAristaBI("B", "C");
        g.insertarAristaBI("I", "C");
        g.insertarAristaBI("E", "D");
        g.insertarAristaBI("C", "D");
        g.insertarAristaBI("C", "F");
        g.insertarAristaBI("C", "H");
        g.insertarAristaBI("C", "G");
        g.insertarAristaBI("F", "H");
        g.insertarAristaBI("F", "K");
        g.insertarAristaBI("F", "J");
        g.insertarAristaBI("G", "H");
        g.insertarAristaBI("G", "K");
        g.insertarAristaBI("H", "K");
        g.insertarAristaBI("H", "K");
        g.insertarAristaBI("J", "K", true);
        g.insertarAristaBI("J", "B", true);
        g.insertarAristaBI("I", "B", true);
        g.insertarAristaBI("I", "E", true);
        g.insertarAristaBI("A", "E", true);
        g.insertarAristaBI("A", "K", true);


        return g;
    }

    public static GraphPoints generateGrafoEximicion() {
        GraphPoints g = new GraphPoints();

        List<Point> points = generatePoints();
        g.insertarVertices(points);

        g.insertarAristaBI("B", "F");
        g.insertarAristaBI("B", "C");
        g.insertarAristaBI("F", "C");

        g.insertarAristaBI("H", "K");
        g.insertarAristaBI("H", "L");
        g.insertarAristaBI("K", "L");

        g.insertarAristaBI("C", "D");
        g.insertarAristaBI("C", "G");
        g.insertarAristaBI("D", "G");

        return g;
    }

}
