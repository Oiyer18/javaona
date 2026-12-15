package Fitxategi_kudeaketa.ariketa2;
import java.io.*;
import java.util.*;
public class Main {
    public void main(String[]args){
        File fitx = new File("Fitxategi_kudeaketa/ariketa2/ikaslea.csv");
        ArrayList<Ikaslea> ikas = new ArrayList<>();
        try{
            Scanner sf = new Scanner(fitx);
            while(sf.hasNext()){
                String lerroa = sf.nextLine();
                String datuak[] = lerroa.split(",");
                String izena = datuak[0];
                String abizena = datuak[1];
                Integer adina = Integer.parseInt(datuak[2]);
                Double nota = Double.parseDouble(datuak[3]);

            }
        }catch(FileNotFoundException e){
            System.out.println("Fitxategia ez da aurkitu");
        }
        

    }
}
