package Fitxategiak_idazten.Dendaprod;
import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public void main(String[]args){
        ArrayList<Produktua> prod = new ArrayList<>();

        Produktua p1 = new Produktua("Sagua", 20, 4);
        Produktua p2 = new Produktua("Teklatua", 10, 20);
        Produktua p3 = new Produktua("Pantaila", 30.4, 90);
        Produktua p4 = new Produktua("Ordenagailua", 200, 2);
        Produktua p5 = new Produktua("Minecraft", 30.2, 100);
        prod.add(p5);
        prod.add(p4);
        prod.add(p3);
        prod.add(p2);
        prod.add(p1);
        try{
            FileWriter fw = new FileWriter("Fitxategiak_idazten/Dendaprod/dendako_produktoak.csv");
            BufferedWriter bw = new BufferedWriter(fw);
            bw.write("izena,prezioa,stock-a");
            for(int i =0;i<prod.size();i++){
                bw.newLine();
                bw.write(prod.get(i).getIzena()+","+prod.get(i).getPrezioa()+","+prod.get(i).getStock());
            }
            bw.close();
        }catch(IOException e){
            System.out.println("Errorea");
        }
    }
}
