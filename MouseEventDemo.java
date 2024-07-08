import java.awt.Frame;
import java.awt.Label;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

class MyFramec extends Frame implements MouseListener,MouseMotionListener
{
    Label l1,l2;

    public MyFramec()
    {
        super("MouseEvent Demo");
        l1=new Label("");
        l2=new Label("");
        setLayout(null);
        l1.setBounds(10,50,100,10);
        add(l1);
        addMouseListener(this);
        addMouseMotionListener(this);
        
    }

    public void mouseClicked(MouseEvent e) {
        l1.setText("Mouse Clicked");
    }

    public void mousePressed(MouseEvent e) {
        l1.setText("Mouse Pressed");

    }

    public void mouseReleased(MouseEvent e) {
        l1.setText("Mouse Released");        

    }

    public void mouseEntered(MouseEvent e) {
        l1.setText("Mouse Entered");

    }

    public void mouseExited(MouseEvent e) {
        l1.setText("Mouse Exited");

    }

    public void mouseDragged(MouseEvent e) {
        l1.setText("Mouse Dragged");

    }

    public void mouseMoved(MouseEvent e) {
        l1.setText("Mouse Moved");
        l2.setText("("+e.getX()+","+e.getY()+")");
    }
}


public class MouseEventDemo {
    public static void main(String[] args) {
        MyFramec f=new MyFramec();
        f.setSize(500,500);
        f.setVisible(true);
    }
}
