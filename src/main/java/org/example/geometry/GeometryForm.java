package org.example.geometry;

import org.example.geometry.convexhull.JarvisMarch;
import org.example.geometry.graph.Edge;
import org.example.geometry.graph.GraphPoints;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

/**
 * GeometryForm
 *
 * @author Marcos Quispe
 * @since 1.0
 */
public class GeometryForm extends JFrame {

    private JPanel pnlMain;
    private JMenuBar menuBar = new JMenuBar(); // Window menu bar

    private int widthPoint = 4; // 4 8
    private int sizeGrid = 30; // 50 25 15(triangulo)

    private int originX = 200; // 200
    private int originY = 500; // 520

    List<Point> points = new ArrayList<>();
    List<Point> pointsHull = new ArrayList<>();
    List<Point> pointsIntersection = new ArrayList<>();
    List<Line> lines = new ArrayList<>();
    List<Circle> circles = new ArrayList<>();

    GraphPoints graph;
    GenerationData gd;
    private int nroCaso = 0;


    public GeometryForm() throws HeadlessException {
        this.setTitle("Geometry");
        this.setContentPane(pnlMain);
        this.setVisible(true);
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        this.setSize(850, 800);

        this.setJMenuBar(menuBar);
        JMenu jmOpciones = new JMenu("Figuras");
        menuBar.add(jmOpciones); // Add the file options

        JMenuItem jmEstaticPoints = new JMenuItem("Estaticos");
        jmOpciones.add(jmEstaticPoints);

//        JMenuItem jmRandomPoints = new JMenuItem("Random Points");
//        jmOpciones.add(jmRandomPoints);


        JMenuItem triangleMenu = new JMenuItem("Triángulo Superior");
        jmOpciones.add(triangleMenu);

        triangleMenu.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pointsHull = TrianguloSuperior.generarTriangulo(points);
                repaint();
            }
        });

        JMenuItem recta = new JMenuItem("Recta");
        jmOpciones.add(recta);

        recta.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pointsHull = Recta.generarRecta(points);
                repaint();
            }
        });


        JMenuItem convexHull = new JMenuItem("Convex Hull");
        jmOpciones.add(convexHull);


        jmEstaticPoints.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                List<Point> newPoints = GenerationData.puntosAleatorios();
                points = newPoints;
                pointsHull.clear();

                repaint();
            }
        });
        convexHull.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // gd.conectarSiSinAristas(pointsHull, graph);
//                pointsHull = JarvisMarch.convexHull(graph.getPoints());
                pointsHull = JarvisMarch.convexHull(points);
                repaint();
            }
        });
//        points = GenerationData.generatePoints();

        //CASOS DE PRUEBA EXIMICION
//        lines.add(new Line(new Point(4d, 1d), new Point(10d, 6d)));

//        circles.add(new Circle("c1", 4d, 4d, 2d));
//        circles.add(new Circle("c2", 10d, 4d, 3d));
//        circles.add(new Circle("c3", 0d, 4d, 3d));
//        circles.add(new Circle("c4", -3d, 8d, 3d));
//        circles.add(new Circle("c5", -3d, 9d, 1d));

//        circles.addAll(generateCircles());

//        graph = GenerationData.generateGrafoEximicion();
//        graph.trianguloGrafo();
//        System.out.println(graph);


//        lines.add(new Line(10, -3, -37));
//        lines.add(new Line(10, 6, -102));
//        System.out.println(lines.get(0));

//        lines.add(new Line(new Point(4d,7d), new Point(7d,11d)));
//        lines.add(new Line( new Point(4d,5d), new Point(10d,9d)));
////
//        Line line = new Line(new Point(4d,1d), new Point(7d,11d));
//        lines.add(line);
//        Line line1 = new Line(new Point(9d,2d), new Point(3d,12d));
//        lines.add(line1);
//        System.out.println("Pendiente: " + line.getPendiente());
//

