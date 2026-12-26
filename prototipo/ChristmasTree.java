import javax.swing.JPanel;
import java.awt.Dimension;
import javax.swing.JFrame;
import javax.swing.JLabel;
import java.awt.Image;
import javax.swing.ImageIcon;
import java.util.ArrayList;
import java.util.List;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class ChristmasTree {
    private JPanel panel;
    private JFrame frame;
    private JLabel label;
    private DecorationFactory factory;
    private List<Decoration> decorations;
    private Point initialClick;

    public ChristmasTree() {
        frame = new JFrame();
       
        panel = new JPanel(null);
        panel.setBackground(java.awt.Color.BLACK);
        panel.setPreferredSize(new Dimension(800, 700));

        ImageIcon originalIcon= new ImageIcon("images/ChristmasTree.png");
        Image resizedImage=originalIcon.getImage().getScaledInstance(500,650,Image.SCALE_SMOOTH);

        label=new JLabel(new ImageIcon(resizedImage));
        label.setBounds(200, 75, 500, 650);
        panel.add(label);



        panel.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                int x = (panel.getWidth() - 500) / 2;
                int y = (panel.getHeight() - 650) / 2;
                label.setLocation(x, y);
            }
        });

        factory = DecorationFactory.getInstance();
        decorations = new ArrayList<>();

        Menu menu=new Menu(this);
        frame.setJMenuBar(menu.getMenu());

        frame.setTitle("Decora il tuo albero!");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 700);
        frame.setLocationRelativeTo(null);
        frame.add(panel);
        frame.setVisible(true);
    }

    public void addDecoration(Type type, Color color) {
        Decoration d = factory.createDecoration(type, color);
        displayDecoration(d, 350, 250);
    }

    public void displayDecoration(Decoration d, int x, int y) {
        PopupMenu popup=new PopupMenu(this,d);

        JLabel decorationImage=d.getImage();
        int width = decorationImage.getIcon().getIconWidth();
        int height = decorationImage.getIcon().getIconHeight();
        decorationImage.setBounds(x,y,width,height);

        decorationImage.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                initialClick=e.getPoint();
            }
        });

        decorationImage.addMouseMotionListener(new MouseAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                int x = decorationImage.getX() + e.getX() - initialClick.x;
                int y = decorationImage.getY() + e.getY() - initialClick.y;
                decorationImage.setLocation(x,y);
            }
        });

        decorations.add(d);
        panel.add(decorationImage);
        panel.setComponentZOrder(decorationImage, 0);
        panel.revalidate();
        panel.repaint();
    }

    public void removeDecoration(Decoration d) {
        decorations.remove(d);
        panel.remove(d.getImage());
        panel.repaint();
    }

    public void cloneDecoration(Decoration original) {

        int x = original.getImage().getX() + 100;
        int y = original.getImage().getY();
        
        Decoration copy = factory.createDecoration(
            original.getType(),
            original.getColor()
        );

        displayDecoration(copy, x, y);
    }
}