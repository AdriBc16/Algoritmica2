package org.example.geometry;

import java.util.ArrayList;
import java.util.List;


public class TrianguloSuperior {


    public static List<Point> generarTriangulo(List<Point> points) {
        List<Point> triangle = new ArrayList<>();

        //RETORNAMOS EL TRIANGULO SI ESTA VACIO
        if (points == null || points.isEmpty()) return triangle;

        // DEFINIMOS VARIABLES TANTO EN Y COMO EN X
        double minX = Double.MAX_VALUE;
        double maxX = -Double.MAX_VALUE;
        double minY = Double.MAX_VALUE;
        double maxY = -Double.MAX_VALUE;

        double sumX = 0;
        double sumY = 0;


        // ITERAMOS TODOS LOS PUNTOS PARA ENCONTRAR EL MINIMO Y EL MAXIMO
        // QUE EN ESTE CASO SERIAN LOS EXTREMOS PARA PARTIR DE AHI EL TRIANGULO
        for (Point p : points) {
            double x = p.getX();
            double y = p.getY();
            if (x < minX) minX = x;
            if (x > maxX) maxX = x;
            if (y < minY) minY = y;
            if (y > maxY) maxY = y;

            sumX += x;
            sumY += y;
        }

        System.out.println("minX: " + minX);
        System.out.println("maxX: " + maxX);

        // CALCULAMOS EL CENTRO CON LA SUMA QUE NOS DIO
        double centroX = sumX / points.size();
        System.out.println("centroX: " + centroX);
//        double centroY = sumY / points.size();

        // LUEGO CALCULAMOS EL ANCHO DESDE EL CENTRO PARA LOS LADOS Y EL ALTO
        double ancho = (maxX - minX);
        double alto = (maxY - minY);
        double margen = Math.max(ancho, alto) * 0.3;
        System.out.println("margen: " + margen);


        double baseY = minY - margen * 0.3;
        System.out.println("baseY: " + baseY);

        // CALCULAMOS LA ALTURA DEL TRIANGULO
        double puntaT = maxY + alto + margen;

        //
        double baseMitad = ancho / 1.2;


        // CREAMOS LOS PUNTOS PARA DIBUJAR EL TRIANGULO
        Point A = new Point("A", (centroX - baseMitad) - 7, baseY);
        Point B = new Point("B", (centroX + baseMitad) + 7, baseY);
        Point C = new Point("C", centroX, puntaT - 5);

        System.out.println("A: " + A.getX() + ", B: " + B.getX() + ", C: " + C.getY());

        // LOS AGREGAMOS A LA LISTA
        triangle.add(A);
        triangle.add(B);
        triangle.add(C);

        return triangle;
    }
}


