public class PointNomme extends Point implements Nomme {
    private String nom;
    public PointNomme(double x, double y, String nom) {
        super(x, y);
        this.nom = nom;
        
    }
    public String getNom() {
        return nom;
    }
    public void afficher() {
        System.out.println("Nom du point : " + getNom());
        System.out.println("Coordonnées : (" + getX() + ", " + getY() + ")");
    }
}