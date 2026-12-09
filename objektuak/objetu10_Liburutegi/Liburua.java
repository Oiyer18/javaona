package objektuak.objetu10_Liburutegi;

public class Liburua {
    String izenburu;
    Idazlea idazlea;

    Liburua(String izenburu, Idazlea idazle){
        setIdazle(idazle);
        setIzenburu(izenburu);
    }
    public void setIzenburu(String izenburu){
        this.izenburu=izenburu;
    }
    public void setIdazle(Idazlea idazle){
        this.idazlea=idazle;
    }
    public Idazlea getIdazle(){
        return idazlea;
    }
    public String getIzenburu(){
        return izenburu;
    }
}
