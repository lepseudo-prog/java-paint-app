import java.io.Serializable;
import java.awt.Graphics;
public class Segment extends Figure implements Cloneable, Serializable {
    private Point p1;
    private Point p2;
    
    public Segment(Point p1, Point p2) {
        this.p1 = p1;
        this.p2 = p2;
    }
    
    public double getLongueur() {
        return p1.distance(p2);
    }
    
    public Point getCentre() {
        double midX = (p1.getX() + p2.getX()) / 2;
        double midY = (p1.getY() + p2.getY()) / 2;
        return new Point(midX, midY);
    }
   public void translater(double dx, double dy) {
        p1.translater(dx, dy);
        p2.translater(dx, dy);
    }
    public void afficher() {
        System.out.println("Point 1 : (" + p1.getX() + ", " + p1.getY() + ")");
        System.out.println("Point 2 : (" + p2.getX() + ", " + p2.getY() + ")");
    }
    public boolean equals(Segment Ob){
        if (this.getLongueur() == Ob.getLongueur()){
            return true;
        }
        else
        {
            return false;
        }
        
    }
    public Object clone() throws CloneNotSupportedException {
        Point p1Clone = (Point) p1.clone();
        Point p2Clone = (Point) p2.clone();
        return new Segment(p1Clone, p2Clone);
    }
    public void paint(Graphics g) {
        g.drawLine((int) Math.round(p1.getX()), (int) Math.round(p1.getY()),
                    (int) Math.round(p2.getX()), (int) Math.round(p2.getY()));
    }
    public void setPoint2(Point point2) {
        this.p2 = point2;
    }
}