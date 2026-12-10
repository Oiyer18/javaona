package objektuak.POO_2_musika_taldea;

public class Musikaria {
    private String izena, instrumentua;
    private int adina;
    Musikaria(String izena, String instrumentua, int adina){
        setInstrumentua(instrumentua);
        setIzena(izena);

    }
    public void setIzena(String izena){
        this.izena=izena;
    }
    public void setInstrumentua(String instrumentua){
        this.instrumentua=instrumentua;
    }
    public void setAdina(int adina){
        this.adina=adina;
    }
    public int getAdina(){
        return adina;
    }
    public String getIzena(){
        return izena;
    }
    public String getInstrumentua(){
        return instrumentua;
    }
}
