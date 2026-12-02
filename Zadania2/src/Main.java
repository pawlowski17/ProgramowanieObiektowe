import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        z1(scanner);
        z2(scanner);
        z3(scanner);
        z4(scanner);
        z5(scanner);
        z6(scanner);
        z7(scanner);
        z8(scanner);
        z9(scanner);
        z10(scanner);
        z11(scanner);

        scanner.close();
    }

    public static void z1(Scanner scanner) {
        System.out.println("Z1");
        System.out.print("Podaj liczbe: ");
        int liczba = scanner.nextInt();

        if (liczba % 3 == 0) {
            System.out.println("Podzielna przez 3");
        } else {
            System.out.println("Niepodzielnaprzez 3");
        }
    }

    public static void z2(Scanner scanner) {
        System.out.println("Z2");
        System.out.println("Podaj 3 boki:");
        double a = scanner.nextDouble();
        double b = scanner.nextDouble();
        double c = scanner.nextDouble();

        if (a > 0 && b > 0 && c > 0 && (a + b > c) && (a + c > b) && (b + c > a)) {
            System.out.println("Można zbudowac trojkat");
        } else {
            System.out.println("Nie mozna zbudować trojkąta");
        }
    }

    public static void z3(Scanner scanner) {
        System.out.println("Z3");
        System.out.println("Podaj dwie liczby:");
        double a = scanner.nextDouble();
        double b = scanner.nextDouble();

        if (a > b) {
            System.out.println("Najwieksza: " + a);
        } else {
            System.out.println("Największa: " + b);
        }
    }

    public static void z4(Scanner scanner) {
        System.out.println("Z4");
        System.out.println("Podaj trzy liczby:");
        double a = scanner.nextDouble();
        double b = scanner.nextDouble();
        double c = scanner.nextDouble();

        double max = a;
        if (b > max) {
            max = b;
        }
        if (c > max) {
            max = c;
        }
        System.out.println("Największa to " + max);
    }

    public static void z5(Scanner scanner) {
        System.out.println("Z5");
        System.out.print("Podaj numer miesiąca:");
        int miesiac = scanner.nextInt();

        switch (miesiac) {
            case 1 -> System.out.println("Styczeń");
            case 2 -> System.out.println("Luty");
            case 3 -> System.out.println("Marzec");
            case 4 -> System.out.println("Kwiecień");
            case 5 -> System.out.println("Maj");
            case 6 -> System.out.println("Czerwiec");
            case 7 -> System.out.println("Lipiec");
            case 8 -> System.out.println("Sierpień");
            case 9 -> System.out.println("Wrzesień");
            case 10 -> System.out.println("Październik");
            case 11 -> System.out.println("Listopad");
            case 12 -> System.out.println("Grudzień");
            default -> System.out.println("Nieprawidlowy numer miesiaca");
        }
    }

    public static void z6(Scanner scanner) {
        System.out.println("Z6");
        String mojeImie = "Jan";
        System.out.print("Podaj imie: ");
        String imie = scanner.next();

        if (mojeImie.equals(imie)) {
            System.out.println("Takie samo");
        } else {
            System.out.println("Inne");
        }
    }

    public static void z7(Scanner scanner) {
        System.out.println("Z7");
        System.out.print("Podaj wiek:");
        int wiek = scanner.nextInt();

        boolean pelnoletni = (wiek >= 18) ? true : false;
        System.out.println(pelnoletni);
    }

    public static void z8(Scanner scanner) {
        System.out.println("Z8");
        System.out.print("Podaj rok: ");
        int rok = scanner.nextInt();

        if ((rok % 4 == 0 && rok % 100 != 0) || (rok % 400 == 0)) {
            System.out.println("Jest przestępny");
        } else {
            System.out.println("Nie jest przestepny");
        }
    }

    public static void z9(Scanner scanner) {
        System.out.println("Z9");
        System.out.print("Podaj wage w kg: ");
        double waga = scanner.nextDouble();
        System.out.print("Podaj wzrost wm:");
        double wzrost = scanner.nextDouble();

        double bmi = waga / (wzrost * wzrost);

        if (bmi < 18.5) {
            System.out.println("niedowaga");
        } else if (bmi <= 24.9) {
            System.out.println("waga prawidłowa");
        } else {
            System.out.println("nadwaga");
        }
    }

    public static void z10(Scanner scanner) {
        System.out.println("Z10");
        double cena;
        int raty;

        while (true) {
            System.out.print("Podaj cene (100-10000): ");
            cena = scanner.nextDouble();
            if (cena >= 100 && cena <= 10000) {
                break;
            }
            System.out.println("Zła cena, podaj jeszcze raz");
        }

        while (true) {
            System.out.print("Podaj ilosc rat (6-48):");
            raty = scanner.nextInt();
            if (raty >= 6 && raty <= 48) {
                break;
            }
            System.out.println("Zła ilosc rat, podajeszcze raz");
        }

        double procent;
        if (raty <= 12) {
            procent = 0.025;
        } else if (raty <= 24) {
            procent = 0.05;
        } else {
            procent = 0.10;
        }

        double rata = (cena + (cena * procent)) / raty;
        System.out.println("Miesieczna rata: " + rata);
    }

    public static void z11(Scanner scanner) {
        System.out.println("Z11");
        System.out.println("Prosty kalkulator (+, -, *, /)");

        System.out.print("Pierwsza liczba: ");
        double a = scanner.nextDouble();

        System.out.print("Znak dzialania:");
        String znak = scanner.next();

        System.out.print("Druga liczba: ");
        double b = scanner.nextDouble();

        switch (znak) {
            case "+" -> System.out.println("Wynik: " + (a + b));
            case "-" -> System.out.println("Wynik: " + (a - b));
            case "*" -> System.out.println("Wynik: " + (a * b));
            case "/" -> {
                if (b == 0) {
                    System.out.println("Nie mozna dzielić przez zero");
                } else {
                    System.out.println("Wynik: " + (a / b));
                }
            }
            default -> System.out.println("Błedny znak");
        }
    }
}
