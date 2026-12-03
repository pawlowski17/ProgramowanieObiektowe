public class Main {
    public static void main(String[] args) {
        System.out.println("Z1 wiek:" + z1());
        System.out.println("Z2 imie:" + z2());

        System.out.println("Z3");
        z3(10, 4);

        System.out.println("Z4 czy parzysta: " + z4(6));
        System.out.println("Z5 podzielna przez 3 i 5: " + z5(15));
        System.out.println("Z6 do 3 potegi: " + z6(3));
        System.out.println("Z7 pierwiastek: " + z7(16));
        System.out.println("Z8 trojkat prostokatny: " + z8(3, 4, 5));
        System.out.println("Z9 ostatni znak: " + z9("Witaj"));
        System.out.println("Z10 palindrom: " + z10("Kajak"));

        int[] tab = {1, 7, 20, 100};
        System.out.println("Z11 suma tablicy:" + z11(tab));

        System.out.println("Z12 ilosc znakow: " + z12("Ala ma kota", 'a'));
    }

    public static int z1() {
        return 21;
    }

    public static String z2() {
        return "Kacper";
    }

    public static void z3(int a, int b) {
        System.out.println("suma " + (a + b) + " roznica " + (a - b) + " iloczyn " + (a * b));
    }

    public static boolean z4(int n) {
        return n % 2 == 0;
    }

    public static boolean z5(int n) {
        return n % 3 == 0 && n % 5 == 0;
    }

    public static double z6(double n) {
        return Math.pow(n, 3);
    }

    public static double z7(double n) {
        return Math.sqrt(n);
    }

    public static boolean z8(double a, double b, double c) {
        if (a <= 0 || b <= 0 || c <= 0) return false;
        double max = Math.max(a, Math.max(b, c));
        if (max == a) return b * b + c * c == a * a;
        if (max == b) return a * a + c * c == b * b;
        return a * a + b * b == c * c;
    }

    public static char z9(String s) {
        return s.charAt(s.length() - 1);
    }

    public static boolean z10(String s) {
        String male = s.toLowerCase();
        String odwr = "";
        for (int i = male.length() - 1; i >= 0; i--) {
            odwr += male.charAt(i);
        }
        return male.equals(odwr);
    }

    public static int z11(int[] tab) {
        int suma = 0;
        for (int x : tab) {
            suma += x;
        }
        return suma;
    }

    public static int z12(String s, char znak) {
        int ile = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == znak) ile++;
        }
        return ile;
    }
}
