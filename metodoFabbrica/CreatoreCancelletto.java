public class CreatoreCancelletto extends CreatoreIstogramma {

    @Override
    protected Interfaccia factoryMethod() {
        return new CarattereCancelletto();
    }
}