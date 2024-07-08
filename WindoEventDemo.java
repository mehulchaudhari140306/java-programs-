import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.Label;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
class MyFramed extends Frame implements WindowListener
{
    Label l;

    MyFramed()
    {
        super("Window Event");
        l=new Label("                           ");

        setLayout(new FlowLayout());
        add(l);
        addWindowListener(this);
    }

    @Override
    public void windowOpened(WindowEvent e) {
        l.setText("Window is opened");
    }

    @Override
    public void windowClosing(WindowEvent e) {
        l.setText("Window is closing");
        System.exit(0);

    }

    @Override
    public void windowClosed(WindowEvent e) {
        l.setText("Window is closed");
    }

    @Override
    public void windowIconified(WindowEvent e) {
        l.setText("Window is iconified");
    }

    @Override
    public void windowDeiconified(WindowEvent e) {
        l.setText("Window is deiconified");
    }

    @Override
    public void windowActivated(WindowEvent e) {
        l.setText("Window is activated");
    }

    @Override
    public void windowDeactivated(WindowEvent e) {
        l.setText("Window is deactivated");
    }
}

public class WindoEventDemo {
    public static void main(String[] args) {
        MyFramed f=new MyFramed();
        f.setSize(500,500);
        f.setVisible(true);
    }
    
}
