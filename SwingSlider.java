import java.awt.BorderLayout;
import java.awt.Graphics;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JSlider;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class MyFrames extends JFrame implements ChangeListener {

    JSlider sl;
    JPanel p1, p2;
    JProgressBar pb;
    
    int w = 50;

    MyFrames() {
        super("Swing Slider Demo");
        
        sl = new JSlider(0, 100, 50);
        sl.setMajorTickSpacing(10);
        sl.setMinorTickSpacing(1);
        sl.setPaintTicks(true);
        sl.setPaintLabels(true);

        pb = new JProgressBar();
        pb.setString("50%");
        pb.setStringPainted(true);

        p1 = new JPanel() {
            public void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawOval(200, 200, w, w);
            }
        };

        p2 = new JPanel();
        p2.add(pb);

        add(sl, BorderLayout.NORTH);
        add(p1, BorderLayout.CENTER);
        add(p2, BorderLayout.SOUTH);

        sl.addChangeListener(this);
    }

    @Override
    public void stateChanged(ChangeEvent e) {
        w = sl.getValue();
        p1.repaint();
        pb.setString(w + "%");
        pb.setStringPainted(true);
        pb.setValue(w);
    }
}

public class SwingSlider {
    public static void main(String[] args) {
        MyFrames f = new MyFrames();
        f.setSize(800, 800);
        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
