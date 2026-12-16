package Fitxategiak_idazten.Produktuak;
import java.io.*;
public class Main {
    public static void main(String[]args){
        String gauzak[] = {"Sagua", "Teklatua", "Monitorea","Entzungailuak","Webkamera"};
        try{
            FileWriter fw = new FileWriter("Fitxategiak_idazten/Produktuak/Produktuak.txt");
            BufferedWriter bw = new BufferedWriter(fw);
            for(int i=0;i<gauzak.length;i++){
                bw.newLine();
                bw.write(gauzak[i]);
            }
            bw.close();
        }catch(IOException e){
            System.out.println("Errorea");
        }
    }
}
