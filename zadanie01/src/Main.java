public class Main {
    public static void main(String[] args) {

        Prostokat prostokat1 = new Prostokat(3, 4);
        double pole1 = prostokat1.pole();
        double obwod1 = prostokat1.obwod();

        System.out.println("Prostokat 1:");
        System.out.println("Pole prostokata: " + pole1);
        System.out.println("Obwod prostokata: " + obwod1);
        System.out.println("Srodek prostokata: (" + prostokat1.srodek.x + ", " + prostokat1.srodek.y + ")");

        System.out.println("-------------------------");

       
        Punkt punktSrodka = new Punkt(5.5, -2.0);
        Prostokat prostokat2 = new Prostokat(6, 8, punktSrodka);

        System.out.println("Prostokat 2:");
        System.out.println("Pole prostokata: " + prostokat2.pole());
        System.out.println("Obwod prostokata: " + prostokat2.obwod());
        System.out.print("Srodek prostokata: ");
        prostokat2.srodek.wyswietlWspolrzedne();
    }
}
