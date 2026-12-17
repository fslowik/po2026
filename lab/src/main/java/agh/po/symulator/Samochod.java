package agh.po.symulator;

import java.util.ArrayList;
import java.util.List;

public class Samochod {
    private final List<SamochodListener> listeners = new
            ArrayList<>();
    public void addListener(SamochodListener l) { listeners.add(l); }
    public void removeListener(SamochodListener l)
    { listeners.remove(l); }
    private void notifyListeners() {
        for (SamochodListener l : listeners) {
            l.update();
        }
    }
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
        notifyListeners();
    }
    public void wylacz(){
        this.stan = false;
        this.silnik.zatrzymaj();
        notifyListeners();
    }
    public void jedzDo(String cel){
        notifyListeners();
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
    public void zwiekszBieg() throws Exception {
        this.skrzynia.zwiekszBieg();
        notifyListeners();
    }

    public void zmniejszBieg() throws Exception {
        this.skrzynia.zmniejszBieg();
        notifyListeners();
    }

    public void dodajGazu(int delta) {
        this.silnik.zwiekszObroty(delta);
        notifyListeners();
    }

    public void ujmijGazu(int delta) {
        this.silnik.zmniejszObroty(delta);
        notifyListeners();
    }

    public void wcisnijSprzeglo() {
        this.sprzeglo.wcisnij();
        notifyListeners();
    }

    public void zwolnijSprzeglo() {
        this.sprzeglo.zwolnij();
        notifyListeners();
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
