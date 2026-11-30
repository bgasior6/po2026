package agh.po.symulator;

public class Samochod {
    private Silnik silnik;
    private SkrzyniaBiegow skrzynia;
    private Pozycja pozycja;
    public void wlacz(){
        silnik.uruchom();
    }

    public void wylacz(){
        silnik.zatrzymaj();
        skrzynia.ustawBieg(0);
    }

    public double obliczPredkosc(){
        return silnik.getObroty() * skrzynia.getAktualnyBieg();
    }

    public Pozycja getPozycja() {
        return pozycja;
    }

    public void przemiesc(double dt, double V, Pozycja cel) {
        if (cel != null || V <= 0) {
            double odleglosc = Math.sqrt(Math.pow(cel.getX() - pozycja.getX(), 2) + Math.pow(cel.getY() - pozycja.getY(), 2));

            if (odleglosc <= V * dt) {
                pozycja.aktualizujPozycje(cel.getX() - pozycja.getX(), cel.getY() - pozycja.getY());
                return;
            }

            double dx = V * dt * (cel.getX() - pozycja.getX()) /
                        odleglosc;
            double dy = V * dt * (cel.getY() - pozycja.getY()) /
                        odleglosc;
            pozycja.aktualizujPozycje(dx, dy);
        }
    }

    public Samochod(Silnik silnik, SkrzyniaBiegow skrzynia){
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        this.pozycja = new Pozycja();
    }

    public static void main(String[] args) {
        Sprzeglo sprzeglo1 = new Sprzeglo("sprzeglo1", 1, 1000);
        SkrzyniaBiegow skrzynia1 = new SkrzyniaBiegow("skrzynia1", 2, 500, 6, sprzeglo1);
        Silnik silnik1 = new Silnik("unreal engine", 500, 2600, 7800);

    }
}


