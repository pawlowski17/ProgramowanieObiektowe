import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Z1");
        System.out.println("podaj tekst");
        String s1 = sc.nextLine();
        char ost = s1.charAt(s1.length() - 1);
        int ile1 = 0;
        for (int i = 0; i < s1.length(); i++) {
            if (s1.charAt(i) == ost) ile1++;
        }
        System.out.println("ostatni znak " + ost + " wystepuje " + ile1 + "razy");

        System.out.println("Z2");
        System.out.println("podaj slowo");
        String s2 = sc.nextLine();
        String odwr = "";
        for (int i = s2.length() - 1; i >= 0; i--) {
            odwr += s2.charAt(i);
        }
        System.out.println("odwrocone to " + odwr);

        System.out.println("Z3");
        System.out.println("podaj zdanie z liczbami");
        String s3 = sc.nextLine();
        int sumaLiczb = 0;
        String akt = "";
        for (int i = 0; i < s3.length(); i++) {
            char c = s3.charAt(i);
            if (Character.isDigit(c)) {
                akt += c;
            } else {
                if (!akt.equals("")) {
                    sumaLiczb += Integer.parseInt(akt);
                    akt = "";
                }
            }
        }
        if (!akt.equals("")) sumaLiczb += Integer.parseInt(akt);

        int sumaCyfr = 0;
        String wynikStr = String.valueOf(sumaLiczb);
        for (int i = 0; i < wynikStr.length(); i++) {
            sumaCyfr += wynikStr.charAt(i) - '0';
        }
        System.out.println("wynik:" + sumaCyfr);

        System.out.println("Z4");
        System.out.println("podaj wyrazenie");
        String s4 = sc.nextLine();
        int nawiasy = 0;
        boolean ok = true;
        for (int i = 0; i < s4.length(); i++) {
            char c = s4.charAt(i);
            if (c == '(') nawiasy++;
            else if (c == ')') nawiasy--;
            if (nawiasy < 0) {
                ok = false;
                break;
            }
        }
        if (ok && nawiasy == 0) System.out.println("OK");
        else System.out.println("Bledne sparowanie nawiasow");

        System.out.println("Z5");
        System.out.println("podaj tekst do szyfrowania");
        String s5 = sc.nextLine();
        System.out.println("podaj przesuniecie");
        int n = sc.nextInt();
        String szyfr = "";
        for (int i = 0; i < s5.length(); i++) {
            char c = s5.charAt(i);
            if (c == ' ') {
                szyfr += ' ';
            } else {
                int poz = c - 'a';
                int nowaPoz = (poz + n) % 26;
                if (nowaPoz < 0) nowaPoz += 26;
                szyfr += (char) ('a' + nowaPoz);
            }
        }
        System.out.println("zaszyfrowany tekst:" + szyfr);
    }
}
