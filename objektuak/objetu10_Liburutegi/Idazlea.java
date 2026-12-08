package objektuak.objetu10_Liburutegi;

public class Idazlea {
    private String izbez, nazionalitatea;
    Idazlea(String izbez,String nazionalitatea){
        setIzbez(izbez);
        setNazionalitatea(nazionalitatea);
    }
    public void setIzbez(String izbez){
        this.izbez=izbez;
    }
    public void setNazionalitatea(String nazionalitatea){
        this.nazionalitatea=nazionalitatea;
    }
    public String getIzbez(){
        return izbez;
    }
    public String getNazio(){
        return nazionalitatea;
    }
}
