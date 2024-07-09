import java.awt.Frame;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

//Outer class for HAndling The Event
/*class MyWindowAdapter extends WindowAdapter
        {
            public void windowClosing(WindowEvent e)
            {
                System.exit(0);
            }
        }  */ 
class MyFramee extends Frame{


    MyFramee(){
        super("Adapter Demo");
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e)
            {
                System.exit(0);
            }
            
        });


        //this is for oter and inner class
        //addWindowListener(new MyWindowAdapter());
    }
        //Inner Class used for Handling Event
       /*  class MyWindowAdapter extends WindowAdapter
        {
            public void windowClosing(WindowEvent e)
            {
                System.exit(0);
            }
        }*/


    
}


public class AdapterDemo {
    public static void main(String[] args) {
        MyFramee f=new MyFramee();
        f.setSize(500,500);
        f.setVisible(true);
    }
}
