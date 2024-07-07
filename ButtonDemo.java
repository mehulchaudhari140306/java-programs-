
import java.awt.Button;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.Label;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class MyFrame extends Frame implements ActionListener{
    int count=0;
    Label l;
    Button b;
    public MyFrame(){
        
        super("Button Demo");
        
        l=new Label("    "+count);
        b=new Button("Click");
        b.addActionListener(this);
        
        
        setLayout(new FlowLayout());
        add(l);
        add(b);
    }
    public void actionPerformed(ActionEvent e) {
        count++;
        l.setText("  "+count);   
    }
    
} 

public class ButtonDemo {
    public static void main(String[] args) {
        MyFrame f=new MyFrame();
        f.setSize(500,500);
        f.setVisible(true);
        
    }
}
