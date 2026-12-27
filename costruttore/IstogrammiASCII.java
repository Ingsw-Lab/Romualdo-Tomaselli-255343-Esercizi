public class IstogrammiASCII implements Builder {

    public void creaIstogramma() {
        System.out.println("------------------------");
    }

    public void creaColonna(int c) {
        for (int i = 0; i < c; i++) {
            System.out.print("*");
        }
        System.out.println();
    }

    public void fineIstogramma() {
        System.out.println();
    }
}