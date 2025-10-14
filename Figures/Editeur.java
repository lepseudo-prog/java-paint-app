import java.util. *;
import javax.swing. *;
import java.awt. *;
import java.awt.event. *;
public class Editeur extends JPanel implements MouseListener{
    private ArrayList<Figure> figures;
    public Editeur(){
        figures = new ArrayList<>();
        this.addMouseListener(this);

    }
    public void paint(Graphics gc){
        super.paint(gc);
        for(Figure f:figures) {
            f.paint(gc);
        }
    }
    public void createMenuBar(){

    }
    public void mouseClicked(MouseEvent e){}
    public void mousePressed(MouseEvent e){}
    public void mouseEntered(MouseEvent e){}
    public void mouseReleased(MouseEvent e){}
    public void mouseExited(MouseEvent e){}
}
