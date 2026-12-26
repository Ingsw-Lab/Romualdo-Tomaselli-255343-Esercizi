import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JLabel;

public class Decoration {
    private Type type;
    private Color color;
    private JLabel label;

    public Decoration(Type type, Color color) {
        this.type = type;
        label = new JLabel();
        changeColor(color);
    }

    public void changeColor(Color color) {
        this.color = color;

        switch(type) {
            // Palle
            case BALL:
                switch(color) {
                    case RED:
                        setImage("images/redBall.png");
                        break;
                    case WHITE:
                        setImage("images/whiteBall.png");
                        break;
                    case GOLDEN:
                        setImage("images/goldenBall.png");
                        break;
                    case BLUE:
                        setImage("images/blueBall.png");
                        break;
                    case SILVER:
                        setImage("images/silverBall.png");
                        break;
                }
                break;

            // Luci
            case LIGHT:
                switch(color) {
                    case RED:
                        setImage("images/redLight.png");
                        break;
                    case WHITE:
                        setImage("images/whiteLight.png");
                        break;
                    case GOLDEN:
                        setImage("images/goldenLight.png");
                        break;
                    case BLUE:
                        setImage("images/blueLight.png");
                        break;
                    case SILVER:
                        setImage("images/silverLight.png");
                        break;
                }
                break;

            // Puntali
            case TIP:
                switch(color) {
                    case RED:
                        setImage("images/redTip.png");
                        break;
                    case WHITE:
                        setImage("images/whiteTip.png");
                        break;
                    case GOLDEN:
                        setImage("images/goldenTip.png");
                        break;
                    case BLUE:
                        setImage("images/blueTip.png");
                        break;
                    case SILVER:
                        setImage("images/silverTip.png");
                        break;
                }
                break;
        }
    }

    private int getSize(){
        switch(type){
            case BALL:
                return 150;
            case LIGHT:
                return 100;
            case TIP:
                return 250;
            default:
                return 10;
        }
    }

    public void setImage(String path){
        ImageIcon original =new ImageIcon(path);
        int size=getSize();
        Image resized = original.getImage().getScaledInstance(size,size,Image.SCALE_SMOOTH);
        label.setIcon(new ImageIcon(resized));
    }

    public JLabel getImage() {
        return label;
    }

    public Type getType() {
        return type;
    }

    public Color getColor(){
        return color;
    }

    public Decoration clone() {
        Decoration d = new Decoration(type, color);
        return d;
    }
}