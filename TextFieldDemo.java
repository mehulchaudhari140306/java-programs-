
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.Label;
import java.awt.TextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.TextEvent;
import java.awt.event.TextListener;


 class MyFrame3 extends Frame{
    Label l1,l2;
    TextField tf;

    MyFrame3(){
        super("TextField Demo");

        l1=new Label("No Text is Entered yet");
        l2=new Label("Enter key is not yet hit");
        tf=new TextField(20);

        
        Handler h=new Handler();
    
        
        tf.addTextListener(h);
        tf.addActionListener(h);
        
        setLayout(new FlowLayout());
        add(l1);
        add(tf);
        add(l2);

    }
    class Handler implements TextListener,ActionListener{

        @Override
        public void textValueChanged(TextEvent te) {
            l1.setText(tf.getText());
           
            
        }
    
        @Override
        public void actionPerformed(ActionEvent ae) {
            l2.setText(tf.getText());
            
            
        }
        
    }
    
}



public class TextFieldDemo {
    public static void main(String args[]){
        MyFrame3 f=new MyFrame3();
        f.setSize(400, 400);
        f.setVisible(true);

    }
}
