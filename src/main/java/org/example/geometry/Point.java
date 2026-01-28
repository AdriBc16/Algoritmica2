package org.example.geometry;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.example.geometry.graph.Edge;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * PointK
 *
 * @author Marcos Quispe
 * @since 1.0
 */
@Data
@Setter
@Getter
public class Point {
    private String name;
    private Double x;
    private Double y;



    public Point(Double x, Double y) {
        this.x = x;
        this.y = y;
    }
    public Point(String name, Double x, Double y) {
        this.name = name;
        this.x = x;
        this.y = y;
    }

    public Point(String name, Integer x, Integer y) {
        this.name = name;
        this.x = x.doubleValue();
        this.y = y.doubleValue();
    }




    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Point point = (Point) o;
        return Objects.equals(name, point.name) && Objects.equals(x, point.x) && Objects.equals(y, point.y);
    }

    public boolean equalsXY(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Point point = (Point) o;
        return Objects.equals(x, point.x) && Objects.equals(y, point.y);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, x, y);
    }

    @Override
    public String toString() {
        return "PointK{" +
                (name != null ? "name='" + name + '\'' + ", " : "") +
                "x=" + x +
                ", y=" + y +
                '}';
    }

    private boolean checked;

    private List<Edge> edges = new ArrayList<>();
}
