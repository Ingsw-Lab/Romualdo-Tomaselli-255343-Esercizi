public class FiatFactory implements AutoFactory {

    @Override
    public ImmagineAuto getImmagine(String colore) {

        if ("verde".equals(colore)) {
            return new ImmagineFiatVerde();
        } else {
            return new ImmagineFiatRossa();
        }
    }
}