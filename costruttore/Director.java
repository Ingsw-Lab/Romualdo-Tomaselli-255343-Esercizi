import java.util.StringTokenizer;

public class Director {

    void costruisci(String istograms, Builder b) {

        StringTokenizer tok = new StringTokenizer(istograms, ";");

        while (tok.hasMoreTokens()) {

            b.creaIstogramma();

            String isto = tok.nextToken();
            StringTokenizer tok2 = new StringTokenizer(isto, " ");

            while (tok2.hasMoreTokens()) {
                int val = Integer.parseInt(tok2.nextToken());
                b.creaColonna(val);
            }

            b.fineIstogramma();
        }
    }
}
