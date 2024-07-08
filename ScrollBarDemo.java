import java.awt.Color;
import java.awt.Frame;
import java.awt.Scrollbar;
import java.awt.TextField;
import java.awt.event.AdjustmentEvent;
import java.awt.event.AdjustmentListener;

class MyFrame7 extends Frame implements AdjustmentListener
{
    Scrollbar red,green,blue;
    TextField tf;
    MyFrame7()
    {
        super("ScrollBar Demo");
        red=new Scrollbar(Scrollbar.HORIZONTAL,0,20,0,255);
        green=new Scrollbar(Scrollbar.HORIZONTAL,0,20,0,255);
        blue=new Scrollbar(Scrollbar.HORIZONTAL,0,20,0,255);
        tf=new TextField();

        tf.setBounds(50,50,300,50);
        red.setBounds(50,150,300,25 );
        green.setBounds(50,200,300,25 );
        blue.setBounds(50,250,300,25);

        setLayout(null);


        add(tf);
        add(red);
        add(blue);
        add(green);
       
        red.addAdjustmentListener(this);
        green.addAdjustmentListener(this);
        blue.addAdjustmentListener(this);


    }

 
    public void adjustmentValueChanged(AdjustmentEvent e) {
        tf.setBackground(new Color(red.getValue(),green.getValue(),blue.getValue()));
        
    }
}

public class ScrollBarDemo {
    public static void main(String[] args) {
        MyFrame7 f=new MyFrame7();
        f.setSize(500,500);
        f.setVisible(true);
  
    }
}
