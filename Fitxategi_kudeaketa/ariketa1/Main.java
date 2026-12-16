package Fitxategi_kudeaketa.ariketa1;
import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;
public class Main {
    public void main(String[]args){
        File produktuak = new File("Fitxategi_kudeaketa/ariketa1/produktuak.csv");
        
        ArrayList<Produktua> prod = new ArrayList<>();
        try{
            FileWriter fw = new FileWriter("Fitxategi_kudeaketa/ariketa1/eskaria.txt");
            BufferedWriter bw = new BufferedWriter(fw);
            Scanner sf = new Scanner(produktuak);
            sf.nextLine();
            sf.nextLine();
            while (sf.hasNext()) {
                String lerroa = sf.nextLine();
                String [] datuak = lerroa.split(",");
                String izena = datuak[0];
                Double prezioa = Double.parseDouble(datuak[1]);
                Integer stock = Integer.parseInt(datuak[2]);
                Produktua p = new Produktua(izena, prezioa, stock);
                prod.add(p);
            }
            for (int i=0;i<prod.size();i++){
                prod.get(i).toString();
                if(prod.get(i).getStock()<10){
                    bw.write(prod.get(i).getIzena());
                    bw.newLine();
                }
            }
            bw.close();
            sf.close();
        }catch(FileNotFoundException e){
            System.err.println("Fitxategia ez da aurkitu");
        }catch(IOException e){
            System.out.println("Errorea");
        }

    }
}
