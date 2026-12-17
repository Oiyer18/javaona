
import java.io.*;
import java.util.ArrayList;
import com.google.*;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
public class Babeslekua {
    private ArrayList<Animalia> Animaliak;
    
    Babeslekua(){
        this.Animaliak=new ArrayList<>();
    }
    public void gehituAnimalia(Animalia a){
        Animaliak.add(a);
    }
    public void animaliakErakutsi(){
        for(int i=0;i<Animaliak.size();i++){
            System.out.println(Animaliak.get(i).toString());
        }
    }
    public Animalia animaliaBilatu(String izena){
        for(int i=0;i<Animaliak.size();i++){
            if(Animaliak.get(i).getIzena().equals(izena)){
                System.out.println(Animaliak.get(i).toString());
                return Animaliak.get(i);
            }
        }
        return null;
    }
    public void adoptatuAnimalia(String izena){
        Animalia anim=animaliaBilatu(izena);
        if(anim==null){
            System.out.println("Ez da animalia aurkitu");
        }else if(anim.getAdoptatu()=="Ez"){
            anim.setAdoptatu(true);
        }else if(anim.getAdoptatu()=="Bai"){
            System.out.println("Ezin duzu adoptatua dagoen animali bat berriz adoptatu");
        }
    }
    public void adoptatuGabekoakErakutsi(){
        System.out.println("Adoptatu gabeko animaliak");
        for(int i=0; i<Animaliak.size();i++){
            if(Animaliak.get(i).getAdoptatu()=="Ez"){
                System.out.println(Animaliak.get(i).toString());
            }
        }
    }
    public void espeziekoAnimaliakErakutsi(int esp){
        System.out.println("Espezie horren animaliak:");
        for(int i=0; i<Animaliak.size();i++){
            if(Animaliak.get(i).getEspeziea()==esp){
                System.out.println(Animaliak.get(i).toString());
            }
        }
    }
    public void esportatuJson(){
        File json = new File("src/fitxategiak/animaliak_json");
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        try{
            FileWriter fw = new FileWriter(json);
            BufferedWriter bw = new BufferedWriter(fw);
            gson.toJson(Animaliak,bw);
            bw.close();
        }catch(IOException e){
            System.out.println("Errore bat egon da");
        }
    }
}
