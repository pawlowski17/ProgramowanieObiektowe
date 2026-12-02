import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random r = new Random();

        System.out.println("Z1");
        int[] t1 = {10, 20, 30, 40, 50, 60};
        String[] t2 = {"ala", "ma", "kota", "i", "psa"};
        for (int i = 0; i < t1.length; i += 2) System.out.print(t1[i] + " ");
        System.out.println();
        for (int i = 0; i < t2.length; i += 2) System.out.print(t2[i] + " ");

        System.out.println("\nZ2");
        int[] liczby2 = {14, 72, -5, 99, 43};
        int max = liczby2[0];
        for (int i = 1; i < liczby2.length; i++) {
            if (liczby2[i] > max) max = liczby2[i];
        }
        System.out.println("najwieksza liczba to " + max);

        System.out.println("Z3");
        String[] slowa3 = {"java", "kod", "tablica"};
        for (String s : slowa3) {
            System.out.println(s.toUpperCase());
        }

        System.out.println("Z4");
        String[] slowa4 = new String[5];
        System.out.println("podaj 5 slow");
        for (int i = 0; i < 5; i++) slowa4[i] = sc.next();
        for (int i = 4; i >= 0; i--) {
            String odwr = new StringBuilder(slowa4[i]).reverse().toString();
            System.out.print(odwr + " ");
        }

        System.out.println("\nZ5");
        int[] liczby5 = new int[8];
        System.out.println("podaj 8 liczb");
        for (int i = 0; i < 8; i++) liczby5[i] = sc.nextInt();
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7 - i; j++) {
                if (liczby5[j] > liczby5[j + 1]) {
                    int tmp = liczby5[j];
                    liczby5[j] = liczby5[j + 1];
                    liczby5[j + 1] = tmp;
                }
            }
        }
        for (int x : liczby5) System.out.print(x + " ");

        System.out.println("\nZ6");
        int[] liczby6 = new int[5];
        System.out.println("podaj 5 liczb do silni");
        for (int i = 0; i < 5; i++) liczby6[i] = sc.nextInt();
        for (int x : liczby6) {
            long silnia = 1;
            for (int i = 1; i <= x; i++) silnia *= i;
            System.out.println("silnia z " + x + " to " + silnia);
        }

        System.out.println("Z7");
        String[] a = {"raz", "dwa", "trzy"};
        String[] b = {"raz", "dwa", "trzy"};
        if (Arrays.equals(a, b)) System.out.println("sa takie same");
        else System.out.println("nie sa takie same");

        System.out.println("Z8");
        int[] t8 = new int[10];
        int min8 = 10, max8 = -10, suma = 0;
        for (int i = 0; i < 10; i++) {
            t8[i] = r.nextInt(21) - 10;
            System.out.print(t8[i] + " ");
            if (t8[i] < min8) min8 = t8[i];
            if (t8[i] > max8) max8 = t8[i];
            suma += t8[i];
        }
        double sr = suma / 10.0;
        int mniejsze = 0, wieksze = 0;
        for (int x : t8) {
            if (x < sr) mniejsze++;
            if (x > sr) wieksze++;
        }
        System.out.println("\nmin:" + min8 + " max:" + max8 + " srednia:" + sr);
        System.out.println("mniejszych:" + mniejsze + " wiekszych:" + wieksze);
        for (int i = 9; i >= 0; i--) System.out.print(t8[i] + " ");

        System.out.println("\nZ9");
        int[] t9 = new int[20];
        int[] ile = new int[11];
        for (int i = 0; i < 20; i++) {
            t9[i] = r.nextInt(10) + 1;
            System.out.print(t9[i] + " ");
            ile[t9[i]]++;
        }
        System.out.println();
        for (int i = 1; i <= 10; i++) {
            System.out.println(i + " wystepuje " + ile[i] + "razy");
        }
    }
}
