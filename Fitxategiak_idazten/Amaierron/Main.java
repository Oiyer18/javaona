package Fitxategiak_idazten.Amaierron;

import java.util.ArrayList;
import java.io.*;
import java.util.*;
public class Main {
    public void main(String[]args){
        ArrayList<Produktua> produktuak = new ArrayList<>();
        try{
            Scanner sc = new Scanner(System.in);
            File fitxategi = new File("Fitxategiak_idazten/Amaierron/izenak.txt");
            Scanner sf = new Scanner(fitxategi);
            FileWriter fw = new FileWriter("Fitxategiak_idazten/Amaierron/produktuak.csv");
            BufferedWriter bw = new BufferedWriter(fw);
            bw.write("izena,prezioa,stock-a");
            while (sf.hasNext()) {
                String lerroa = sf.nextLine();
                System.out.println(lerroa+" Produktuaren prezioa sartu mesedez");
                String prezioa = sc.nextLine();
                System.out.println(lerroa+" Produktuaren stock-a sartu mesedez");
                String stock = sc.nextLine();
                Produktua p = new Produktua(lerroa, Double.parseDouble(prezioa), Integer.parseInt(stock));
                produktuak.add(p);
                bw.newLine();
                bw.write(produktuak.getLast().getIzena()+","+produktuak.getLast().getPrezioa()+","+produktuak.getLast().getStock());
            }
            sc.close();
            sf.close();
            bw.close();
        }catch(IOException e){
            System.out.println("Errorea");
        }
    }
}
