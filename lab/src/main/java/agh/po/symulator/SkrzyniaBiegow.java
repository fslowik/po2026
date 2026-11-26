package agh.po.symulator;

public class SkrzyniaBiegow extends Komponent{
    private int aktualnyBieg;
    private final int iloscBiegow;
    private Sprzeglo sprzeglo;
    public void zwiekszBieg() throws Exception {
        if(sprzeglo.stanSprzegla){
            if(this.aktualnyBieg < this.iloscBiegow){
                this.aktualnyBieg++;
            }
        }else throw new Exception("nie wcisnieto sprzegla");
    }
    public void zmniejszBieg() throws Exception {
        if(sprzeglo.stanSprzegla){
            if(this.aktualnyBieg < this.iloscBiegow){
                this.aktualnyBieg--;
            }
        }else throw new Exception("nie wcisnieto sprzegla");
    }
    public SkrzyniaBiegow(int iloscBiegow){
        this.iloscBiegow = iloscBiegow;
        this.aktualnyBieg = 0;
        this.sprzeglo.zwolnij();
    }
}
