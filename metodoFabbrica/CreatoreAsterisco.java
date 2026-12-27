public class CreatoreAsterisco extends CreatoreIstogramma {

    @Override
    protected Interfaccia factoryMethod() {
        return new CarattereAsterisco();
    }
}