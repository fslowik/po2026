package agh.po.symulator;

public class Sprzeglo extends Komponent{
    protected boolean stanSprzegla;
    public void wcisnij(){
        this.stanSprzegla = true;
    }
    public void zwolnij(){
        this.stanSprzegla = false;
    }
    public boolean getStanSprzegla(){
        return stanSprzegla;
    }
    public Sprzeglo() {
        this.nazwa = "sprzeglo";
        this.waga = 20;
        this.cena = 1500;
        this.stanSprzegla = false;
    }
}
