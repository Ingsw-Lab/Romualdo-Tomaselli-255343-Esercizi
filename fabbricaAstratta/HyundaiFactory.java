public class HyundaiFactory implements AutoFactory {

    @Override
    public ImmagineAuto getImmagine(String colore) {
        return new ImmagineHyundai();
    }
}