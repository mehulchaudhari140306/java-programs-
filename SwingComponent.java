import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
class MyFramej extends JFrame implements ActionListener
{
    JLabel l;
    JButton b1,b2;
    int count=0;
    MyFramej()
    {
        
        super("Swing Demo");

        l=new JLabel("Clicked "+count+" Times");
        b1=new JButton("Click");
        b2=new JButton("Close");

        getRootPane().setDefaultButton(b1);

        add(l);
        add(b1);
        add(b2);

        setLayout(new FlowLayout());
        b1.addActionListener(this);
        b2.addActionListener(this);


    }

  
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==b1)
        {
            count++;
            l.setText("Clicked "+count+" Times");
        }
        else
        {
            l.setText("Closed");
            count=0;
        }
    }

}
public class SwingComponent {
    public static void main(String[] args) {
        MyFramej f = new MyFramej();
        f.setSize(500, 500);
        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        
    }
}
