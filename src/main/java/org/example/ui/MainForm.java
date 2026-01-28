package org.example.ui;

import org.example.graph.la2025.Edge;
import org.example.graph.la2025.GraphLA;
import org.example.graph.la2025.Vertex;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.Random;

/**
 * MainForm
 *
 * @author Marcos Quispe
 * @since 1.0
 */
public class MainForm extends JFrame implements IEventosGraficador {

    public static final int WIDTH_VERTEX = 25;

    private JPanel pnlMain;
    private JPanel pnlGrafo;
    private GraficadorPnl graficadorPnl;

    private JTextField txtValues;
    private JButton btnInsertarVertices;
    private JButton btnInsertarAristas;
    private JMenuBar menuBar = new JMenuBar(); // Window menu bar

    private GraphLA graphLA;

    public MainForm() throws HeadlessException {
        this.setTitle("Grafos");
        this.setContentPane(pnlMain);
        this.setVisible(true);
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        this.setSize(700, 500);

        this.setJMenuBar(menuBar);
        JMenu jmArchivos = new JMenu("Archivos"); // Create File menu
        menuBar.add(jmArchivos); // Add the file menu

        JMenuItem jmCargarGrafo = new JMenuItem("Cargar Grafo");
        jmArchivos.add(jmCargarGrafo);

        JMenuItem jmGuardarGrafo = new JMenuItem("Guardar Grafo");
        jmArchivos.add(jmGuardarGrafo);

        Font font1 = new Font("SansSerif", Font.PLAIN, 16); //Font.BOLD
        txtValues.setFont(font1);
        txtValues.setText("A,B,C");

        graficadorPnl = new GraficadorPnl(pnlGrafo.getWidth(), pnlGrafo.getHeight(), this);
        pnlGrafo.setLayout(null);
        pnlGrafo.add(graficadorPnl);
        pnlGrafo.setBackground(Color.YELLOW);

        //graphLA = new GraphLA();
        graphLA = createGraphDefault();
        showGraphx(graphLA);

//        graficadorPnl.insertVertices("A", "B", "C");
//        graficadorPnl.addVertice("A", 5, 5, WIDTH_VERTEX, WIDTH_VERTEX);
//        graficadorPnl.addVertice("B", 250, 5, WIDTH_VERTEX, WIDTH_VERTEX);

//        String valor = JOptionPane.showInputDialog("Ingrese un valor");
//        System.out.println("valor ingresado: " + valor);
//        JOptionPane.showMessageDialog(this,"valor ingresado: " + valor);

        btnInsertarVertices.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String[] values = txtValues.getText().split(",");
                for (String value : values) {
                    value = value.trim();
                    if (!graphLA.existVertice(value)) {
                        int x = new Random().nextInt(300);
                        int y = new Random().nextInt(300);
                        graphLA.addVertice(value);
                        graficadorPnl.addVertex(value, x, y, WIDTH_VERTEX, WIDTH_VERTEX);
                    } else {
                        System.out.println("ya existe");
                    }
                }
                if (graphLA.getCantVertices() > 1) {
                    graphLA.addAristas("A", "B");
                    graficadorPnl.addAristaDefault();
                }
            }
        });
        btnInsertarAristas.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // insertar aristas
                graficadorPnl.iterateComponents();
                JOptionPane.showMessageDialog(null, "Saludos StackOverflow! " + txtValues.getText());
                String[] values = txtValues.getText().split(",");
                for (String value : values) {
                    value = value.trim();
                    String[] vod = value.split("->");
                    graficadorPnl.addEdge(vod[0].trim(),vod[1].trim(),0);
                }
            }
        });

        JFrame jFrame = this;
        jmCargarGrafo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //JOptionPane.showMessageDialog(null, "clic cargar arbol");

                JFileChooser jf = new JFileChooser("C:\\Users\\sbmar\\Downloads");
                jf.setFileFilter(new FileNameExtensionFilter("TEXT FILES", "txt"));
                int returnVal = jf.showOpenDialog(jFrame);
                if (returnVal == JFileChooser.APPROVE_OPTION) {
                    File file = jf.getSelectedFile();
                    System.out.println("File: " + file.getName());
                    System.out.println("File: " + file.getPath());
                }
            }
        });

        //repaint();
    }

    private GraphLA createGraphDefault() {
        GraphLA g = new GraphLA();
        g.addVertices("A", "B", "C", "D", "E", "F", "G");
        g.addArista("A", "B", 5d);
        g.addArista("A", "C", 8d);
        g.addArista("A", "D", 7d);
        g.addArista("B", "D", 9d);
        g.addArista("B", "F", 3d);
        g.addArista("C", "D", 6d);
        g.addArista("C", "G", 4d);
        g.addArista("D", "E", 3d);
        g.addArista("D", "G", 5d);
        g.addArista("D", "F", 6d);
        g.addArista("E", "G", 9d);
        g.addArista("E", "F", 5d);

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

        return g;
    }

    private void showGraphx(GraphLA g) {
        for (int i = 0; i < g.getCantVertices(); i++) {
            int x = new Random().nextInt(300);
            int y = new Random().nextInt(300);

            Vertex v = g.getVertex(i);
            graficadorPnl.addVertex(v.getValue(), x, y, WIDTH_VERTEX, WIDTH_VERTEX);
        }

        for (int i = 0; i < g.getCantVertices(); i++) {
            Vertex v = g.getVertex(i);
            showGraphxArista(v);
        }
    }

    private void showGraphxArista(Vertex v) {
        for (Edge edge : v.getEdges()) {
            if (!graficadorPnl.existEdge(edge.getSource().getValue(), edge.getTarget().getValue())) {
                graficadorPnl.addEdge(edge.getSource().getValue(), edge.getTarget().getValue(), edge.getWeight());
                showGraphxArista(edge.getTarget());
            }
        }
    }

    public void graficarVertice(int x, int y, String value, Graphics2D g2d) {
        g2d.setColor(Color.yellow);
        g2d.fillOval(x, y, WIDTH_VERTEX, WIDTH_VERTEX); // rellenando circulo 1
        g2d.setPaint(Color.black); // color del borde
        g2d.drawOval(x, x, WIDTH_VERTEX, WIDTH_VERTEX); // dibujando circulo 1
        Font font1 = new Font("SansSerif", Font.PLAIN, 16); //Font.BOLD
        g2d.setFont(font1);
        g2d.drawString("" + value, x + 18, y + 33);
    }

    @Override
    public void aristaInsertada(String vOrigen, String vDestino) {
        System.out.println("aristaInsertada from");
        graphLA.addAristas(vOrigen, vDestino);
        graphLA.print();
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);
        //super.paint(pnlGrafo.getGraphics());
