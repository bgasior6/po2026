package agh.po.symulator;

public class Silnik extends Komponent{
    private int maxObroty;
    private int obroty;

    public void uruchom(){
        obroty = 700;
    }

    public void zatrzymaj(){
        obroty = 0;
    }

    public Silnik(String name, int waga, float cena, int maxObroty){
        super(name, waga, cena);
        this.maxObroty = maxObroty;
    }
}
