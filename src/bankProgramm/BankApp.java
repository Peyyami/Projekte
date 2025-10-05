package bankProgramm;

public class BankApp {

    public static void main(String[] args) {

        double kontostand = 0;
        boolean laueft = true;
        int wahl;

        while (laueft) {
            System.out.println("--------------------");
            System.out.println("Ihre Bank des Vertrauens!");
            System.out.println("--------------------");
            System.out.println("1. Kontostand anzeigen");
            System.out.println("2. Einzahlen");
            System.out.println("3. Auszahlen");
            System.out.println("4. Abbruch");
            System.out.println("--------------------");
            System.out.print("Was möchten Sie tun? (1-4): ");

            wahl = ScannerUtil.scanner.nextInt();

            switch (wahl) {
                case 1 -> Kontostand.anzeigen(kontostand);
                case 2 -> kontostand += Einzahlen.vorgang();
                case 3 -> kontostand -= Auszahlen.vorgang(kontostand);
                case 4 -> {
                    laueft = false;
                    System.out.println("Vielen Dank, auf Wiedersehen!");
                }
                default -> System.out.println("Ungültige Eingabe!");
            }
        }

        ScannerUtil.scanner.close();
    }
}
