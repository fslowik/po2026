package agh.po.symulator;

public class Pozycja {
    protected double x;
    protected double y;
    public void aktualizujPozycje(double deltaX, double deltaY){
        this.x = this.x + deltaX;
        this.y = this.y + deltaY;
    }
    public String getPozycja(){
        String pozX = String.valueOf(this.x);
        String pozY = String.valueOf(this.y);
        return pozX + " " + pozY;
    }
    public Pozycja(double x,double y){
        this.x = x;
        this.y=y;
    }
    public double getX() {
        return x;
    }
    public double getY() {
        return y;
    }

    public void przemiesc(double dt, double V, Pozycja cel){
        if (this.x != cel.getX() || this.y != cel.getY()) {
            double odleglosc = Math.sqrt(Math.pow(this.x - cel.getX(), 2) + Math.pow(this.y-cel.getY(),2));
            double dx = V * dt * (cel.getX() - this.x) / odleglosc;
            double dy = V * dt * (cel.getY() - this.y) / odleglosc;
            if(odleglosc >Math.sqrt(Math.pow(dx, 2) + Math.pow(dy,2))){
                this.x+=dx;
                this.y+=dy;
            }else{
                this.x = cel.getX();
                this.y=cel.getY();
            }

        }



    }

}
