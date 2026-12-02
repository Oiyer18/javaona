package objektuak.objetu4;

public class Ikaslea {
    String izena, abizena;
    int adina, ikasturtea;
    public Ikaslea(String izena, String abizena, int adina, int ikasturtea){
        this.izena=izena;
        this.abizena=abizena;
        this.adina=adina;
        this.ikasturtea=ikasturtea;
    }
    public void adinekoaDa(){
        if(adina>17){
            System.out.println("Ikaslea adin nagusikoa da");
        }else{
            System.out.println("Ikaslea adin txikikoa da");
        }
    }
    public void informazioaErakutsi(){
        System.out.println("Izena: "+izena);
        System.out.println("Abizena: "+abizena);
        System.out.println("Ikasturtea: "+ikasturtea);
        System.out.println(""+izena+" "+abizena+" "+adina+" urte ditu");    
    }
}
