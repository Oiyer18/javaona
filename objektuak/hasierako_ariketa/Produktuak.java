package objektuak.hasierako_ariketa;

public class Produktuak {  
        String izena;
        private double prezioa;
        private int stock;
    public Produktuak(String izena, double prezioa, int stock){
        this.izena=izena;
        setPrezioa(prezioa);
        setStock(stock);
    }
    public void erakutsiInformazioa(){
        System.out.println("Izena: "+izena+"| Prezioa: "+prezioa+"| Stock: "+stock  );
    }
    public void aldatuPrezioa(double prezioBerria){
        prezioa=prezioBerria;
        System.out.println("Prezioa eguneratu da.");
    }
    public double kalkulatuBalioa(){
        System.out.println("Balioa: "+prezioa*stock);
        return prezioa*stock;
    }
    public void saldu(int kopurua){
        stock=stock-kopurua;
        System.out.println("Saldu da eta stockari kendu zaio");
    }
    public String getIzena(){
        return izena;
    }
    public double getPrezioa(){
        return prezioa;
    }
    public int getStock(){
        return stock;
    }
    public void setPrezioa(double prezioa){
        this.prezioa=prezioa;
        if(prezioa<=0){
            this.prezioa = 10;
        }
    }
    public void setStock(int stock){
        this.stock=stock;
        if(stock<0){
            this.stock = 0;
        }
    }

}
