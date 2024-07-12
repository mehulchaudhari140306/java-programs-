import java.awt.BorderLayout;
import java.io.File;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTree;
import javax.swing.event.TreeSelectionEvent;
import javax.swing.event.TreeSelectionListener;
import javax.swing.tree.DefaultMutableTreeNode;
class MyFramen extends JFrame implements TreeSelectionListener {

    JTree tree;
    JLabel label;
    
    MyFramen()
    {
        super("Tree Demo");
        //valid path must be given
        DefaultMutableTreeNode root=new DefaultMutableTreeNode("C:\\Users\\mehul\\MyJava");
        File f=new File("C:\\Users\\mehul\\MyJava");
        
        for(File x: f.listFiles())
        {
            if(x.isDirectory())
            {
                DefaultMutableTreeNode temp=new DefaultMutableTreeNode(x.getName());
                for(File y:x.listFiles())
                {
                    temp.add(new DefaultMutableTreeNode(x.getName()));
                }
                root.add(temp);
            }
            else
                root.add(new DefaultMutableTreeNode(x.getName()));
        }
        
        tree=new JTree(root);
        label=new JLabel("No Files Selected");
        
        tree.addTreeSelectionListener(this);
        JScrollPane sp=new JScrollPane(tree);
        
        add(sp,BorderLayout.CENTER);
        add(label,BorderLayout.SOUTH);
        
    }

    @Override
    public void valueChanged(TreeSelectionEvent e) {
        label.setText(e.getPath().toString());
    }
    


}
public class swingTree 
{
    public static void main(String[] args) 
    {
        MyFramen f=new MyFramen();
        f.setSize(400,400);
        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
    }    
}
