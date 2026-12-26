import java.util.HashMap;

public class DecorationFactory {

    private HashMap<Type, Decoration> prototypes;

    public DecorationFactory() {
        prototypes = new HashMap<>();

        Decoration ballPrototype = new Decoration(Type.BALL, Color.RED);
        prototypes.put(ballPrototype.getType(), ballPrototype);

        Decoration lightPrototype = new Decoration(Type.LIGHT, Color.RED);
        prototypes.put(lightPrototype.getType(), lightPrototype);

        Decoration tipPrototype = new Decoration(Type.TIP, Color.RED);
        prototypes.put(tipPrototype.getType(), tipPrototype);
    }

    public Decoration createDecoration(Type type, Color color) {
        Decoration d = prototypes.get(type).clone();
        d.changeColor(color);
        return d;
    }
}