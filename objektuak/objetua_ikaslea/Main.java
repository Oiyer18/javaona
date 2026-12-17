package objektuak.objetua_ikaslea;

import java.util.ArrayList;



public class Main {
    public void main(String[]args){
        Ikaslea ik1 = new Ikaslea("oier","bocos",5);
        erakutsiIkaslea(ik1);
        ArrayList<Ikaslea> Ikasleak=new ArrayList<>();
        Ikaslea ik2= sortuIkaslea("Andoni", "Susin", 5);
        
        System.out.println(ik1.toString());
        System.out.println(ik2.toString());
        erakutsiIkaslea(ik2);
        Ikaslea ik3= sortuIkaslea("jaimito","pepito" , 10);
        erakutsiIkaslea(null);
        erakutsiIkaslea(ik3);
        igoNota(null, 12);
        System.out.println(ik1 == ik2);
        System.out.println(ik1.equals(ik2));
        Ikasleak.add(ik1);
        Ikasleak.add(ik2);
        Ikasleak.add(ik3);
        System.out.println("Ikasle kopuru totala: "+ Ikaslea.getKopurua());
        for(int i=0;i<Ikasleak.size();i++){
            System.out.println(Ikasleak.get(i).toString());
        }
        Ikasleak.remove(0);
        for(int i=0;i<Ikasleak.size();i++){
            System.out.println(Ikasleak.get(i).toString());
        }Ikasleak.remove(0);
        for(int i=0;i<Ikasleak.size();i++){
            if(Ikasleak.get(i).getIzena()=="oier"&&Ikasleak.get(i).getAbizena()=="bocos"){
                System.out.println("Oier bocos ikaslea barruan dago");
            }
        }
         
    }
    public void erakutsiIkaslea(Ikaslea ik){
        if(ik==null){
            System.out.println("Ikasle null");
        }else{
        System.out.println("Izena: "+ik.getIzena());
        System.out.println("Abizena: "+ik.getAbizena());
        System.out.println("Nota: "+ik.getNota());
        }
       
    }
    public void igoNota(Ikaslea ik, double nota){
        if(ik==null){
            System.out.println("ikaslea null da");
        }else{
         ik.setNota(nota);
           
        }
       
    }
    public Ikaslea sortuIkaslea(String izena, String abizena, double nota){
        Ikaslea ik = new Ikaslea(izena,abizena,nota);
        return ik;
    }
}
