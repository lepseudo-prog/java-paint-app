import javax.swing.*;
public class Main {
    public static void main(String[] args) {
        JFrame fen = new JFrame();
        fen.setSize(800,600);
        fen.setTitle("Mon éditeur");
        fen.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Editeur_advanced editeur = new Editeur_advanced();
        fen.add(editeur);
        fen.setVisible(true);

    }
}