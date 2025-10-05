package bankProgramm;

public class Einzahlen {

    public static double vorgang() {
        System.out.print("Welche Menge soll eingezahlt werden?: ");
        double menge = ScannerUtil.scanner.nextDouble();

        if (menge < 0) {
            System.out.println("Die Zahl darf nicht negativ sein!");
            return 0;
        } else {
            return menge;
        }
    }
}
