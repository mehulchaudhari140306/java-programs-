import java.awt.CheckboxMenuItem;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.Menu;
import java.awt.MenuBar;
import java.awt.MenuItem;
import java.awt.TextField;
import java.awt.event.ActionEvent;
import java.awt.event.ItemEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

class MyFrameg extends Frame
{
    
    Menu file,sub;
    
    MenuItem open,save,close,closeall;
    CheckboxMenuItem auto;
    
    TextField tf;
    
    MyFrameg()
    {
        super("Menu Demo");

        open=new MenuItem("Open");
        save=new MenuItem("Save");
        close=new MenuItem("Close");
        closeall=new MenuItem("Close All");

        auto=new CheckboxMenuItem("AutoSave");

        file=new Menu("File");
        sub=new Menu("Close");

        file.add(open);
        file.add(save);
        file.add(sub);
        file.add(auto);

        sub.add(close);
        sub.add(closeall);

        MenuBar mb=new MenuBar();
        mb.add(file);
        setMenuBar(mb);

        TextField tf=new TextField(20);
        setLayout(new FlowLayout());
        add(tf);

        open.addActionListener((ActionEvent ae)->{
            tf.setText("Open");
        });
        close.addActionListener((ActionEvent ae)->{
            tf.setText("Close");
        });
        save.addActionListener((ActionEvent ae)->{
            tf.setText("Save");
        });
        closeall.addActionListener((ActionEvent ae)->{
            tf.setText("Close All");
        });
        

    auto.addItemListener((ItemEvent ie)->{
        if(auto.getState())
        tf.setText("Autosave ON");
        else
        tf.setText("Autosave OFF");

    });

    addWindowListener(new WindowAdapter() {
        public void windowClosing(WindowEvent we){
            System.exit(0);
        }
    });


 
    }
}


public class Menudemo {
    public static void main(String[] args) {
        MyFrameg f=new MyFrameg();
        f.setSize(500,500);
        f.setVisible(true);

    }
}
