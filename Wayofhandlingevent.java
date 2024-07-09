import java.awt.Button;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.TextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class MyListener implements ActionListener
    {
        MyFramef f1;
        public MyListener(MyFramef frame) {
            this.f1 = frame;
        }
        
        public void actionPerformed(ActionEvent e) {
            f1.count++;
            f1.tf.setText(String.valueOf(f1.count));
        }
        
    }    

class MyFramef extends Frame
{
    TextField tf;
    Button b;
    int count=0;
    
    MyFramef()
    {
        super("Event Demo");
        
        tf=new TextField("0",10);
        b=new Button("Click");
        
        setLayout(new FlowLayout());
        add(tf);
        add(b);

        b.addActionListener(new MyListener(this));
        
       // b.addActionListener((ActionEvent ae)-> {count++;tf.setText(String.valueOf(count));});
    }
    /*class MyListener implements ActionListener
    {
        public void actionPerformed(ActionEvent e) {
            count++;
            tf.setText(String.valueOf(count));
        }*/
        
    }


public class Wayofhandlingevent {
    public static void main(String[] args) {
        MyFramef f=new MyFramef();
        f.setSize(500,500);
        f.setVisible(true);
    }
}
