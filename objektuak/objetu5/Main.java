package objektuak.objetu5;
import java.util.Scanner;
public class Main {
    public void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int abiadura= 1;
        Autoa a1 = new Autoa();

        System.out.println("Hasierako abiadura: 0Km/h");
        while (abiadura!=0) {
            System.out.println("Saru egin nahi duzun abiadura aldaketa (0 amaitzeko): ");
            abiadura=sc.nextInt();
            if(abiadura>0){
                a1.azeleratu(abiadura);
                abiadura=a1.abiaduraErakutsi();
            }else if(abiadura<0){
                if(a1.abiadura + abiadura<0){
                    System.out.println("Ezin duzu hainbeste murriztu zure abiadura");
                    abiadura=a1.abiaduraErakutsi();
                }else{
                    a1.dezeleratu(-abiadura);
                    abiadura=a1.abiaduraErakutsi();
                }
            }
        }
        sc.close();
    }
}
