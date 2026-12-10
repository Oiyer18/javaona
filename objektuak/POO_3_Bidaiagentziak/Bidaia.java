package objektuak.POO_3_Bidaiagentziak;

import java.util.ArrayList;

public class Bidaia {
    private String helmuga;
    private int prezioa;
    private static int zenbatekoa=0;
    private ArrayList<Bidaiaria> Bidaiari;

    Bidaia(String helmuga, int prezioa){
        Bidaiari = new ArrayList<>();
        setHelmuga(helmuga);
        setPrezioa(prezioa);
    }
    public void setHelmuga(String helm){
        this.helmuga=helm;
    }
    public void setPrezioa(int prez){
        this.prezioa=prez;
    }
    public int getPrezioa(){
        return prezioa;
    }
    public void bidaiariaGehitu(Bidaiaria b1){
        Bidaiari.add(b1);
        zenbatekoa++;
    }
    public void bidaiariakErakutsi(){
        for(int i=0;i<Bidaiari.size();i++){
            System.out.println((i+1)+". "+Bidaiari.get(i).getIzena()+" adina: "+Bidaiari.get(i).getAdina());
        }
    }
    public static int kopurua(){
        return zenbatekoa;
    }
    public double bidaiaPertsonako(){
        if(Bidaia.kopurua()!=0){
            return getPrezioa()/kopurua();
        }else{
            return 0;
        }
        
    }
}
