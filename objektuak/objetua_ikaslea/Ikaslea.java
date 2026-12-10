package objektuak.objetua_ikaslea;

public class Ikaslea {
    private String izena,abizena;
    private double nota;
    private static int kopuruatotala=0;
    public Ikaslea(String izena, String abizena, double nota){
        this.izena=izena;
        this.abizena=abizena;
        setNota(nota);
        kopuruatotala++;
    }
    public void setNota(double nota){
        this.nota=nota;
    }
    public String getIzena(){
        return izena;
    }
    public String getAbizena(){
        return abizena;
    }
    public double getNota(){
        return nota;
    }
     @Override 
    public String toString(){
        return ("Izena: "+getIzena()+" Abizena: "+getAbizena());
    }
   
    public boolean equals(Ikaslea ik){
        if(toString().equals(ik.toString())){
            return true;
        }else{
            return false;
        }
    }
   public static int getKopurua(){
    return kopuruatotala;
   }
}
