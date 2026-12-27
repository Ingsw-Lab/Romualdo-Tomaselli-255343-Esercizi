import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Inserisci i numeri separati da virgola (es. 3,5,2):");
        String datiInput = input.nextLine();

        if (datiInput.isBlank()) {
            System.out.println("Errore: non hai inserito nessun numero.");
            input.close();
            return;
        }

        System.out.println("\nIstogramma con Asterischi:");
        CreatoreIstogramma creatoreA = new CreatoreAsterisco();
        creatoreA.stampa(datiInput);

        System.out.println("Istogramma con Cancelletti:");
        CreatoreIstogramma creatoreC = new CreatoreCancelletto();
        creatoreC.stampa(datiInput);

        input.close();
    }
}