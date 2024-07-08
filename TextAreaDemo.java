import java.awt.Button;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.Label;
import java.awt.TextArea;
import java.awt.TextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.TextEvent;
import java.awt.event.TextListener;

class MyFrame5 extends Frame implements ActionListener,TextListener{
    TextField tf;
    TextArea ta;
    Label l1;
    Button b;

    MyFrame5()
    {
        super("TextArea Demo");
        l1=new Label("No text Entered");
        ta=new TextArea(10, 30);
        tf=new TextField(20);
        b=new Button("Click");

        setLayout(new FlowLayout());

        add(ta);
        add(l1);
        add(tf);
        add(b);

        b.addActionListener(this);
        ta.addTextListener((TextListener) this);

    }

    public void actionPerformed(ActionEvent ae)
    {
        ta.insert(tf.getText(), ta.getCaretPosition());
        
    }
    public void textValueChanged(TextEvent te) {
    
        
        l1.setText("press the Click Button to save");
    }
}



public class TextAreaDemo {
    public static void main(String[] args) {
        MyFrame5 f=new MyFrame5();
        f.setSize(400, 400);
        f.setVisible(true);
        
    }
}
