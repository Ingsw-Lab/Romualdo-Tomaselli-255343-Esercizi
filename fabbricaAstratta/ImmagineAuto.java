import javax.swing.*;

public abstract class ImmagineAuto implements Interfaccia {

    protected String percorso;

    public ImmagineAuto(String percorso) {
        this.percorso = percorso;
    }

    @Override
    public void mostra() {

        ImageIcon immagine = new ImageIcon(percorso);

        JFrame frame = new JFrame();
        JLabel label = new JLabel(immagine);

        frame.add(label);

        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setVisible(true);
    }
}