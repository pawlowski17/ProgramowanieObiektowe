public class Prostokat {
    double dlugosc;
    double szerokosc;
    Punkt srodek;

    public Prostokat() {
        this.dlugosc = 0.0;
        this.szerokosc = 0.0;
        this.srodek = new Punkt(0.0, 0.0);
    }

    public Prostokat(double dlugosc, double szerokosc) {
        this.dlugosc = dlugosc;
        this.szerokosc = szerokosc;
        this.srodek = new Punkt(0.0, 0.0);
    }

    public Prostokat(double dlugosc, double szerokosc, Punkt srodek) {
        this.dlugosc = dlugosc;
        this.szerokosc = szerokosc;
        this.srodek = srodek;
    }

    public double pole() {
        return dlugosc * szerokosc;
    }

    public double obwod() {
        return 2 * dlugosc + 2 * szerokosc;
    }
}