//        Point pi = GeometryUtil.getIntersection(lines.get(0), lines.get(1));
//        System.out.println(pi);
//        System.out.println("l1.y: " + lines.get(0).calculateY(pi.getX()));
//        System.out.println("l2.y: " + lines.get(1).calculateY(pi.getX()));
//        pointsIntersection.add(pi);


//        List<Line> lines = GeometryUtil.mapToLines("[+10x -3y -37 = 0, +5x +3y -51 = 0]");
//        for (Line l : lines) {
//            System.out.println(l);
//            System.out.println("Pendiente: " + l.getPendiente());
//        }
//

//        Circle c = new Circle(6d, 6d, 4d);
//        circles.add(c);


//        lines.addAll(GeometryUtil.mapToLines("[+1x +0y -3 =0, +0x +1y -2 =0]"));

        graph = GenerationData.generateGrafo();


//        graph = GenerationData.generateGeafoPoints();
        points.addAll(graph.getPoints());

        System.out.println(graph.countAristas(points));

//        graph.algoritmo2();
//        graph.delaunay();


//        List<Point> puntos = graph.getPoints();
//        Point a = buscarPorNombre(puntos, "G");
//        Point b = buscarPorNombre(puntos, "A");
//        Point c = buscarPorNombre(puntos, "E");
//
//        circles.add(GeometryUtil.createCircle(a, b, c));
        repaint();

    }

    private Point buscarPorNombre(List<Point> puntos, String nombre) {
        for (Point p : puntos) {
            if (p.getName().equalsIgnoreCase(nombre))
                return p;
        }
        return null;
    }



    private Point puntoMasCercano(Line line) {
        Point masCercano = null;
        double distanciaMin = Double.MAX_VALUE;

        for (Point p : points) {
            double distancia = Math.abs(line.getA() * p.getX() + line.getB() * p.getY() + line.getC()) / Math.sqrt(line.getA() * line.getA() + line.getB() * line.getB());

            if (distancia < distanciaMin) {
                distanciaMin = distancia;
                masCercano = p;
            }
        }
        System.out.println("MasCercano: " + masCercano.getX() + ", " + masCercano.getY());

        return masCercano;
    }


    private void dibujarPunto(Line line, Graphics2D g2d) {
        Point p = puntoMasCercano(line);
        if (p != null) {
            drawPoint(p, g2d, Color.RED);
        }
    }

    private void intersession(){
        if(circles.size() < 2){
            return;
        }

        List<Circle> union = new ArrayList<>();
        for (int i = 0; i < circles.size() ; i++) {
            Circle c = circles.get(i);
            for (int j = 0; j < circles.size(); j++) {
                Circle c1 = circles.get(j);

                Double x = c1.getCenterX() - c.getCenterX();
                Double y = c1.getCenterY() - c.getCenterY();

                Double distancia = Math.sqrt(x * x + y * y);

                if(distancia <= c1.getCenterX() + c.getCenterX()){
                    if(!circles.contains(c)){
                        union.add(c);
                    }
                    if(!circles.contains(c1)) {
                        union.add(c1);
                    }
                }
            }
        }
    }






    private void intersessionCirculos(Graphics2D g2d) {
        if (circles.size() < 2) return;
        List<Circle> circulos = new ArrayList<>();
        for (int i = 0; i < circles.size(); i++) {
            Circle c1 = circles.get(i);
            for (int j = i + 1; j < circles.size(); j++) {
                Circle c2 = circles.get(j);
                double x = c2.getCenterX() - c1.getCenterX();
                double y = c2.getCenterY() - c1.getCenterY();
                double distancia = Math.sqrt(x * x + y * y);


                // Hecharle un ojo para saber porque me daba error antes
                if (distancia <= c1.getRadius() + c2.getRadius()) {

                    if (!circulos.contains(c1)) circulos.add(c1);
                    if (!circulos.contains(c2)) circulos.add(c2);
                }
            }
        }


        for (Circle c : circles) {
            drawCircle(c, g2d, Color.BLACK);
        }


        for (Circle c : circulos) {
            drawCircle(c, g2d, Color.PINK);
        }


        System.out.println("Círculos que se intersectan: " + circulos.size());
    }




    public static List<Circle> generateCircles() {
        List<Circle> circles = new ArrayList<>();

        circles.add(new Circle("c1", 4d, 4d, 2d));
        circles.add(new Circle("c2", 10d, 4d, 3d));
        circles.add(new Circle("c3", 0d, 4d, 3d));
        circles.add(new Circle("c4", -3d, 8d, 3d));
        circles.add(new Circle("c5", -3d, 9d, 1d));


        return circles;
    }

    private boolean tieneAristas(Point p, Point q) {
        if (p == null || q == null) return false;
        if (p.getEdges() == null) return false;
        for (Edge e : p.getEdges()) {
            Point target = e.getTarget();
            if (target == null) continue;
            if (target.getName() != null && q.getName() != null) {
                if (target.getName().equalsIgnoreCase(q.getName())) return true;
            } else {
                if (target.equals(q)) return true;
            }
        }
        return false;
    }

    private Point puntoMedio(Point p1, Point p2) {
        double mx = (p1.getX() + p2.getX()) / 2.0;
        double my = (p1.getY() + p2.getY()) / 2.0;
        return new Point(null, mx, my);
    }


    private Line createPerpendicularBisector(Point p1, Point p2) {
        Point m = puntoMedio(p1, p2);

        double dx = p2.getX() - p1.getX();
        double dy = p2.getY() - p1.getY();


        double px = -dy;
        double py = dx;


        if (Math.abs(px) < 1e-9 && Math.abs(py) < 1e-9) {
            px = 1;
            py = 0;
        }


        Point q = new Point(null, m.getX() + px, m.getY() + py);


        return new Line(m, q);
    }



    public int ajusteXForm(Double pointX, String name) {
        int x = pointX.intValue() * sizeGrid;
        x = originX + x;

        double decX = DoubleUtils.getParteDecimal1erDigito(pointX);
        if (decX > 0) {
            //System.out.println("x: " + x + " decX: " + pointX);
            x += (pointX < 0 ? -1 : 1) * decX * ((double) sizeGrid / 10d);
            //System.out.println(name + " +x: " + ((pointX < 0 ? -1 : 1) * decX * ((double)SIZE_BETWEEN_POINTS / 10)));
        }
        return x;
    }

    private int ajusteYForm(Double pointY, String name) {
        int y = pointY.intValue() * sizeGrid;
        y = originY - y;

        double decY = DoubleUtils.getParteDecimal1erDigito(pointY);
        if (decY > 0) {
            //System.out.println("y: " + y + " decY: " + pointY);
            y += (pointY > 0 ? -1 : 1) * decY * ((double) sizeGrid / 10d);
            //System.out.println(name + " +y: " + ((pointY < 0 ? -1 : 1) * decY * ((double)SIZE_BETWEEN_POINTS / 10)));
        }
        return y;
    }


    private void drawPoints(List<Point> points, Graphics2D g2d, Color color) {
        for (Point point : points) {
            drawPoint(point, g2d, color);
        }
    }

    private void drawPoint(Point point, Graphics2D g2d, Color color) {
        g2d.setColor(color); // color relleno
        g2d.setPaint(color); // color del borde

        int x = ajusteXForm(point.getX(), point.getName());
        int y = ajusteYForm(point.getY(), point.getName());

        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setStroke(new BasicStroke(2)); // 1.5f

        g2d.fillOval(x - (widthPoint / 2), y - (widthPoint / 2), widthPoint, widthPoint); // rellenando circulo
        g2d.drawOval(x - (widthPoint / 2), y - (widthPoint / 2), widthPoint, widthPoint); // dibujando circulo
        if (point.getName() != null)
            g2d.drawString(point.getName(), x + widthPoint + 2, y + widthPoint);
    }

    private void drawLine(Point p, Point q, Graphics2D g2d, Color color) {
        g2d.setColor(color);

        int x = ajusteXForm(p.getX(), p.getName());
        int y = ajusteYForm(p.getY(), p.getName());

        int x2 = ajusteXForm(q.getX(), q.getName());
        int y2 = ajusteYForm(q.getY(), q.getName());

        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setStroke(new BasicStroke(2)); // 1.5f
        g2d.drawLine(x, y, x2, y2);
    }

    private void drawLine(Line line, Graphics2D g2d, Color color) {
//        line.setP(new Point(null, -20d, line.calculateY(-20d)));
//        line.setQ(new Point(null, 20d, line.calculateY(20d)));

        if (line.getP() == null && line.getQ() == null) {

            if (line.getA() == 0d) {
                line.setP(new Point(null, -20d, line.getC() * (-1)));
                line.setQ(new Point(null, 20d, line.getC() * (-1)));
            } else {
                line.setP(new Point(null, line.getC() * (-1), -20d));
                line.setQ(new Point(null, line.getC() * (-1), 20d));
            }

        }
        drawLine(line.getP(), line.getQ(), g2d, color);
    }

    private void drawLines(List<Line> lines, Graphics2D g2d, Color color) {
        for (Line line : lines) {
            drawLine(line, g2d, color);
        }
    }


    public void drawPolygons(List<Point> points, Graphics2D g2d, Color color) {
        if (points.isEmpty())
            return;

        g2d.setColor(color);

        int[] pointX = new int[points.size()];
        int[] pointY = new int[points.size()];
        int i = 0;
        for (Point point : points) {
            pointX[i] = ajusteXForm(point.getX(), point.getName());
            pointY[i] = ajusteYForm(point.getY(), point.getName());
            i++;
        }

        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setStroke(new BasicStroke(2)); // 1.5f
        g2d.drawPolygon(pointX, pointY, points.size());
    }

    private void drawGrid(Graphics2D g2d) {
        //System.out.println("width: "+ getWidth() + ", height: " + getHeight());
        Stroke originalStroke = g2d.getStroke();

        // CUADRICULAS
        int nroX = (-1) * (originX / sizeGrid); // x menor negativo
        int x = originX - Math.abs(nroX) * sizeGrid;
        while (x < getWidth()) {
            g2d.setColor(Color.LIGHT_GRAY);
            g2d.drawLine(x, 0, x, getHeight()); // lineas verticales en eje x

            g2d.setColor(Color.BLACK);
            g2d.drawString(String.valueOf(nroX), x, originY + 15); // numeros para eje x
            x += sizeGrid;
            nroX++;
        }

        int nroY = (originY / sizeGrid); // y mayor positivo
        int y = originY - Math.abs(nroY) * sizeGrid;
        while (y < getHeight()) {
            g2d.setColor(Color.LIGHT_GRAY);
            g2d.drawLine(0, y, getWidth(), y);// lineas horizontales en eje y

            g2d.setColor(Color.BLACK);
            g2d.drawString(String.valueOf(nroY), originX - 15, y); // numeros para eje y
            y += sizeGrid;
            nroY--;
        }

        // EJES X, Y
        g2d.setColor(Color.RED);
        g2d.setStroke(new BasicStroke(2));
        g2d.drawLine(originX, 0, originX, getHeight()); // Eje Y
        g2d.drawLine(0, originY, getWidth(), originY); // Eje X
    }

    private void drawCircle(Circle c, Graphics2D g2d, Color color) {
        g2d.setColor(color);


        int x = ajusteXForm(c.getCenterX() - c.getRadius(), c.getName());
        int y = ajusteYForm(c.getCenterY() + c.getRadius(), c.getName());


        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setStroke(new BasicStroke(2));

        int radius = c.getRadius().intValue() * sizeGrid * 2;

        g2d.drawOval(x, y, radius, radius);


    }

