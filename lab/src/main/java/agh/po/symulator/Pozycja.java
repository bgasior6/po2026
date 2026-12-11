package agh.po.symulator;

public class Pozycja {
    private double x;
    private double y;

    public Pozycja() {
        this.x = 0;
        this.y = 0;
    }

    public Pozycja(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public void aktualizujPozycje(double deltaX, double deltaY){
        this.x += deltaX;
        this.y += deltaY;
    }

    public void przemiesc(double dt, double V, Pozycja cel) {
        if (cel != null) {
            double odleglosc = Math.sqrt(Math.pow(cel.getX() - x, 2) + Math.pow(cel.getY() - y, 2));

            if (odleglosc <= V * dt) {
                aktualizujPozycje(cel.getX() - x, cel.getY() - y);
                return;
            }

            double dx = V * dt * (cel.getX() - getX()) /
                    odleglosc;
            double dy = V * dt * (cel.getY() - getY()) /
                    odleglosc;
            aktualizujPozycje(dx, dy);
        }
    }
    public double getX(){
        return x;
    }

    public double getY(){
        return y;
    }

    public String getPozycja(){
        return "Aktualna pozycja x: " + x + "y: " + y;
    }


}
