package agh.po.symulator;

import jdk.jshell.spi.ExecutionControlProvider;

import java.util.concurrent.ExecutionException;

public class SkrzyniaBiegow extends Komponent{
    private int aktualnyBieg;
    private int iloscBiegow;

    Sprzeglo sprzeglo;

    public Sprzeglo getSprzeglo(){
        return sprzeglo;
    }
    public void zwiekszBieg() throws Exception {
        if (!sprzeglo.getStanSprzegla()){
            throw new Exception("Nie można zmienic biegu bez sprzegla!");
        }
        if (aktualnyBieg < iloscBiegow){
            aktualnyBieg++;
        }
        else{
            System.out.println("Masz juz najwyzszy bieg!");
        }
    }

    public void zmniejszBieg() throws Exception{
        if (!sprzeglo.getStanSprzegla()){
            throw new Exception("Nie można zmienic biegu bez sprzegla!");
        }
        if(aktualnyBieg > 0){
            aktualnyBieg--;
        }
        else{
            System.out.println("Masz juz najnizszy bieg!");
        }
    }

    public void ustawBieg(int bieg){
        aktualnyBieg = bieg;
    }

    public int getAktualnyBieg(){
        return aktualnyBieg;
    }

    public double zwrocPrzelozenie(){
        if (aktualnyBieg == 0) {
            return 0.0;
        }
        return 1.0 + (aktualnyBieg - 1) * 0.25;
    }

    public SkrzyniaBiegow(String nazwa, int waga, float cena, int iloscBiegow, Sprzeglo sprzeglo){
        super(nazwa, waga, cena);
        this.aktualnyBieg = 0;
        this.iloscBiegow = iloscBiegow;
        this.sprzeglo = sprzeglo;
    }
}
