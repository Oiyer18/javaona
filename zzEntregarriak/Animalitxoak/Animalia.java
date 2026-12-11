package zzEntregarriak.Animalitxoak;

public class Animalia {
    private String izena;
    private int espeziea;
    private boolean adoptatua;
    Animalia(String izena,int espeziea,boolean adoptatua){
        setIzena(izena);
        setEspeziea(espeziea);
        setAdoptatu(adoptatua);
    }
    public void setIzena(String izena){
        this.izena=izena;
    }
    public String getIzena(){
        return izena;
    }
    public void setEspeziea(int espeziea){
        this.espeziea=espeziea;
    }
    public int getEspeziea(){
        return espeziea;
    }
    public void setAdoptatu(boolean adoptatua){
        this.adoptatua=adoptatua;
    }
    public String getAdoptatu(){
        if(this.adoptatua==true){
            return "Bai";
        }else{
            return "Ez";
        }
    }
    public static String getEspezieIzena(int zenb){
        String erantzuna="";
        switch (zenb) {
            case 1:
                erantzuna= "Katua";

                break;
        
            case 2:
                erantzuna="Hegaztia";
                break;
            case 3:

            erantzuna="Dordoka";

                break;
            case 4:

            erantzuna= "Beste bat";

                break;
            case 0:

            erantzuna= "Txakurra";

                break;
        }
        return erantzuna;
    }
    public String toString(){
        String erantzuna="Izena: "+getIzena()+" |Espeziea: "+getEspezieIzena(getEspeziea())+" |Adoptatua: "+getAdoptatu();
        return erantzuna;
    }
}