//    private void drawCircle(Circle c, Graphics2D g2d, Color color) {
//        g2d.setColor(color);
//
//        int centerX = ajusteXForm(c.getCenterX(), c.getName());
//        int centerY = ajusteYForm(c.getCenterY(), c.getName());
//        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
//        g2d.setStroke(new BasicStroke(2));
//
//        double radiusPix = c.getRadius() * sizeGrid;
//
//        // Coordenadas del borde superior izquierdo del óvalo
//        int x = (int) (centerX - radiusPix);
//        int y = (int) (centerY - radiusPix);
//        int diameter = (int) (2 * radiusPix);
//
//        g2d.drawOval(x, y, diameter, diameter);
//    }


    private void drawCircles(List<Circle> circles, Graphics2D g2d, Color color) {
        for (Circle circle : circles) {
            drawCircle(circle, g2d, color);
        }
    }

    public void drawGraph(GraphPoints g, Graphics2D g2d) {


        for (Point p : g.getPoints()) {
            for (Edge e : p.getEdges()) {
                if (e.getSource().equals(p)) {
                    Color color = e.isChecked() ? Color.RED : Color.LIGHT_GRAY;
                    drawLine(e.getSource(), e.getTarget(), g2d, color);
                }
            }
        }

        for (Point p : g.getPoints()) {
            drawPoint(p, g2d, p.isChecked() ? Color.RED : Color.black);
        }


    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);

        Graphics2D g2d = (Graphics2D) pnlMain.getGraphics();

        //drawDefaultFigures(g2d);

        drawGrid(g2d);
        drawPoints(points, g2d, Color.BLACK);
        drawPolygons(pointsHull, g2d, Color.RED);
        drawLines(lines, g2d, Color.blue);
        drawCircles(circles, g2d, Color.DARK_GRAY);
        drawGraph(graph, g2d);

