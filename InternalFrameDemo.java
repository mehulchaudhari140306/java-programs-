import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JDesktopPane;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

class InternalFrame extends JFrame
{
    static int cnt=0;
    JTextArea ta;
    JScrollPane jp;
    InternalFrame()
    {
        super("Document "+(++cnt));

        ta=new JTextArea();
        jp=new JScrollPane(ta);
        add(jp);

        JMenuBar mb=new JMenuBar();
        JMenu file=new JMenu("File");
        JMenuItem m1=new JMenuItem("Save");
        
        file.add(m1);
        mb.add(file);
        setJMenuBar(mb);
        
        setSize(300,300);
        setLocation(50,50);
        setVisible(true);


    }

}
class MyFramep extends JFrame implements ActionListener
{
    JDesktopPane dp;

    MyFramep()
    {
        super("Internal Frame Demo");
        dp=new JDesktopPane();
        setContentPane(dp);
        JMenuBar mb=new JMenuBar();
        JMenu d=new JMenu("Document");
        JMenuItem m1=new JMenuItem("new");
        
        d.add(m1);
        mb.add(d);
        setJMenuBar(mb);
        m1.addActionListener(this);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        InternalFrame mi=new InternalFrame();
        dp.add(mi);
    }

}
public class InternalFrameDemo {
    public static void main(String[] args) {
        MyFramep f=new MyFramep();
        f.setSize(500,500);
        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
