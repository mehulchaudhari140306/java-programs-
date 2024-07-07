import java.awt.Button;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.TextField;
public class FirstApp {
    static int count=0;
    public static void main(String args[])
    {
        Frame f=new Frame();
        f.setTitle("My First Window App");
        Button b=new Button("Ok");
        TextField tf=new TextField(20);
        f.add(tf);

        f.setLayout(new FlowLayout());

        b.addActionListener((e)->tf.setText("Clicked "+count++));

        f.add(b);

        f.setSize(300, 300);
        f.setVisible(true);
    }
}
