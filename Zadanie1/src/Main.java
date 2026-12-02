import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.println("=== ZADANIE 1 ===");
        System.out.println("Janek");
        System.out.println("Bartek");
        System.out.println("Matuesz");

         // Uzupełnij poniższe zmienne swoimi danymi
        String imie = "Paweł";
        int rokUrodzenia = 2009;
        double ulamek = 0.66;


        System.out.println("ZADANIE 3");
        int obecnyRok = 2026;
        System.out.println("Mam na imię " + imie + ", mam " + (obecnyRok - rokUrodzenia) + " lat i będę pisać maturę za " + ulamek + " roku.");


        System.out.println("ZADANIE 4");
        System.out.print("Podaj temperaturę na dworze (w stopniach Celsjusza): ");
        double stopnie = scanner.nextDouble();
        double fahrenheit = 1.8 * stopnie + 32.0;
        System.out.println("Temperatura w stopniach Fahrenheita: " + fahrenheit);


        System.out.println("ZADANIE 5");
        System.out.println("Podaj trzy boki trójkąta:");
        double bokA = scanner.nextDouble();
        double bokB = scanner.nextDouble();
        double bokC = scanner.nextDouble();
        double obwod = bokA + bokB + bokC;
        System.out.println("Obwód trójkąta wynosi: " + obwod);


        System.out.println("ZADANIE 6 ");
        System.out.println("Podaj trzy słowa:");
        String slowo1 = scanner.next();
        String slowo2 = scanner.next();
        String slowo3 = scanner.next();
        System.out.println(slowo3 + ", " + slowo2 + ", " + slowo1);


        System.out.println("  ZADANIE 7");
        System.out.print("Podaj jeden wyraz: ");
        String wyraz = scanner.next();
        System.out.println("Liczba znaków: " + wyraz.length());


        System.out.println("ZADANIE8");
        int x = 6;
        int y = 7;

        double wynik = (double) x / y;
        System.out.println(wynik);


        System.out.println(" ZADANIE 9 ");
        System.out.print("Podaj słowo do zamiany na wielkie litery: ");
        String slowoMale = scanner.next();
        System.out.println(slowoMale.toUpperCase());


        System.out.println("ZADANIE 10l");
        System.out.print("Podaj promień koła (liczba całkowita): ");
        int promien = scanner.nextInt();
        double poleKola = Math.PI * Math.pow(promien, 2);
        System.out.println("Pole koła wynosi: " + poleKola);

        scanner.close();
    }
}
