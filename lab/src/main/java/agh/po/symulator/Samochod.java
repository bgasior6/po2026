package agh.po.symulator;

public class Samochod {
    private Silnik silnik;
    private SkrzyniaBiegow skrzynia;
    private Pozycja pozycja;
    private String model;
    private String nr_rej;
    private Integer waga;

    public void wlacz(){
        silnik.uruchom();
    }

    public void wylacz(){
        silnik.zatrzymaj();
        skrzynia.ustawBieg(0);
    }

    public Integer getWaga(){
        return waga;
    }

    public String getModel(){
        return model;
    }

    public String getNr_rej(){
        return nr_rej;
    }

    public SkrzyniaBiegow getSkrzynia(){
        return skrzynia;
    }

    public Silnik getSilnik(){
        return silnik;
    }

    public double getPredkosc(){
        return silnik.getObroty() * skrzynia.zwrocPrzelozenie();
    }

    public Pozycja getPozycja() {
        return pozycja;
    }

    public Samochod(String model, String nr_rej, Integer waga, Silnik silnik, SkrzyniaBiegow skrzynia){
        this.waga = waga;
        this.model = model;
        this.nr_rej = nr_rej;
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


