package objektuak.objetu10_hegazkina;

public class Hegazkina {
    private String bidaiarizena, helmuga, hegaldia;
    private int eserlekuzenb;
    private boolean fakturatuta;

    public void setBidaizarizena(String izena){
        this.bidaiarizena=izena;
    }
    public String getBidaiarizena(){
        return bidaiarizena;
    }
     public void sethelmuga(String helmuga){
        this.helmuga=helmuga;
    }
    public String gethelmuga(){
        return helmuga;
    }
    public void sethegaldia(String hegaldia){
        this.hegaldia=hegaldia;
    }
    public String gethegaldia(){
        return hegaldia;
    }
    public void setEserlekua(int eserlekua){
        this.eserlekuzenb=eserlekua;
    }
    public int getEserlekua(){
        return eserlekuzenb;
    }
    public boolean getFakturatua(){
        return fakturatuta;
    }
    public void fakturatu(){
        this.fakturatuta=true;
    }
    public void deskribatu(){
        System.out.println("Bidaiariaren izena: "+getBidaiarizena());
        System.out.println("Hegaldia: "+gethegaldia());
        System.out.println("Helmuga: "+gethelmuga());
        System.out.println("Eserleku zenbakia: "+getEserlekua());
        System.out.println("Fakturatua? "+getFakturatua());
    }
}
