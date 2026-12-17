package agh.po.symulator;

public class Samochod {
    private Pozycja pozycja;
    private Silnik silnik;
    private SkrzyniaBiegow skrzynia;
    private Sprzeglo sprzeglo;
    private boolean stan;
    private String nrRejest;
    private String model;
    private int predkoscMax;

    public void wlacz(){
        this.stan = true;
        this.silnik.uruchom();
    }
    public void wylacz(){
        this.stan = false;
        this.silnik.zatrzymaj();
    }
    public void jedzDo(String cel){

    }
    public double getWaga(){

        return silnik.getWaga()+skrzynia.getWaga()+ sprzeglo.getWaga();
    }
    public Samochod(String nazwa, String rejest, int vmax){
        this.model = nazwa;
        this.nrRejest = rejest;
        this.predkoscMax = vmax;
        this.silnik = new Silnik(6000);
        this.sprzeglo = new Sprzeglo();
        this.skrzynia = new SkrzyniaBiegow(6, this.sprzeglo);
        this.pozycja = new Pozycja(0, 0);

    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getPredkoscMax() {
        return predkoscMax;
    }

    public void setPredkoscMax(int predkoscMax) {
        this.predkoscMax = predkoscMax;
    }

    public String getNrRejest() {
        return nrRejest;
    }

    public void setNrRejest(String nrRejest) {
        this.nrRejest = nrRejest;
    }

    public int getPredkosc() {
        return Math.min(this.predkoscMax, this.skrzynia.getAktualnyBieg() * this.silnik.getObroty() / 100);
    }

    public void setSilnik(Silnik silnik) {
        this.silnik = silnik;
    }

    public void setSkrzynia(SkrzyniaBiegow skrzynia) {
        this.skrzynia = skrzynia;
    }

    public boolean isStan() {
        return stan;
    }

    public void setStan(boolean stan) {
        this.stan = stan;
    }

    public Silnik getSilnik() {
        return this.silnik;
    }

    public SkrzyniaBiegow getSkrzynia() {
        return skrzynia;
    }

    public Sprzeglo getSprzeglo() {
        return sprzeglo;
    }

    public void setSprzeglo(Sprzeglo sprzeglo) {
        this.sprzeglo = sprzeglo;
    }
    public Pozycja getPozycja() {
        return pozycja;
    }
    @Override
    public String toString() {
        return model + " (" + nrRejest + ")";
    }
}
