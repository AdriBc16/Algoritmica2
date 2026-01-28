package org.example.geometry;


import java.util.Objects;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;

/**
 * GeometryUtil
 *
 * @author Marcos Quispe
 * @since 1.0
 */
public class GeometryUtil {

    public static Double distancePoints(Point p, Point q) {
        return Math.abs(Math.sqrt(Math.pow(p.getX() - q.getX(), 2) + Math.pow(p.getY() - q.getY(), 2)));
    }

    public static Double distancePoints(Double x1, Double y1, Double x2, Double y2) {
        return Math.sqrt(Math.pow(Math.abs(x1 - x2), 2) + Math.pow(Math.abs(y1 - y2), 2));
    }

    public static Orientation3P orientation(Point p, Point q, Point r) {
        double val = (q.getY() - p.getY()) * (r.getX() - q.getX()) -
            (q.getX() - p.getX()) * (r.getY() - q.getY());

        if (Objects.equals(val, 0d)) return Orientation3P.COLLINEAR;
        return (val > 0) ? Orientation3P.CLOCKWISE : Orientation3P.COUNTER_CLOCKWISE;
    }

    public static Point getIntersection(Line l1, Line l2) {
        Point pi = null;
        Double num = (l1.getB() * l2.getC() - l2.getB() * l1.getC());
        Double den = (l2.getB() * l1.getA() - l1.getB() * l2.getA());
        if (den == 0) return null; // si da 0 es porque ambas son verticales
        Double x = num / den;
        //System.out.println("pendientes: " + l1.getPendiente() + "  " + l2.getPendiente());
        if (l1.getPendiente().equals(Double.NaN)) { // l1 recta vertical
            pi = new Point(x, l2.calculateY(x));
        } else if (l2.getPendiente().equals(Double.NaN)) { // l2 recta vertical
            pi = new Point(x, l1.calculateY(x));
        } else { // ninguna es recta verticar
            pi = new Point(x, l1.calculateY(x));
        }

        if (l1.isSegment() && l2.isSegment()) {
            //System.out.println("segment");
            if (l1.estaDentroDeSegmento(pi, false) && l2.estaDentroDeSegmento(pi, false)) {
                return pi;
            } else {
                return null;
            }
        } else if (!l1.isSegment() && !l2.isSegment()) {
            return pi;
        }  else { // TODO implementar luego los otros dos casos
            return pi;
        }
    }

    public static boolean intersectanEnMismaLinea(Line l1, Line l2) {
        if (l1.isSegment() && l2.isSegment()) {
            boolean mismaPendiente = l1.getPendiente().equals(l2.getPendiente());
            if (mismaPendiente) {
                //System.out.println("pendientes: " + l1.getPendiente() + "  " + l2.getPendiente());
                if (l1.estaDentroDeSegmento(l2.getP(), true) || l1.estaDentroDeSegmento(l2.getQ(), true)) {
                    return true;
                }
                if (l2.estaDentroDeSegmento(l1.getP(), true) || l2.estaDentroDeSegmento(l1.getQ(), true)) {
                    return true;
                }
            }
        }
        return false;
    }


    private static boolean estaDentroRango(Line l, Point pi) {
        Double minX = Math.min(l.getP().getX(), l.getQ().getX());
        Double maxX = Math.max(l.getP().getX(), l.getQ().getX());
        if(pi.getX() < minX || pi.getX() > maxX) {
            return false;
        }

        Double minY = Math.min(l.getP().getY(), l.getQ().getY());
        Double maxY = Math.max(l.getP().getY(), l.getQ().getY());

        if(pi.getY() < minY || pi.getY() > maxY) {
            return false;
        }

        if(pi.equalsXY(l.getP())|| pi.equalsXY(l.getQ())){
            return false;
        }
        return true;
    }

    public static Circle createCircle(Point p, Point q, Point r) {
        // Coordenadas de los tres puntos
        double x1 = p.getX(), y1 = p.getY();
        double x2 = q.getX(), y2 = q.getY();
        double x3 = r.getX(), y3 = r.getY();

        // Cálculo de los determinantes
        double A = x1 * (y2 - y3) - y1 * (x2 - x3) + (x2 * y3 - x3 * y2);
        double B = (x1 * x1 + y1 * y1) * (y3 - y2) + (x2 * x2 + y2 * y2) * (y1 - y3) + (x3 * x3 + y3 * y3) * (y2 - y1);
        double C = (x1 * x1 + y1 * y1) * (x2 - x3) + (x2 * x2 + y2 * y2) * (x3 - x1) + (x3 * x3 + y3 * y3) * (x1 - x2);
        double D = (x1 * x1 + y1 * y1) * (x3 * y2 - x2 * y3) + (x2 * x2 + y2 * y2) * (x1 * y3 - x3 * y1) + (x3 * x3 + y3 * y3) * (x2 * y1 - x1 * y2);

        // Coordenadas del centro del círculo
        double centerX = -B / (2 * A);
        double centerY = -C / (2 * A);
        double radius = distancePoints(centerX, centerY, p.getX(), p.getY());

        System.out.println("El centro del círculo es: (" + centerX + ", " + centerY + ")");

        return new Circle(centerX, centerY, radius);
    }

    public static List<Point> mapToPoints(String pointsSrt) {
        pointsSrt = pointsSrt.replace("[", "").replace("]", "");
        String[] array = pointsSrt.split(Pattern.quote(","));

        List<Point> result = new ArrayList<>(array.length);
        for (String s : array) {
            String[] data = s.split(Pattern.quote("|"));
            result.add(new Point(data[0].trim(), Double.parseDouble(data[1]), Double.parseDouble(data[2])));
        }
        return result;
    }

    public static List<Line> mapToLines(String text) {
        List<Line> lines = new ArrayList<>();
        if (text == null || text.isEmpty()) return lines;

        // Limpieza del texto: quitamos corchetes y espacios innecesarios
        text = text.trim();
        if (text.startsWith("[") && text.endsWith("]")) {
            text = text.substring(1, text.length() - 1);
        }

        // Dividir por comas en caso de múltiples ecuaciones
        String[] equations = text.split(",");

        for (String eq : equations) {
            eq = eq.trim();

            // Expresión regular para capturar los coeficientes a, b y c
            // Ejemplo que debe coincidir: +10x -3y -37 = 0
            // Grupo 1 -> a, Grupo 2 -> b, Grupo 3 -> c
            java.util.regex.Pattern pattern = java.util.regex.Pattern.compile(
                "([+-]?\\d+(?:\\.\\d+)?)x\\s*([+-]?\\d+(?:\\.\\d+)?)y\\s*([+-]?\\d+(?:\\.\\d+)?)\\s*=\\s*0"
            );

            java.util.regex.Matcher matcher = pattern.matcher(eq);

            if (matcher.find()) {
                double a = Double.parseDouble(matcher.group(1));
                double b = Double.parseDouble(matcher.group(2));
                double c = Double.parseDouble(matcher.group(3));
                lines.add(new Line(a, b, c));
            } else {
                System.err.println(" No se pudo parsear la ecuación: " + eq);
            }
        }

        return lines;
    }

    public static boolean algunPuntoEstaDentro(Circle c, List<Point> points){
        Point center = new Point(c.getCenterX(), c.getCenterY());
        for(Point p : points){
            Double d = distancePoints(center, p);
            if(d < c.getRadius()){
                return true;
            }
        }
        return false;
    }




}

