package org.example.geometry;
import java.util.ArrayList;
import java.util.List;

public class Recta {

    public static List<Point> generarRecta(List<Point> points) {
        List<Point> linePoints = new ArrayList<>();
        if (points == null || points.size() < 2) return linePoints;

        Point p1 = points.get(0);
        Point p2 = points.get(1);

        // Creamos la línea usando los puntos
        Line line = new Line(p1, p2);

        // Calculamos puntos extremos para graficar en el panel
        double xMin = -20; // puedes usar los límites de tu grid
        double xMax = 20;

        Point start = new Point(null, xMin, line.calculateY(xMin));
        Point end = new Point(null, xMax, line.calculateY(xMax));

        line.setP(start);
        line.setQ(end);

        linePoints.add(start);
        linePoints.add(end);

        return linePoints;
    }
}


