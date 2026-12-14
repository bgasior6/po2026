package agh.po.symulator;

import static org.junit.jupiter.api.Assertions.*;

class SamochodTest {

    @org.junit.jupiter.api.Test
    void przemiesc() {
        Sprzeglo sprzeglo = new Sprzeglo("sprzeglo1", 1, 1000);
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("skrzynia1", 2, 500, 6, sprzeglo);
        Silnik silnik = new Silnik("silnik1", 500, 2600, 7800);
        Samochod auto = new Samochod("Audi", "TLW20137", 2500, silnik, skrzynia);

        Pozycja cel = new Pozycja(30, 40);
        auto.getPozycja().przemiesc(1.0, 10.0, cel);

        assertEquals(6.0, auto.getPozycja().getX(), 0.001);
        assertEquals(8.0, auto.getPozycja().getY(), 0.001);
    }

    @org.junit.jupiter.api.Test
    void zwieksz_zmniejsz_Obroty(){
        Silnik silnik = new Silnik("silnik2", 500, 2600, 7800);
        silnik.uruchom();
        int obroty = silnik.getObroty();
        silnik.zwiekszObroty();
        int zwiekszone_obroty = silnik.getObroty();
        silnik.zmniejszObroty();
        int zmniejszone_obroty = silnik.getObroty();
        assertEquals(obroty + 300, zwiekszone_obroty);
        assertEquals(zwiekszone_obroty - 300, zmniejszone_obroty);
    }

    @org.junit.jupiter.api.Test
    void zwiekszBiegBezSprzegla() throws Exception{
        Sprzeglo sprzeglo = new Sprzeglo("sprzeglo1", 1, 1000);
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("skrzynia1", 2, 500, 6, sprzeglo);
        assertThrows(Exception.class, () -> skrzynia.zwiekszBieg());
        assertEquals(0, skrzynia.getAktualnyBieg());
    }

    @org.junit.jupiter.api.Test
    void zwiekszBiegZeSprzeglem() throws Exception{
        Sprzeglo sprzeglo = new Sprzeglo("sprzeglo1", 1, 1000);
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("skrzynia1", 2, 500, 6, sprzeglo);
        sprzeglo.wcisnij();
        skrzynia.zwiekszBieg();
        assertEquals(1, skrzynia.getAktualnyBieg());
    }
    @org.junit.jupiter.api.Test
    void zmniejszBiegBezSprzegla() throws Exception {
        Sprzeglo sprzeglo = new Sprzeglo("sprzeglo1", 1, 1000);
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("skrzynia1", 2, 500, 6, sprzeglo);
        sprzeglo.wcisnij();
        skrzynia.zwiekszBieg();
        sprzeglo.zwolnij();
        assertThrows(Exception.class, () -> skrzynia.zmniejszBieg());
        assertEquals(1, skrzynia.getAktualnyBieg());
    }
    @org.junit.jupiter.api.Test
    void zmniejszZeSprzeglem() throws Exception {
        Sprzeglo sprzeglo = new Sprzeglo("sprzeglo1", 1, 1000);
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("skrzynia1", 2, 500, 6, sprzeglo);
        sprzeglo.wcisnij();
        skrzynia.zwiekszBieg();
        skrzynia.zmniejszBieg();
        assertEquals(0, skrzynia.getAktualnyBieg());
    }
}