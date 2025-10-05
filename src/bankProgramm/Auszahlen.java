package bankProgramm;

public class Auszahlen {

    public static double vorgang(double kontostand) {
        System.out.print("Welche Menge soll ausgezahlt werden?: ");
        double menge = ScannerUtil.scanner.nextDouble();

        if (menge > kontostand) {
            System.out.println("Nicht genug Geld!");
            return 0;
        } else if (menge < 0) {
            System.out.println("Die Zahl darf nicht negativ sein!");
            return 0;
        } else {
            return menge;
        }
    }
}
