
import java.util.Scanner;
import java.io.*;
import com.google.gson.*;

public class Main {
    public void main(String[] args) {
        int aukerahandi = 10, aukera;
        Scanner sc = new Scanner(System.in);
        Babeslekua bab = new Babeslekua();
        try {

            File animaliak = new File("src/fitxategiak/animaliak.csv");
            Scanner sf = new Scanner(animaliak);
            sf.nextLine();
            while (sf.hasNext()) {
                String lerroa = sf.nextLine();
                String[] datuak = lerroa.split(",");
                Animalia a = new Animalia(datuak[0], Integer.parseInt(datuak[1]), Boolean.parseBoolean(datuak[2]));
                bab.gehituAnimalia(a);
            }
            bab.esportatuJson();
            sf.close();
            
        } catch (IOException e) {
            System.out.println("Errorea, fitxategia ezin izan da ireki");
        }

        while (aukerahandi != 0) {
            menua();
            System.out.println("Erabaki ezer egin nahi duzun (0-6)");
            aukera = Integer.parseInt(sc.nextLine());
            while (aukera < 0 || aukera > 6) {
                System.out.println("Sartu baliozko aukera bat mesedez");
                menua();
                aukera = Integer.parseInt(sc.nextLine());
            }
            switch (aukera) {
                case 1:
                    System.out.println("Sartu animaliaren izena: ");
                    String izenas = "";
                    izenas = sc.nextLine();

                    System.out.println("Sartu animaliaren ezpeziea (0-4)");
                    int espeziea = Integer.parseInt(sc.nextLine());
                    Animalia a1 = new Animalia(izenas, espeziea, false);
                    bab.gehituAnimalia(a1);
                    System.out.println("Zure animalia babeslekura gehitu da.");
                    bab.esportatuJson();
                    break;

                case 2:
                    bab.animaliakErakutsi();
                    break;
                case 3:
                    System.out.println("Sartu bilatu nahi duzun animaliaren izena: ");
                    String izen = sc.nextLine();
                    if (bab.animaliaBilatu(izen) != null) {
                        System.out.println("Animalia aurkitu da");
                        bab.animaliaBilatu(izen);
                    } else {
                        System.out.println("Ez da animalia aurkitu");
                    }
                    break;
                case 4:
                    System.out.println("Sartu adoptatu nahi duzun animaliaren izena: ");
                    String izena2 = sc.nextLine();
                    bab.adoptatuAnimalia(izena2);
                    bab.esportatuJson();
                    break;
                case 5:
                    bab.adoptatuGabekoakErakutsi();
                    break;
                case 6:
                    System.out.println("Sartu espeziea (0-4) zenbakia");
                    int espezie = Integer.parseInt(sc.nextLine());
                    bab.espeziekoAnimaliakErakutsi(espezie);
                    break;
                case 0:
                    aukerahandi = 0;
                    System.out.println("Eskerrikasko erabiltzeagatik");
                    bab.esportatuJson();
                    break;
            }
        }
        sc.close();
    }

    public static void menua() {
        System.out.println(
                " 1.Animalia berria gehitu \n 2.Animalia guztiak erakutsi \n 3.Animalia bat bilatu \n 4.Animalia bat adoptatu \n 5.Adoptatu gabeko animaliak erakutsi \n 6.Espezie baten animaliak erakutsi \n 0.Irten");
    }
}
