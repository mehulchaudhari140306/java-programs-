
import java.awt.Button;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.Label;
import java.awt.TextField;



public class FirstApp2 extends Frame{
    Label l;
    TextField tf;
    Button b;
public FirstApp2(){
    super("My App");

 
        setLayout(new FlowLayout());
        
        l=new Label("Name");
        tf=new TextField(20);
        b=new Button("OK");
        
        add(l);
        add(tf);
        add(b); 

}

    public static void main(String[] args) {
        FirstApp2 f=new FirstApp2();
        f.setSize(500,500);
        f.setVisible(true);
        
    }
}