//        Graphics2D g2d = (Graphics2D) pnlGrafo.getGraphics();
////        g2d.setStroke(new BasicStroke(2)); // ancho del borde
//
//        graficarVertice(0, 0, "a", g2d);
//        graficarVertice(150, 150, "a", g2d);

//        g2d.setColor(Color.yellow);
//        g2d.fillOval(0, 0, 50, 50); // rellenando circulo 1
//        g2d.setPaint(Color.black); // color del borde
//        g2d.drawOval(0, 0, 50, 50); // dibujando circulo 1
//        //g2d.drawString("C1", 0, 0);
//        g2d.drawString("C1", 0 + 18, 0 + 33);
//
//        g2d.setColor(Color.cyan);
//        g2d.fillOval(150, 150, 50, 50); // rellenando circulo 2
//        g2d.setPaint(Color.blue); // color del borde
//        g2d.drawOval(150, 150, 50, 50); // dibujando circulo 2
//        //g2d.drawString("C2", 150, 150);
//        g2d.drawString("C2", 150 + 18, 150 + 33);
//
//        double hipotenusa = Math.sqrt(Math.pow(150d - 0d, 2d) + Math.pow(150 - 0, 2));
//        double angulo = Math.toDegrees(Math.asin((double)(150 - 0) / hipotenusa));
//
//        int hipotenusaCirculo = 50 / 2;
//        int xDif = (int)(Math.sin(angulo) * hipotenusaCirculo);
//        System.out.printf("hipotenusa: %s, angulo: %s, xDif: %s", hipotenusa, angulo, xDif);
//        System.out.println();
//
//        // dibujando recta
//        g2d.setColor(Color.black);
////        g2d.drawLine(0 + 25+ 25, 0 + 25 + 25, 150 + 25 -25, 150 + 25 - 25);
////        g2d.drawLine(0 + 25, 0 + 25, 150 + 25 - xDif + 2, 150 + 25 - xDif + 2);
//        g2d.drawLine(0 + 25 + xDif - 2, 0 + 25 + xDif - 2, 150 + 25 - xDif + 2, 150 + 25 - xDif + 2);
    }

    public static void main(String[] args) {
        MainForm form = new MainForm();
    }

}
