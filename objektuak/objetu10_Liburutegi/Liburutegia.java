package objektuak.objetu10_Liburutegi;

import java.util.ArrayList;

public class Liburutegia {
        private ArrayList<Liburua>liburuak;
        private String izena;
        Liburutegia(String izena){
            this.izena=izena;
            this.liburuak= new ArrayList<>();
        } 

    public void gehituLiburua(Liburua l1){
        liburuak.add(l1);
    }
    public void erakutsiLiburuak(){
        for(int i=0;i<liburuak.size();i++){
            System.out.println((i+1)+". Liburua: "+liburuak.get(i).getIzenburu());
        }
    }
    public Integer liburuaBilatu(String izenburua){
        for(int i=0;i<liburuak.size();i++){
            if(liburuak.get(i).getIzenburu().equals(izenburua)){
               
                return i+1;
            }
        }
        return null;
    }
}
