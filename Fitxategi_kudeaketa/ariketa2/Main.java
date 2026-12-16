package Fitxategi_kudeaketa.ariketa2;
import java.io.*;
import java.util.*;
public class Main {
    public void main(String[]args){
        File fitx = new File("Fitxategi_kudeaketa/ariketa2/ikasleak.csv");
        ArrayList<Ikaslea> ikas = new ArrayList<>();
        try{
            FileWriter fw = new FileWriter("Fitxategi_kudeaketa/ariketa2/emaitzak.txt");
            BufferedWriter bw = new BufferedWriter(fw);
            Scanner sf = new Scanner(fitx);
            double susp=0, gain=0;
            while(sf.hasNext()){
                String lerroa = sf.nextLine();
                String datuak[] = lerroa.split(",");
                String izena = datuak[0];
                String abizena = datuak[1];
                Integer adina = Integer.parseInt(datuak[2]);
                Double nota = Double.parseDouble(datuak[3]);
                Ikaslea ik = new Ikaslea(izena,abizena,adina,nota);
                ikas.add(ik);
                System.out.println(ikas.getLast().toString());
                if(ikas.getLast().getNota()<5){
                    bw.write(ikas.getLast().getIzena()+" "+ikas.getLast().getAbizena()+" - Suspenso");
                    bw.newLine();
                    susp++;
                }else{
                    bw.write(ikas.getLast().getIzena()+" "+ikas.getLast().getAbizena()+" - Gainditua");
                    bw.newLine();
                    gain++;
                }
                
            }
            bw.write("Ikasle kopurua: "+ (susp+gain));
            bw.newLine();
            bw.write("Gainditu duten kopurua "+gain);
            bw.newLine();
            bw.write(("Batazbesteko nota: "));
            double batazbest=0;
            for(int i=0;i<ikas.size();i++){
                batazbest=batazbest+ikas.get(i).getNota();
            }
            bw.write(String.valueOf(batazbest/(gain+susp)));
            bw.close();
            sf.close();
        }catch(FileNotFoundException e){
            System.out.println("Fitxategia ez da aurkitu");
        }catch(IOException e){
            System.out.println("Errorea");
        }
        

    }
}
