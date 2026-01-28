package org.example.geometry.convexhull;

import org.example.geometry.GeometryForm;
import org.example.geometry.GeometryUtil;
import org.example.geometry.Orientation3P;
import org.example.geometry.Point;

import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.List;

public class JarvisMarch {

    //Obtener el minimo respecto de y
    //iterator general mientras el sig punto convexo es distinto del inicial
    //iterador para encontrar el siguiente punto convexo
    // p = punto r
    public static List<Point> convexHull(List<Point> points) {
        int posInitial = getPosMinY(points);
        List<Point> hull = new ArrayList<>(points.size());
        int p = posInitial;
        int r;
        do {
            hull.add(points.get(p));
            //PUNTO SIGUIENTE PARA COMPARAR LA ORIENTACION
            r = (p + 1) % points.size();
            // RECORRE TODOS LOS PUNTOS DADOS
            for (int q = 0; q < points.size(); q++) {
                // COMPARO PARA SABER SI LA ORIENTACION ES EN CONTRARELOJ
                if ((q != p && q != r) && GeometryUtil.orientation(points.get(p), points.get(q), points.get(r)) == Orientation3P.COUNTER_CLOCKWISE)
                    r = q;
            }

            // R ES EL SIGUIENTE PUNTO A RECORRER
            p = r;

            //HACER MIENTAS QUE MI PUNTO SIGUIENTE NO SEA IGUAL A MI POS INICIAL
        } while (r != posInitial);

        //MARCO TODOS LOS PUNTOS DE MI LISTA PARA QUE SE PINTEN DE OTRO COLOR
        for (Point point : hull) {
            point.setChecked(true);
        }

        // RETORNO LA LISTA PARA PODES DIBUJAR CON LOS PUNTOS DADOS
        return hull;
    }



    public static int getPosMinY(List<Point> points) {
        int posMinY = 0;
        for (int i = 1; i < points.size(); i++) {
            //SI EL PUNTO EN LA POSICION I ES MENOR QUE LA POSMIN ENCONTRADA SE ACTUALIZA LA VARIABLE
            if (points.get(i).getY() < points.get(posMinY).getY()) {
                posMinY = i;

            // SI LA POSICION EN  I/Y ES IGUAL QUE LA POSICION MIN/Y
            } else if (points.get(i).getY().equals(points.get(posMinY).getY())) {
                // PREGUNTA CUAL DE LOS DOS ESTA A LA DERECHA
                if (points.get(i).getX() < points.get(posMinY).getX()) {
                    posMinY = i;
                }
            }
        }

        return posMinY;
    }

    public static int getPosMinX(List<Point> points) {
        int posMinX = 0;
        for (int i = 1; i < points.size(); i++) {
            if (!points.get(i).isChecked()) {
                if (points.get(i).getX() < points.get(posMinX).getX()) {
                    posMinX = i;

                    //Si es igual
                } else if (points.get(i).getX().equals(points.get(posMinX).getX())) {
                    if (points.get(i).getY() < points.get(posMinX).getY()) {
                        posMinX = i;
                    }
                }
                // System.out.println(points.get(i).getX());
            }


        }

        return posMinX;
    }


}
