package objektuak.hasierako_ariketa;

public class Main {
    public void main(String[]args){
   
        Produktuak p1 =new Produktuak("java_liburua", 89.23,9);
       
        Produktuak p2= new Produktuak("html_liburua",27.3,23);
      
        
        p1.erakutsiInformazioa();
        p1.aldatuPrezioa(p1.getPrezioa()*2);
        p1.erakutsiInformazioa();
        p1.kalkulatuBalioa();
        p1.saldu(1);
        p1.erakutsiInformazioa();

        p2.erakutsiInformazioa();
        p2.aldatuPrezioa(p2.getPrezioa()*2);
        p2.erakutsiInformazioa();
        p2.kalkulatuBalioa();
        p2.saldu(15);
        p2.erakutsiInformazioa();

    }
}
    