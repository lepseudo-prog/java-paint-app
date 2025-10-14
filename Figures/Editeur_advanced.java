import java.util.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Editeur_advanced extends JPanel implements MouseListener, ActionListener,MouseMotionListener {
    private Point pointInitSeg;
    private Point pointFinal; // Point final pour définir le rayon du cercle ou le segment
    private boolean isDragging = false;

    private JButton circleButton;
    private JButton pointButton;
    private JButton segmentButton;
    private JButton polygonButton;
    private JButton finishPolygonButton;
    private String selectedShape;
    private ArrayList<Figure> liste;
    private ArrayList<Point> currentPolygonPoints;

    private Point startPoint; // Starting point for defining the circle
    private Point endPoint; // End point for defining the circle
    private boolean isDefiningCircle;

    public Editeur_advanced() {
        setLayout(new FlowLayout(FlowLayout.CENTER));

        circleButton = new JButton("Cercle");
        pointButton = new JButton("Point");
        segmentButton = new JButton("Segment");
        polygonButton = new JButton("Polygone");
        finishPolygonButton = new JButton("Finir le tracé du Polygone");

        selectedShape = "";

        circleButton.addActionListener(this);
        pointButton.addActionListener(this);
        segmentButton.addActionListener(this);
        polygonButton.addActionListener(this);
        finishPolygonButton.addActionListener(this);

        this.add(circleButton);
        this.add(pointButton);
        this.add(segmentButton);
        this.add(polygonButton);
        this.add(finishPolygonButton);

        liste = new ArrayList<>();
        this.addMouseListener(this);
        this.addMouseMotionListener(this);

        startPoint = null;
        endPoint = null;
        isDefiningCircle = false;

        currentPolygonPoints = new ArrayList<>();

    }

    public void paint(Graphics gc) {
        super.paint(gc);
        for (Figure f : liste) {
            f.paint(gc);
        }
        if (isDragging && pointInitSeg != null && pointFinal != null) {
            if (selectedShape.equals("Segment")) {
                gc.setColor(Color.BLUE);
                gc.drawLine((int)pointInitSeg.getX(), (int)pointInitSeg.getY(), (int)pointFinal.getX(), (int)pointFinal.getY());
            }
        }
        if (isDefiningCircle && startPoint != null && endPoint != null) {
            if (selectedShape.equals("Cercle")) {
                gc.setColor(Color.BLUE);
                int x = (int) Math.round(startPoint.getX() - startPoint.distance(endPoint)); // Adjust the x position
                int y = (int) Math.round(startPoint.getY() - startPoint.distance(endPoint)); // Adjust the y position
                int diameter = (int) Math.round(startPoint.distance(endPoint) * 2); // Calculate diameter
                gc.drawOval(x, y, diameter, diameter);
            }
        }
    }

    public void actionPerformed(ActionEvent e) {
        // Réinitialisation des couleurs de tous les boutons
        circleButton.setBackground(null);
        pointButton.setBackground(null);
        segmentButton.setBackground(null);
        polygonButton.setBackground(null);
        finishPolygonButton.setBackground(null);

        JButton sourceButton = (JButton) e.getSource();
        selectedShape = sourceButton.getText(); // Mise à jour de la forme sélectionnée

        // Changement de couleur du bouton sélectionné
        sourceButton.setBackground(Color.GREEN);
        if (selectedShape.equals("Finir le tracé du Polygone")) {
            System.out.println("invoked");
            Polygone newPoly = new Polygone();
            for (Point p : currentPolygonPoints) {
                newPoly.add(p);
            }
            liste.add(newPoly);
            currentPolygonPoints.clear();
        }
        repaint();
    }

    public void mouseClicked(MouseEvent e) {
        int x = e.getX();
        int y = e.getY();
        Point p = new Point(x, y);
        if (selectedShape.equals("Point")) {
            liste.add(p);
        }
        else if (selectedShape.equals("Polygone")) {
            currentPolygonPoints.add(p);
            System.out.println(currentPolygonPoints);
        }
        repaint();
        System.out.println(liste);
    }

    public void mousePressed(MouseEvent e) {
        int x = e.getX();
        int y = e.getY();
        pointInitSeg = new Point(x, y);
        pointFinal = null;
        isDragging = true;
        System.out.println("pressed");
        startPoint = new Point(x, y);
        isDefiningCircle = true;
        repaint();
    }

    public void mouseEntered(MouseEvent e) {}

    public void mouseReleased(MouseEvent e) {
        int x = e.getX();
        int y = e.getY();
        if (selectedShape.equals("Segment")) {
            pointFinal = new Point(x, y);
                Segment segment = new Segment(pointInitSeg, pointFinal);
                liste.add(segment);
        }
        System.out.println("released");
        pointInitSeg = null;
        pointFinal = null;
        isDragging = false;
        if (selectedShape.equals("Cercle")) {
        if (isDefiningCircle) {
            endPoint = new Point(x, y);
            double radius = startPoint.distance(endPoint); // Calculate distance as radius
            Cercle cercle = new Cercle(startPoint, radius);
            liste.add(cercle);
            startPoint = null;
            endPoint = null;
            isDefiningCircle = false;
            repaint();
        }}
        repaint();
    }
    public void mouseDragged(MouseEvent e) {
        int x = e.getX();
        int y = e.getY();

        // Mettre à jour le point final lors du glissement de la souris
        pointFinal = new Point(x, y);
        if (isDefiningCircle) {
            endPoint = new Point(e.getX(), e.getY());
            repaint();
        }

        // Redessiner le panneau pour afficher le rayon ou le segment en cours de définition
        repaint();
    }

    public void mouseExited(MouseEvent e) {}
    public void mouseMoved(MouseEvent e){}
}
