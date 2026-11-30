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

    public int getObroty() {
        return obroty;
    }

    public void zwiekszObroty(){
        if (obroty > 0) {
            if (obroty + 300 <= maxObroty) {
                obroty += 300;
            }
            else {
                obroty = maxObroty;
            }
        }
    }

    public void zmniejszObroty(){
        if (obroty > 0) {
            if (obroty - 300 >= 700) {
                obroty -= 300;
            }
            else {
                obroty = 700;
            }
        }
    }

    public Silnik(String name, int waga, float cena, int maxObroty){
        super(name, waga, cena);
        this.maxObroty = maxObroty;
    }
}
