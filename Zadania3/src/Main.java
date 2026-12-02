import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Z1");
        System.out.print("Podaj liczbe dodatnia: ");
        int n1 = scanner.nextInt();
        for (int i = 1; i <= n1; i += 2) {
            if (i + 2 <= n1) {
                System.out.print(i + ", ");
            } else {
                System.out.println(i);
            }
        }

        System.out.println("Z2");
        System.out.print("Podaj liczbe dodatnia n:");
        int n2 = scanner.nextInt();
        int potega = 1;
        while (potega <= n2) {
            System.out.println(potega);
            potega *= 2;
        }

        System.out.println("Z3");
        System.out.println("Podawaj liczby (0 konczy):");
        int suma3 = 0;
        while (true) {
            int liczba3 = scanner.nextInt();
            if (liczba3 == 0) {
                break;
            }
            suma3 += liczba3;
        }
        System.out.println("Suma: " + suma3);

        System.out.println("Z4");
        System.out.println("Podawaj liczby (0 konczy):");
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        boolean podanoJakas = false;
        while (true) {
            int liczba4 = scanner.nextInt();
            if (liczba4 == 0) {
                break;
            }
            podanoJakas = true;
            if (liczba4 < min) {
                min = liczba4;
            }
            if (liczba4 > max) {
                max = liczba4;
            }
        }
        if (podanoJakas) {
            int sumaMinMax = min + max;
            double srednia = sumaMinMax / 2.0;
            System.out.println("Suma min i max: " + sumaMinMax);
            System.out.println("Średnia arytmetyczna:" + srednia);
        } else {
            System.out.println("Nie podano zadnych liczb");
        }

        System.out.println("Z5");
        Random rand = new Random();
        int wylosowana = rand.nextInt(100) + 1;
        System.out.println("Zgadnij liczbe od 1 do 100");
        while (true) {
            int strzal = scanner.nextInt();
            if (strzal > wylosowana) {
                System.out.println("Podałeś za dużą wartość");
            } else if (strzal < wylosowana) {
                System.out.println("Podałeś za małą wartosc");
            } else {
                System.out.println("Gratulacje");
                break;
            }
        }

        System.out.println("Z6");
        System.out.print("Podaj znak wypelnienia: ");
        char znak = scanner.next().charAt(0);
        System.out.print("Podaj x: ");
        int x = scanner.nextInt();
        System.out.print("Podaj y:");
        int y = scanner.nextInt();
        System.out.print("Podaj a (wysokosc): ");
        int a = scanner.nextInt();
        System.out.print("Podaj b (szerokosc): ");
        int b = scanner.nextInt();

        for (int i = 1; i < y; i++) {
            System.out.println();
        }
        for (int i = 0; i < a; i++) {
            for (int j = 1; j < x; j++) {
                System.out.print(" ");
            }
            for (int j = 0; j < b; j++) {
                System.out.print(znak);
            }
            System.out.println();
        }

        System.out.println("Z7");
        System.out.print("Podaj wysokosc choinki n: ");
        int n7 = scanner.nextInt();
        for (int i = 1; i <= n7; i++) {
            for (int j = 0; j < n7 - i; j++) {
                System.out.print(" ");
            }
            for (int j = 0; j < 2 * i - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println("Z8");
        System.out.print("Podaj liczbe do silni:");
        int n8 = scanner.nextInt();
        long silnia = 1;
        for (int i = 1; i <= n8; i++) {
            silnia *= i;
        }
        System.out.println("Silnia wynosi: " + silnia);

        System.out.println("Z9");
        System.out.print("Podaj słowo: ");
        String slowo = scanner.next();
        boolean czyPalindrom = true;
        int dlugosc = slowo.length();
        for (int i = 0; i < dlugosc / 2; i++) {
            if (slowo.charAt(i) != slowo.charAt(dlugosc - 1 - i)) {
                czyPalindrom = false;
                break;
            }
        }
        if (czyPalindrom) {
            System.out.println("Jest palindromem");
        } else {
            System.out.println("Nie jestpalindromem");
        }

        System.out.println("Z10");
        glowna:
        for (int i = 1; i <= 10; i++) {
            if (i % 2 != 0) {
                continue;
            }
            for (int j = 1; j <= 10; j++) {
                System.out.print(j + " ");
                if (j > i) {
                    System.out.println();
                    continue glowna;
                }
            }
        }

        scanner.close();
    }
}