//        dibujarPunto(lines.get(0), g2d);
//        intersessionCirculos(g2d);


    }

    private void drawDefaultFigures(Graphics2D g2d) {
        //g2d.setStroke(new BasicStroke(2)); // ancho del borde


        //Permite que nuestros dibujos se vean mas decentes
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setStroke(new BasicStroke(2)); // 1.5f

        // circle
        g2d.setColor(Color.black);
        int width = 1; // 1 4 8
        g2d.fillOval(200, 50, width, width); // rellenando circulo
        g2d.drawOval(200, 50, width, width); // dibujando circulo

        // text
        g2d.setColor(Color.red);
        g2d.drawString("A", 200, 50);
        //g2d.drawString("A", 200 + width + 2, 50);

        // line
        g2d.setColor(Color.blue);
        g2d.drawLine(200, 150, 400, 300);

        // polygone
        int[] valuesX = {200, 400, 500, 300};
        int[] valuesY = {500, 600, 400, 420};
        g2d.setColor(Color.orange);
        g2d.drawPolygon(valuesX, valuesY, valuesX.length);
    }

    public boolean hayInterseccionConArista(Line line) {
        for (Point p : points) {
            for (Edge e : p.getEdges()) {
                if (!e.isChecked()) continue;
                Point pi = GeometryUtil.getIntersection(line, e.getLine());
                if (pi != null) {
                    return true;
                } else {
                    if (GeometryUtil.intersectanEnMismaLinea(line, e.getLine())) {
//                    System.out.println("   intersectanEnMismaLinea");
//                    System.out.println("   line: " + line.getP() + "  " +  line.getQ());
//                    System.out.println("   arista: " + e.getLine().getP() + "  " +  e.getLine().getQ());
                        return true;
                    }
                }
            }
        }
        return false;
    }


    //HALLAR EL PUNTO MEDIO DE CADA ARISTA DEL GRAFO LUEGO DE ESO CREAR UNA RECTA Y LUEGO DE ESO DARLE LIMITES AL INICIO Y EL FINAL DEBE SER INFINITO


    public static void main(String[] args) {
        GeometryForm form = new GeometryForm();
    }
}
