package objektuak.objetu8_Pertsonak;
import java.util.Scanner;

public class Main {
    public void main(String[]args){
        String izena, abizena, nortasunAgiria;
        int adina;
    
        boolean ezkondua =false;
     
        Scanner sc = new Scanner(System.in);
        System.out.println("Lehen pertsonaren izena?: ");
        izena=sc.nextLine();
        System.out.println("Lehen pertsonaren abizena?:");
        abizena=sc.nextLine();
        System.out.println("Lehen pertsonaren adina?: ");
        adina=sc.nextInt();
        sc.nextLine();
        System.out.println("Lehen pertsonaren nortasun agiria?: ");
        nortasunAgiria=sc.nextLine();
        System.out.println("Lehen pertsona ezkondua dago(B/E)?");
        if(sc.next().charAt(0)=='B'){
            ezkondua=true;
        }else{
            ezkondua=false;
        }
        Pertsona p1 = new Pertsona(izena,abizena,nortasunAgiria,ezkondua,adina);
        System.out.println("Bigarren pertsonaren izena?: ");
        izena=sc.nextLine();
        sc.nextLine();
        System.out.println("Bigarren pertsonaren abizena?:");
        abizena=sc.nextLine();
        System.out.println("Bigarren pertsonaren adina?: ");
        adina=sc.nextInt();
        System.out.println("Bigarrentsonaren nortasun agiria?: ");
        nortasunAgiria=sc.nextLine();
        sc.nextLine();
        System.out.println("Bigarren pertsona ezkondua dago(B/E)?");
        if(sc.next().charAt(0)=='B'){
            ezkondua=true;
        }else{
            ezkondua=false;
        }
        Pertsona p2 = new Pertsona(izena,abizena,nortasunAgiria,ezkondua,adina);
        System.out.println("Lehenengo pertsona: ");
        p1.datuakErakutsi();
        System.out.println("Bigarren pertsona: ");
        p2.datuakErakutsi();
        if (p1.getAdina()>p2.getAdina()){
            System.out.println("Zaharrena "+p1.getIzena()+" "+p1.getAbizena()+" da.");
        }else{
            System.out.println("Zaharrena "+p2.getIzena()+" "+p2.getAbizena()+" da.");
        }
        sc.close();
    }
}
