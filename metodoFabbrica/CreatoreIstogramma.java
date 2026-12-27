import java.util.StringTokenizer;

public abstract class CreatoreIstogramma {

    protected abstract Interfaccia factoryMethod();

    public void stampa(String dati) {

        Interfaccia prodotto = factoryMethod();
        String simbolo = prodotto.getSimbolo();

        StringTokenizer tok = new StringTokenizer(dati, ",");

        while (tok.hasMoreTokens()) {

            int n = Integer.parseInt(tok.nextToken());

            for (int i = 0; i < n; i++) {
                System.out.print(simbolo);
            }

            System.out.println();
        }

        System.out.println();
    }
}
