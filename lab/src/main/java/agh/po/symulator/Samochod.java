package agh.po.symulator;

public class Samochod {
    Silnik silnik;
    SkrzyniaBiegow skrzynia;

    public void wlacz(){
        silnik.uruchom();
    }

    public void wylacz(){
        silnik.zatrzymaj();
        skrzynia.ustawBieg(0);
    }

    public Samochod(Silnik silnik, SkrzyniaBiegow skrzynia){
        this.silnik = silnik;
        this.skrzynia = skrzynia;
    }

    public static void main(String[] args) {
        Sprzeglo sprzeglo1 = new Sprzeglo("sprzeglo1", 1, 1000);
        SkrzyniaBiegow skrzynia1 = new SkrzyniaBiegow("skrzynia1", 2, 500, 6);
        Silnik silnik1 = new Silnik("unreal engine", 500, 2600, 7800);

        Samochod auto = new Samochod(silnik1, skrzynia1);
        auto.skrzynia.ustawBieg(5);
        System.out.println(auto.skrzynia.getAktualnyBieg());
        auto.skrzynia.zmniejszBieg();
        System.out.println(auto.skrzynia.getAktualnyBieg());

    }
}


