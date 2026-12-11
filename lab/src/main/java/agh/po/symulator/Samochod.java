package agh.po.symulator;

public class Samochod {
    private Silnik silnik;
    private SkrzyniaBiegow skrzynia;
    private Pozycja pozycja;
    private String model;
    private String nr_rej;

    public void wlacz(){
        silnik.uruchom();
    }

    public void wylacz(){
        silnik.zatrzymaj();
        skrzynia.ustawBieg(0);
    }

    public double obliczPredkosc(){
        return silnik.getObroty() * skrzynia.zwrocPrzelozenie();
    }

    public Pozycja getPozycja() {
        return pozycja;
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


