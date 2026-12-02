package objektuak.objetu8_Pertsonak;

public class Pertsona {
    private String izena,abizena,nortasunAgiria;
    private boolean ezkondua;
    private int adina;
    public Pertsona(String izena, String abizena, String nortasunAgiria, boolean ezkondua,int adina){
        setAbizena(abizena);
        setIzena(izena);
        setNortasun(nortasunAgiria);
        setEzkondu(ezkondua);
        setAdina(adina);
    }
    public String getIzena(){
        return izena;
    }
    public String getAbizena(){
        return abizena;
    }
    public int getAdina(){
        return adina;
    }
    public void setAdina(int adina){
        this.adina=adina;
    }
    public String getNortasun(){
        return nortasunAgiria;
    }
    public void setIzena(String izena){
        this.izena=izena;
    }
    public void setAbizena(String abizena){
        this.abizena=abizena;
    }
    public void setNortasun(String nortasun){
        this.nortasunAgiria=nortasun;
    }
    public void setEzkondu(boolean ezkondu){
        this.ezkondua=ezkondu;
    }
    public boolean getEzkondu(){
        return ezkondua;
    }
    public void datuakErakutsi(){
        System.out.println(" Pertsonaren izena: "+getIzena());
        System.out.println(" Pertsonaren abizena: "+getAbizena());
        System.out.println(" Pertsonaren adina: "+getAdina());
        System.out.println("Pertsonaren nortasun agiria: "+getNortasun());
        System.out.println("Pertsona ezkonduta dago? "+getEzkondu());
        System.out.print("\n");
    }
}
