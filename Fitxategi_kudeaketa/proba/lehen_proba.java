import java.io.*;
import java.util.Scanner;
public class lehen_proba {
    public static void main(String[]args){
    
    File proiektuak = new File("proiektua");
    File datuak = new File(proiektuak,"datuak");
    File fitxategia = new File(datuak,"oharrak.txt");

    proiektuak.mkdir();
    datuak.mkdir();
    try{
        fitxategia.createNewFile(); 
    }
   catch(IOException e){
    System.err.println("Ezdakit zer gertatu den");
   }
   int kont=0;
   try{
     Scanner sc = new Scanner(fitxategia);
   while (sc.hasNextLine()) {
    String data = sc.nextLine();
    if(data==""&&kont==0){
        System.out.println("Fitxategia hutsa dago");
    }
    System.out.println(data);
    kont ++;
   }
    sc.close();
}catch(FileNotFoundException e){
    System.err.println("Ez da fitxategia aurkitu");
}
   
}

}
