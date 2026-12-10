package objektuak.POO_4_Futboltalde;

public class Jokalaria {
    private String izena, posizioa;
    private static int zenbakia;
    public void setIzena(String iz){
        this.izena=iz;
    }
    public String getIzena(){
        return izena;
    }
    public void setPosizio(String pos){
        this.posizioa=pos;
    }
    public String getPosizio(){
        return posizioa;
    }
    public void setZenb(int znb){
        this.zenbakia=znb;
    }
    public int getZenbaki(){
        return zenbakia;
    }
    Jokalaria(String izena, String posizioa, int zenbakia){
        setIzena(posizioa);
        setPosizio(posizioa);
        setZenb(zenbakia);
    }
   
}
