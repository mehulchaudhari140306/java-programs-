
import java.awt.Color;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

class MyFrameh  extends Frame{
    int x=0,y=0;

    MyFrameh()
    {
        super("Painting");

        addMouseMotionListener(new MouseAdapter(){
            public void mouseMoved(MouseEvent me)
            {
                x=me.getX();
                y=me.getY();
                repaint();
            }
        });

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we){
                System.exit(0);
            }
        });


    }

    public void paint(Graphics g)
    {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial",Font.ITALIC,30));
        g.drawString("Hello", x, y);
    }
}


public class Painting {
    public static void main(String[] args) {
        MyFrameh f=new MyFrameh();
        f.setSize(500,500);
        f.setVisible(true);
    }
}
