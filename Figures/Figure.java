import java.awt.Graphics;
abstract public class Figure {
    protected Point centre;

    public Point getCentre() {
        
        return centre;
    };
    
    abstract public void translater(double dx, double dy);
    
    abstract public void afficher();

    public String ToString(double attribut) {
        String str = String.valueOf(attribut);
        return str;
    }
    public abstract void paint(Graphics gc);
}