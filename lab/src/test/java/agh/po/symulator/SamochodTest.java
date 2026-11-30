package agh.po.symulator;

import static org.junit.jupiter.api.Assertions.*;

class SamochodTest {

    @org.junit.jupiter.api.Test
    void przemiesc() {
        Sprzeglo sprzeglo = new Sprzeglo("sprzeglo1", 1, 1000);
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("skrzynia1", 2, 500, 6, sprzeglo);
        Silnik silnik = new Silnik("silnik1", 500, 2600, 7800);
        Samochod auto = new Samochod(silnik, skrzynia);

        Pozycja cel = new Pozycja(30, 40); // odleglosc = 50
        auto.przemiesc(1.0, 10.0, cel);    // krok = 10 -> dx = 6, dy = 8

        assertEquals(6.0, auto.getPozycja().getX(), 0.001);
        assertEquals(8.0, auto.getPozycja().getY(), 0.001);
    }
}