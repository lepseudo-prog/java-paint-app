import java.util.ArrayList;
import java.util.List;
import java.awt.Graphics;
public class Polygone extends Figure implements Cloneable {
    private List<Point> points;

    public Polygone() {
        this.points = new ArrayList<>();
    }

    public Polygone(List<Point> points) {
        this.points = points;
    }

    public boolean add(Point p) {
        return points.add(p);
    }

    public void translater(double dx, double dy) {
        for (Point point : points) {
            point.translater(dx, dy);
        }
    }

    public void afficher() {
        for (Point point : points) {
            point.afficher();
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Polygone)) return false;
        Polygone other = (Polygone) obj;
        if (points.size() != other.points.size()) return false;
        for (int i = 0; i < points.size(); i++) {
            if (!points.get(i).equals(other.points.get(i))) return false;
        }
        return true;
    }

    public Object clone() throws CloneNotSupportedException {
        List<Point> clonedPoints = new ArrayList<>();
        for (Point point : points) {
            clonedPoints.add((Point) point.clone());
        }
        return new Polygone(clonedPoints);
    }
    public void paint(Graphics g) {
        if (points.size() > 1) {
            int[] xPoints = new int[points.size()];
            int[] yPoints = new int[points.size()];
            for (int i = 0; i < points.size(); i++) {
                xPoints[i] = (int) points.get(i).getX();
                yPoints[i] = (int) points.get(i).getY();
            }
            g.drawPolygon(xPoints, yPoints, points.size());
        }
    }
    
    
    
    
    
    
}

