import java.awt.Graphics;
import java.io.Serializable;
public class Cercle extends Figure implements Cloneable, Serializable {
    private double rayon;

    public Cercle(Point centre, double rayon) {
        this.centre = centre;
        this.rayon = rayon;
    }

    public void afficher() {
        System.out.println("Centre : " + centre.ToString(centre.getX()) + ", " + centre.ToString(centre.getY()));
        System.out.println("Rayon : " + centre.ToString(rayon));
    }
    public double getRayon(){
        return this.rayon;
    }
    public void setRayon(double newrayon){
        this.rayon = newrayon;
    }
    public void translater(double dx, double dy) {
        centre.translater(dx, dy);
    }
    public boolean equals(Cercle Ob){
        if (this.getCentre().equals(Ob.getCentre())&&this.rayon == Ob.getRayon()) {
            return true;
        }
        else {
            return false;
        }
    }
    public Object clone() throws CloneNotSupportedException {
        Point centreClone = (Point) centre.clone();
        return new Cercle(centreClone, this.rayon);
    }
    public void paint(Graphics g) {
        int x = (int) Math.round(centre.getX() - rayon);
        int y = (int) Math.round(centre.getY() - rayon);
        int diameter = (int) Math.round(rayon * 2);
        g.drawOval(x, y, diameter, diameter); // Dessine un cercle
    }
}