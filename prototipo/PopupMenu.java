import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JPopupMenu;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class PopupMenu {

    private ChristmasTree tree;
    private Decoration decoration;
    private JPopupMenu popup;

    public PopupMenu(ChristmasTree tree, Decoration decoration) {
        this.tree = tree;
        this.decoration = decoration;

        popup = new JPopupMenu();

        JMenuItem delete = new JMenuItem("Elimina");
        JMenuItem clone = new JMenuItem("Clona");

        JMenu changeColor = new JMenu("Cambia colore");

        JMenuItem red = new JMenuItem("Rosso");
        JMenuItem white = new JMenuItem("Bianco");
        JMenuItem golden = new JMenuItem("Dorato");
        JMenuItem blue = new JMenuItem("Blu");
        JMenuItem silver = new JMenuItem("Argentato");

        changeColor.add(red);
        changeColor.add(white);
        changeColor.add(golden);
        changeColor.add(blue);
        changeColor.add(silver);

        popup.add(delete);
        popup.add(clone);
        popup.add(changeColor);

        decoration.getImage().addMouseListener(new MouseAdapter() {

            @Override
            public void mousePressed(MouseEvent e) {
                showPopup(e);
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                showPopup(e);
            }

            private void showPopup(MouseEvent e) {
                if (e.isPopupTrigger()) {
                    popup.show(e.getComponent(), e.getX(), e.getY());
                }
            }
        });

        delete.addActionListener(e -> {
            tree.removeDecoration(decoration);
        });

        red.addActionListener(e -> {
            decoration.changeColor(Color.RED);
        });

        white.addActionListener(e -> {
            decoration.changeColor(Color.WHITE);
        });

        golden.addActionListener(e -> {
            decoration.changeColor(Color.GOLDEN);
        });

        blue.addActionListener(e -> {
            decoration.changeColor(Color.BLUE);
        });

        silver.addActionListener(e -> {
            decoration.changeColor(Color.SILVER);
        });

        clone.addActionListener(e -> {
            tree.cloneDecoration(decoration);
        });
    }
}
