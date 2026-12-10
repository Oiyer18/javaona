package objektuak.POO_3_Bidaiagentziak;

public class Bidaiaria {
    private  String izena;
    private int adina;

    Bidaiaria(String izena, int adina){
        setAdina(adina);
        setIzena(izena);
    }
    public void setIzena(String izena){
        this.izena=izena;
    }
    public void setAdina(int adina){
        this.adina=adina;
    }
    public String getIzena(){
        return izena;
    }
    public int getAdina(){
        return adina;
    }
}
