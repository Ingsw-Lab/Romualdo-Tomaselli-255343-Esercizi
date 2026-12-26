import javax.swing.ImageIcon;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import java.awt.Image;

public class Menu {
    private ChristmasTree tree;

    private JMenuBar menu;

    private JMenu balls;
    private JMenuItem redBall;
    private JMenuItem whiteBall;
    private JMenuItem goldenBall;
    private JMenuItem blueBall;
    private JMenuItem silverBall;

    private JMenu lights;
    private JMenuItem redLight;
    private JMenuItem whiteLight;
    private JMenuItem goldenLight;
    private JMenuItem blueLight;
    private JMenuItem silverLight;

    private JMenu tips;
    private JMenuItem redTip;
    private JMenuItem whiteTip;
    private JMenuItem goldenTip;
    private JMenuItem blueTip;
    private JMenuItem silverTip;

    public Menu(ChristmasTree tree) {
        this.tree = tree;

        menu = new JMenuBar();

        // Palle
        balls = new JMenu("Palla");

        redBall = new JMenuItem("Rossa");
        redBall.setIcon(resizeIcon("images/redBall.png"));
        redBall.addActionListener(e -> tree.addDecoration(Type.BALL, Color.RED));

        whiteBall = new JMenuItem("Bianca");
        whiteBall.setIcon(resizeIcon("images/whiteBall.png"));
        whiteBall.addActionListener(e -> tree.addDecoration(Type.BALL, Color.WHITE));

        goldenBall = new JMenuItem("Dorata");
        goldenBall.setIcon(resizeIcon("images/goldenBall.png"));
        goldenBall.addActionListener(e -> tree.addDecoration(Type.BALL, Color.GOLDEN));

        blueBall = new JMenuItem("Blu");
        blueBall.setIcon(resizeIcon("images/blueBall.png"));
        blueBall.addActionListener(e -> tree.addDecoration(Type.BALL, Color.BLUE));

        silverBall = new JMenuItem("Argentata");
        silverBall.setIcon(resizeIcon("images/silverBall.png"));
        silverBall.addActionListener(e -> tree.addDecoration(Type.BALL, Color.SILVER));

        balls.add(redBall);
        balls.add(whiteBall);
        balls.add(goldenBall);
        balls.add(blueBall);
        balls.add(silverBall);

        // Luci
        lights = new JMenu("Luce");

        redLight = new JMenuItem("Rossa");
        redLight.setIcon(resizeIcon("images/redLight.png"));
        redLight.addActionListener(e -> tree.addDecoration(Type.LIGHT, Color.RED));

        whiteLight = new JMenuItem("Bianca");
        whiteLight.setIcon(resizeIcon("images/whiteLight.png"));
        whiteLight.addActionListener(e -> tree.addDecoration(Type.LIGHT, Color.WHITE));

        goldenLight = new JMenuItem("Dorata");
        goldenLight.setIcon(resizeIcon("images/goldenLight.png"));
        goldenLight.addActionListener(e -> tree.addDecoration(Type.LIGHT, Color.GOLDEN));

        blueLight = new JMenuItem("Blu");
        blueLight.setIcon(resizeIcon("images/blueLight.png"));
        blueLight.addActionListener(e -> tree.addDecoration(Type.LIGHT, Color.BLUE));

        silverLight = new JMenuItem("Argentata");
        silverLight.setIcon(resizeIcon("images/silverLight.png"));
        silverLight.addActionListener(e -> tree.addDecoration(Type.LIGHT, Color.SILVER));

        lights.add(redLight);
        lights.add(whiteLight);
        lights.add(goldenLight);
        lights.add(blueLight);
        lights.add(silverLight);

        // Puntali
        tips = new JMenu("Puntale");

        redTip = new JMenuItem("Rosso");
        redTip.setIcon(resizeIcon("images/redTip.png"));
        redTip.addActionListener(e -> tree.addDecoration(Type.TIP, Color.RED));

        whiteTip = new JMenuItem("Bianco");
        whiteTip.setIcon(resizeIcon("images/whiteTip.png"));
        whiteTip.addActionListener(e -> tree.addDecoration(Type.TIP, Color.WHITE));

        goldenTip = new JMenuItem("Dorato");
        goldenTip.setIcon(resizeIcon("images/goldenTip.png"));
        goldenTip.addActionListener(e -> tree.addDecoration(Type.TIP, Color.GOLDEN));

        blueTip = new JMenuItem("Blu");
        blueTip.setIcon(resizeIcon("images/blueTip.png"));
        blueTip.addActionListener(e -> tree.addDecoration(Type.TIP, Color.BLUE));

        silverTip = new JMenuItem("Argentato");
        silverTip.setIcon(resizeIcon("images/silverTip.png"));
        silverTip.addActionListener(e -> tree.addDecoration(Type.TIP, Color.SILVER));

        tips.add(redTip);
        tips.add(whiteTip);
        tips.add(goldenTip);
        tips.add(blueTip);
        tips.add(silverTip);

        // Aggiunta al menu
        menu.add(balls);
        menu.add(lights);
        menu.add(tips);
    }

    private ImageIcon resizeIcon(String path) {
        ImageIcon icon = new ImageIcon(path);
        Image img = icon.getImage().getScaledInstance(24, 24, Image.SCALE_SMOOTH);
        return new ImageIcon(img);
    }

    public JMenuBar getMenu() {
        return menu;
    }
}