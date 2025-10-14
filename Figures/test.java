import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;


public class test {
    public static void main(String args[])
    {
        //testPolymorphisme();
        //testequalspoint();
        //testequalssegment();
        //testequalCercle();
        //testSerialization();
	}
    
    public static void testPoint() {
        Point p = new Point(3, 5);
        System.out.println("Coordonnées initiales du point : ");
        p.afficher();
        p.translater(4, 4);
        System.out.println("Coordonnées après translation : ");
        p.afficher();
    }
    
    public static void testSegment() {
        Point point1 = new Point(1, 2);
        Point point2 = new Point(4, 6);
        
        Segment segment = new Segment(point1, point2);
        
        System.out.println("Longueur du segment : " + segment.getLongueur());
        Point milieu = segment.getCentre();
        System.out.println("Milieu du segment : (" + milieu.getX() + ", " + milieu.getY() + ")");
    }
    public static void testCercle() {
        Point centre = new Point(0, 0);
        double rayon = 5;
        Cercle cercle1 = new Cercle(centre, rayon);
        System.out.println("Cercle 1 :");
        cercle1.afficher();

        Point p1 = new Point(1, 1);
        double rayon2 = 9;
        Cercle cercle2 = new Cercle(p1, rayon2);
        System.out.println("Cercle 2 :");
        cercle2.afficher();
        
    }
    public static void testPolymorphisme(){
        Point point1 = new PointNomme(1, 2, "point 1");
        Point point2 = new PointNomme(15, 6, "point 2");
        
        Segment segment = new Segment(point1, point2);
        
        segment.afficher();
    }
    public static void testequalspoint(){
        Point point1 = new Point(54,2);
        Point point2 = new Point(54,2);
        System.out.println("Point 1 : ");
        point1.afficher();
        System.out.println("Point 2 : ");
        point2.afficher();
        System.out.println(point1.equals(point2));
    }
    public static void testequalssegment(){
        Point point1 = new Point(54,2);
        Point point2 = new Point(10,2);

        Point point3 = new Point(54,4);
        Point point4 = new Point(10,4);

        Segment s1 = new Segment(point1, point2);
        Segment s2 = new Segment(point3, point4);
        System.out.println("S1 : ");
        s1.afficher();
        System.out.println("S2 : ");
        s2.afficher();

        System.out.println(s1.equals(s2));
        System.out.println("distance p1-2: "+point1.distance(point2));
        System.out.println("distance p3-4: "+point3.distance(point4));
        
    }

    public static void testequalCercle(){
        Point p1 = new Point(12,34);
        Cercle c1 = new Cercle(p1,16);
        Point p2 = new Point(12,34);
        Cercle c2 = new Cercle(p2,16);
        System.out.println(c1.equals(c2));
    }
    public static void testSerialization() {
        try {
            Point point = new Point(10.0, 20.0);
            ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("point.ser"));
            out.writeObject(point);
            out.close();
            System.out.println("Point serialized successfully.");

        } catch (IOException e) {
            System.err.println("IOException: " + e.getMessage());
            e.printStackTrace();
        }
    }
    public static void testStructures() {
        ArrayList<Figure> listeFigures = new ArrayList<>();

        Point point = new Point(10.0, 20.0);
        Cercle cercle = new Cercle(new Point(30.0, 40.0), 5.0);
        PointNomme pointNomme = new PointNomme(50.0, 60.0, "A");

        listeFigures.add(point);
        listeFigures.add(cercle);
        listeFigures.add(pointNomme);

        System.out.println("Liste de figures :");
        for (Figure figure : listeFigures) {
            figure.afficher();
        }

        for (Figure figure : listeFigures) {
            figure.translater(10.0, 10.0);
}
        System.out.println("\nListe de figures après translation :");
        for (Figure figure : listeFigures) {
            figure.afficher();
        }

        Point pointRecherche = new Point(40.0, 50.0);
        boolean figureTrouvee = false;
        for (Figure figure : listeFigures) {
            if (figure.equals(pointRecherche)) {
                figureTrouvee = true;
                break;
            }
        }

        if (figureTrouvee) {
            System.out.println("trouve");
        } else {
            System.out.println("pas found");
        }
    }
    public static void testPolygone() {
        List<Point> points = new ArrayList<>();
        points.add(new Point(1, 1));
        points.add(new Point(2, 3));
        points.add(new Point(4, 2));

        Polygone polygone = new Polygone(points);

        System.out.println("Polygone avant translation :");
        polygone.afficher();

        polygone.translater(3, 5);

        System.out.println("\nPolygone après translation :");
        polygone.afficher();

        try {
            Polygone clonePolygone = (Polygone) polygone.clone();

            System.out.println("\nClone du polygone :");
            clonePolygone.afficher();

            System.out.println("\nComparaison entre le polygone original et son clone : " + polygone.equals(clonePolygone));
        } catch (CloneNotSupportedException e) {
            System.out.println("Clonage non supporté.");
        }
    }
    
}