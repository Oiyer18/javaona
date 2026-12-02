package objektuak.Eraikitzailea;

public class Produktuak {
    String izena;
    int adina;
    boolean baserri;

    public Produktuak(String izena, int adina, boolean baserri){
        this.izena=izena;
        this.adina=adina;
        this.baserri=baserri;

    }
    public Produktuak(){
        this.izena="Izenik gabe";
        this.adina=23;
        this.baserri=false;
    }
} 


