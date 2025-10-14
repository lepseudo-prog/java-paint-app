import java.io.Serializable;
import java.awt.Graphics;
public class Point extends Figure implements Cloneable, Serializable{ 

    private double x;
	private double y;
    public Point(double x, double y)
    {
	    this.x = x;
	    this.y = y;
    }
    public double getX()
    {
	    return x;
    }
    public double getY()
    {
	    return y;
    }
    public void setX(double x)
    {
	    this.x = x;
    }
    public void setY(double y)
    {
	    this.y = y;
    }
    public String ToString(double attribut) {
        String str = String.valueOf(attribut);
        return str;
    }
    public double distance(Point autre)
    {
	    double resultat = Math.sqrt(Math.pow(autre.getX() - getX(), 2) + Math.pow(autre.getY() - getY(), 2));
	    return resultat;
    }
    public void translater(double dx, double dy) {
        this.setX(this.getX() + dx);
        this.setY(this.getY() + dy);
    }
    public void afficher(){
        System.out.println(ToString(getX())+" "+ToString(getY()));
    }
    public boolean equals(Point Ob){
        if (this.x == Ob.getX() && this.y == Ob.getY()){
            return true;
        }
        else {
            return false;
        }
    }
    public Object clone() throws CloneNotSupportedException {
        return super.clone(); // Utilisation de la méthode clone de la classe Object
    }
    public void paint(Graphics g) {
        int xInt = (int) Math.round(x);
        int yInt = (int) Math.round(y);
        g.fillOval(xInt - 2, yInt - 2, 4, 4); // Dessine un petit cercle pour représenter le point
    }
    
}