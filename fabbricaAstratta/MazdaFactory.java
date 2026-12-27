public class MazdaFactory implements AutoFactory {

    @Override
    public ImmagineAuto getImmagine(String colore) {
        return new ImmagineMazda();
    }
}