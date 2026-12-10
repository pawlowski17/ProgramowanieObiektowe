public class Punkt {
    double x;
    double y;

    public Punkt() {
        this.x = 0.0;
        this.y = 0.0;
    }

    public Punkt(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public void wyswietlWspolrzedne() {
        System.out.println("Punkt(" + x + ", " + y + ")");
    }
}
