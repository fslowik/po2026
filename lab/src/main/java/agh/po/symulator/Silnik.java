package agh.po.symulator;

public class Silnik extends Komponent {
    private final int maxObroty;
    private int obroty;
    public void uruchom(){
        this.obroty = 1000;
    }
    public void zatrzymaj(){
        this.obroty = 0;
    }

    public void zwiekszObroty(int delta){
        this.obroty = Math.min(this.obroty + delta, this.maxObroty);
    }
    public void zmniejszObroty(int delta){
        if(this.obroty - delta >=1000){
            this.obroty = this.obroty - delta;
        }else zatrzymaj();
    }
    public Silnik(int maxObr){
        this.maxObroty = maxObr;
        this.obroty = 0;
    }
    public int getObroty() {
        return obroty;
    }


}
