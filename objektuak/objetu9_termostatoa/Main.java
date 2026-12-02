package objektuak.objetu9_termostatoa;
import java.util.Scanner;
public class Main {
    public void main(String[]args){
        double tempMax, tempMin, tenperatura;
        Scanner sc= new Scanner(System.in);
        System.out.println("Sartu tenperatura maximoa:");
        tempMax=sc.nextDouble();
        System.out.println("Sartu tenperatura minimoa:");
        tempMin=sc.nextDouble();
        Termostatoa t1 = new Termostatoa(tempMax, tempMin);
        t1.piztu();
        while (t1.getPiztuta()==true) {
            System.out.println("Zure tenperatura: "+t1.getTenperatura());
            System.out.println("Zenbat gradu igo nahi duzu tenperatura?");
            t1.igoTenperatura(tempMax,sc.nextDouble());
            System.out.println("Zure tenperatura: "+t1.getTenperatura());
            System.out.println("Zenbat gradu jeitsi nahi duzu tenperatura?");
            t1.jeitsiTenperatura(tempMin, sc.nextDouble());
            System.out.println("Zure tenperatura: "+t1.getTenperatura());
            t1.itzali();
        }
        sc.close();
    }
}
