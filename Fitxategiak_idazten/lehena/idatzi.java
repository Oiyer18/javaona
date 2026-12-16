package Fitxategiak_idazten.lehena;
import java.io.*;
import java.util.*;
public class idatzi {
    public void main(String[]args){
         Scanner sc = new Scanner(System.in);
        try{
            FileWriter fw = new FileWriter("Fitxategiak_idazten/egunerokoa.txt",true);
            BufferedWriter bw = new BufferedWriter(fw);
            System.out.println("Sartu lerroa");
            String lerroa = sc.nextLine();
            bw.write(lerroa);
            bw.newLine();
            System.out.println("Sartu lerroa");
            lerroa = sc.nextLine();
            bw.write(lerroa);

            bw.close();
        }catch(IOException e){
            System.out.println("Errorea");
        }
        sc.close();
    }
    
}
