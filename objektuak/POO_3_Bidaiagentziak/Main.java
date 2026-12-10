package objektuak.POO_3_Bidaiagentziak;


public class Main {
    public void main(String[]args){
       Bidaiaria b1 = new Bidaiaria("Oier", 22);
       Bidaiaria b2 = new Bidaiaria("Maider", 20);
       Bidaiaria b3 = new Bidaiaria("Hugo", 23);
       Bidaiaria b4 = new Bidaiaria("Manex", 22);
       Bidaia bid = new Bidaia("Bilbi", 30);
       bid.bidaiariaGehitu(b1);
       bid.bidaiariaGehitu(b2);
       bid.bidaiariaGehitu(b3);
       bid.bidaiariaGehitu(b4);
       bid.bidaiariakErakutsi();
       System.out.println("bidaiari kopurua: "+Bidaia.kopurua());
       double zenbat = Bidaia.kopurua();
       if(zenbat!=0){
        System.out.println("Bidaia pertsonako: "+bid.bidaiaPertsonako());
       }else{
        System.out.println("Ez dago bidaiaririk beraz inorrek ez du ordaintzen");
       }
    }   
}
