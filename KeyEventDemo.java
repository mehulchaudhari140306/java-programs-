import java.awt.Frame;
import java.awt.Label;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.Date;

class MyFrameb extends Frame implements KeyListener
{
    Label l1,l2,l3,l4;
    public MyFrameb()
    {
        super("KeyEvent Demo");
        l1=new Label("");
        l2=new Label("");        
        l3=new Label("");
        l4=new Label("");

        setLayout(null);

        l1.setBounds(30,40,100,20);
        l2.setBounds(30, 70,100,20);
        l3.setBounds(30,90,100,20);
        l4.setBounds(30,110,200,20);

        add(l1);
        add(l2);
        add(l3);
        add(l4);
        
        addKeyListener(this);
    }
    
    public void keyPressed(KeyEvent e) {
        l1.setText("Key is pressed");
        l2.setText("");
    }

    
    public void keyReleased(KeyEvent e) {
        l2.setText("Key is Released");
        l1.setText("");
        l3.setText("");
        l4.setText("");
    }

    public void keyTyped(KeyEvent e) {
        l3.setText("key Typed");
        l4.setText(new Date(e.getWhen())+"");
    }

}

public class KeyEventDemo {
    public static void main(String[] args) {
        MyFrameb f=new MyFrameb();
        f.setSize(500,500);
        f.setVisible(true);
        
    }
}
