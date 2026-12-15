package zzEntregarriak.Animalitxoak;

import java.util.Scanner;

public class Main {
    public void main(String[] args) {
        int aukerahandi = 10, aukera;
        Scanner sc = new Scanner(System.in);
        Babeslekua bab = new Babeslekua();
        Animalia luna = new Animalia("luna", 1, false);
        Animalia rocky = new Animalia("rocky", 0, true);
        Animalia toby = new Animalia("toby", 0, true);
        Animalia kiko = new Animalia("kiko", 2, false);
        Animalia lagun = new Animalia("lagun", 4, false);
        Animalia azkar = new Animalia("azkar", 3, true);
        bab.gehituAnimalia(luna);
        bab.gehituAnimalia(rocky);
        bab.gehituAnimalia(toby);
        bab.gehituAnimalia(kiko);
        bab.gehituAnimalia(lagun);
        bab.gehituAnimalia(azkar);
        while (aukerahandi!=0) {
            menua();
            System.out.println("Erabaki ezer egin nahi duzun (1-6)");
            aukera=sc.nextInt();
            switch (aukera) {
                case 1:
                    System.out.println("Sartu animaliaren izena: ");
                    String izenas = "";
                    sc.nextLine();
                    izenas=sc.nextLine();
                    
                    System.out.println("Sartu animaliaren ezpeziea (0-4)");
                    int espeziea = sc.nextInt();
                    Animalia a1 = new Animalia(izenas, espeziea, false);
                    bab.gehituAnimalia(a1);
                    System.out.println("Zure animalia babeslekura gehitu da.");
                    break;
            
                case 2:
                    bab.animaliakErakutsi();
                    break;
                case 3:
                    System.out.println("Sartu bilatu nahi duzun animaliaren izena: ");
                    String izen=sc.nextLine();
                    sc.next();
                    if(bab.animaliaBilatu(izen)!=null){
                        System.out.println("Animalia aurkitu da");
                        bab.animaliaBilatu(izen);
                    }else{
                        System.out.println("Ez da animalia aurkitu");
                    }
                    break;
                case 4:
                    System.out.println("Sartu adoptatu nahi duzun animaliaren izena: ");
                    String izena2=sc.nextLine();
                    sc.nextLine();
                    bab.adoptatuAnimalia(izena2);
                break;
                case 5:
                    bab.adoptatuGabekoakErakutsi();
                break;
                case 6:
                    System.out.println("Sartu espeziea (0-4) zenbakia");
                    int espezie = sc.nextInt    ();
                    bab.espeziekoAnimaliakErakutsi(espezie);
                break;
                case 0:
                    aukerahandi=0;
                    System.out.println("Eskerrikasko erabiltzeagatik");
                break;
            }
        }
        sc.close();
    }

    public static void menua() {
        System.out.println(
                "1. Animalia berria gehitu \n 2.Animalia guztiak erakutsi \n 3.Animalia bat bilatu \n 4.Animalia bat adoptatu \n 5.Adoptatu gabeko animaliak erakutsi \n 6.Espezie baten animaliak erakutsi");
    }
}
