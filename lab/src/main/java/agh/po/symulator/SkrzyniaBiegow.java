package agh.po.symulator;

public class SkrzyniaBiegow extends Komponent{
    private int aktualnyBieg;
    private int iloscBiegow;

    Sprzeglo sprzeglo;

    public void zwiekszBieg(){
        if (aktualnyBieg < iloscBiegow){
            aktualnyBieg++;
        }
        else{
            System.out.println("Masz juz najwyzszy bieg!");
        }
    }

    public void zmniejszBieg(){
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


    public SkrzyniaBiegow(String nazwa, int waga, float cena, int iloscBiegow){
        super(nazwa, waga, cena);
        this.aktualnyBieg = 0;
        this.iloscBiegow = iloscBiegow;
    }
}
