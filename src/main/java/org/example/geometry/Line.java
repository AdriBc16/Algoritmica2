package org.example.geometry;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

/**
 * LineK
 *
 * @author Marcos Quispe
 * @since 1.0
 */
@Data
@Setter
@Getter
public class Line { // ax + by + c = 0

    private String name;
    private Double a; // constante de x
    private Double b; // constante de y
    private Double c; // constante

    private Point p;
    private Point q;

    private boolean segment;

    public Line(Point p, Point q) {
        this.p = p;
        this.q = q;
        calculateConstants(p, q);
    }

    public Line(String name, Point p, Point q) {
        this.name = name;
        this.p = p;
        this.q = q;
        calculateConstants(p, q);
    }



    public void calculateConstants(Point p, Point q) {
        if (p == null || q == null) return;
        this.a = q.getY() - p.getY();      // a = y2 - y1
        this.b = p.getX() - q.getX();      // b = x1 - x2
        this.c = q.getX() * p.getY() - p.getX() * q.getY(); // c = x2*y1 - x1*y2
    }

    public Line(Double a, Double b, Double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public Line(Integer a, Integer b, Integer c) {
        this.a = a.doubleValue();
        this.b = b.doubleValue();
        this.c = c.doubleValue();
    }

    public void setConstants(Double a, Double b, Double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }


    public Double calculateY(Double x) {
        return (-1) * ((a * x + c) / b);
    }

    public Double calculateX(Double y) {
        return (-1) * ((b * y + c) / a);
    }

    public Double getPendiente() {
        if (b == 0) return Double.NaN;
        return (-1) * (a / b);
    }
    public boolean isParallel(Line other) {
        if (this.b == 0 && other.b == 0) return true; // Ambas son verticales
        if (this.b == 0 || other.b == 0) return false; // Una es vertical y la otra no
        return Double.compare(-this.a / this.b, -other.a / other.b) == 0;
    }

    public boolean isPerpendicular(Line other) {
        // si una es vertical y otra horizontal
        if ((this.b == 0 && other.a == 0) || (this.a == 0 && other.b == 0)) return true;

        if (this.b == 0 || other.b == 0 || this.a == 0 || other.a == 0) return false;

        double m1 = -this.a / this.b;
        double m2 = -other.a / other.b;
        return Double.compare(m1 * m2, -1.0) == 0;
    }

    public boolean estaDentroDeSegmento(Point s, boolean flag) {
        if (flag) {
            Point u = new Point(s.getX(), calculateY(s.getX()));
            if (!s.equalsXY(u))
                return false;
        }

        Double minX = Math.min(p.getX(), q.getX());
        Double maxX = Math.max(p.getX(), q.getX());
        if (s.getX() < minX || s.getX() > maxX)
            return false;
        Double minY = Math.min(p.getY(), q.getY());
        Double maxY = Math.max(p.getY(), q.getY());
        if (s.getY() < minY || s.getY() > maxY)
            return false;

        if (s.equalsXY(p) || s.equalsXY(q))
            return false;

        return true;
    }

    @Override
    public String toString() {
        return "" +
                "" + a + "x" +
                " " + (b > 0 ? "+" : "") + b + "y" +
                " " + (c > 0 ? "+" : "") + c +
                " = 0";
    }
}
