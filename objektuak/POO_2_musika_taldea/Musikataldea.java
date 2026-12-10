package objektuak.POO_2_musika_taldea;

import java.util.ArrayList;

public class Musikataldea {
    private String izena;
    private ArrayList<Musikaria> Musikariak;
    Musikataldea(String izena){
        this.Musikariak=new ArrayList<>();
        setIzena(izena);
    }
    public void setIzena(String isena){
        this.izena=isena;
    }
    public void musikariakGehitu(Musikaria m){
        Musikariak.add(m);
    }
    public void musikariakErakutsi(){
        for(int i=0;i<Musikariak.size();i++){
            System.out.println((i+1)+". Musikaria: "+Musikariak.get(i).getIzena()+" instrumentua: "+Musikariak.get(i).getInstrumentua()+" Adina: "+Musikariak.get(i).getAdina());
        }
    }
    public void instrumentuagatikBilatu(String instrumentua){
        for(int i=0;i<Musikariak.size();i++){
            if(Musikariak.get(i).getInstrumentua().equals(instrumentua)){
                System.out.println("Izena: "+Musikariak.get(i).getIzena());
            }
        }
    }
}
