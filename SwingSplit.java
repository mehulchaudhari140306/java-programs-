import java.awt.Color;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTabbedPane;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

class MyFrameq extends JFrame implements ListSelectionListener
{
    JSplitPane sp;
    JList list;
    JLabel lbl;

    MyFrameq()
    {
        super("SplitPane");

        String Cols[]={"Red","Orange","Green","Black","Yellow","Blue","Pink"};
        list=new JList(Cols);
        list.setSelectedIndex(0);
        list.addListSelectionListener(this);
        JScrollPane p1=new JScrollPane(list);

        lbl=new JLabel(" ");
        lbl.setOpaque(true);
        lbl.setBackground(Color.red);
        JScrollPane p2=new JScrollPane(lbl);

        //sp=new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,p1,p2);
        //sp.setDividerLocation(200);

        JTabbedPane tp=new JTabbedPane();
        tp.addTab("Colors", p1);
        tp.addTab("Label",p2);
        add(tp);



        //add(sp);

    }

    @Override
    public void valueChanged(ListSelectionEvent e) {
        String str=(String)list.getSelectedValue();

        switch(str)
        {
            case "Red": lbl.setBackground(Color.red);
                        break;
            
            case "Green": lbl.setBackground(Color.green);
                        break;
            case "Blue": lbl.setBackground(Color.blue);
                        break;
            case "Yellow": lbl.setBackground(Color.yellow);
                        break;
            case "Orange": lbl.setBackground(Color.orange);
                        break;
             case "Black": lbl.setBackground(Color.black);
                        break;
            case "Pink": lbl.setBackground(Color.pink);   
                        break;                   
                        
        }
    }

}

public class SwingSplit {
    public static void main(String[] args) {
       MyFrameq f=new MyFrameq();
       f.setSize(800,800);
       f.setVisible(true);
       f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
