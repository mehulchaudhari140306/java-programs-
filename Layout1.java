import java.awt.BorderLayout;
import java.awt.Button;
import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.Panel;

class MyFrame8 extends Frame
{
    Button b1,b2,b3,b4,b5,b6;

    public MyFrame8()
    {
        b1=new Button("One");
        b2=new Button("Two");
        b3=new Button("Three");
        b4=new Button("Four");
        b5=new Button("Five");
        b6=new Button("Six");

       /*FlowLayout f = new FlowLayout();
        f.setAlignment(FlowLayout.RIGHT);
        setLayout(f);*/

        add(b1, BorderLayout.EAST);
        add(b2,BorderLayout.WEST);
        add(b3,BorderLayout.SOUTH);
        add(b4,BorderLayout.NORTH);
        add(b5,BorderLayout.CENTER);

        Panel p=new Panel();
        p.setLayout(new GridLayout(3,1));
        p.add(new Button("mon"));
        p.add(new Button("tue"));
        p.add(new Button("wed"));

        add(p,BorderLayout.EAST);
        
        //add(b6);
        
    }


}

public class Layout1 {
    public static void main(String[] args) {
        MyFrame8 f=new MyFrame8();
        f.setSize(500,500);
        f.setVisible(true);
        
    }
}
