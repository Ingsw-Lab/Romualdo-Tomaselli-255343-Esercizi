import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        AutoFactory factory = null;
        String coloreScelto = "";

        System.out.println("Seleziona un'automobile");
        System.out.println("1 <=> Mazda");
        System.out.println("2 <=> Hyundai");
        System.out.println("3 <=> Fiat");

        System.out.print("\nScelta: ");

        int scelta = input.nextInt();

        switch (scelta) {

            case 1:
                factory = new MazdaFactory();
                break;

            case 2:
                factory = new HyundaiFactory();
                break;

            case 3:
                factory = new FiatFactory();

                System.out.println("\nSeleziona il colore per la Fiat:");
                System.out.println("1 <=> Rossa");
                System.out.println("2 <=> Verde");

                System.out.print("Scelta colore: ");

                int sceltaColore = input.nextInt();

                if(sceltaColore==1){
                    coloreScelto = "rossa";
                }
                else if (sceltaColore == 2) {
                    coloreScelto = "verde";
                } 
                else {
                    System.out.println("Scelta non valida!");
                    input.close();
                    return;
                }

                break;

            default:
                System.out.println("Scelta non valida!");
                input.close();
                return;
        }

        ImmagineAuto immagine = factory.getImmagine(coloreScelto);

        immagine.mostra();

        input.close();
    }
}
