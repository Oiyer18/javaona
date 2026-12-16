package Fitxategiak_idazten.Dendaprod;

public class Produktua {
    private String izena;
    private double prezioa;
    private int stock;

    public Produktua(String izena, double prezioa, int stock){
        setIzena(izena);
        setPrezioa(prezioa);
        setStock(stock);
    }
    public void setIzena(String izena){
        this.izena=izena;
    }
    public String getIzena(){
        return izena;
    }
    public void setPrezioa(double prezioa){
        this.prezioa=prezioa;
    }
    public double getPrezioa(){
        return prezioa;
    }
    public void setStock(int stock){
        this.stock=stock;
    }
    public int getStock(){
        return stock;
    }
    @Override
    public String toString(){
       System.out.println("Izena: "+getIzena()+" Prezioa: "+getPrezioa()+" Stock: "+getStock());
       return "Izena: "+getIzena()+" Prezioa: "+getPrezioa()+" Stock: "+getStock();
    }
        
}
