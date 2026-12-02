package objektuak.objetu5;

public class Autoa {
    int abiadura;
    public int abiaduraErakutsi(){
        System.out.println(" "+abiadura+"Km/h-ra zoaz");
        return abiadura;
    }
    public void azeleratu(int zenbat){
        abiadura=abiadura+zenbat;
        System.out.println(" "+zenbat+"Km/h azeleratu duzu");
    }

    public void dezeleratu(int zenbat){
        abiadura=abiadura-zenbat;
        System.out.println(" "+zenbat+"Km/h dezeleratu duzu");
    }
    public Autoa(){
        this.abiadura=0;
    }

}
