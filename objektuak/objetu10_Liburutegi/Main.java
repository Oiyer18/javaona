package objektuak.objetu10_Liburutegi;

import java.util.ArrayList;

import javax.print.attribute.standard.OrientationRequested;

public class Main {
    public void main(String[]args){
        Idazlea id1=new Idazlea("Oier", "Euskalduna");
        Idazlea id2 = new Idazlea("Asier", "Usurbil");
        Liburua l1 = new Liburua("Pepitin",id1);
        Liburua l2 = new Liburua("Txanogorritxu", id2);
        Liburua l3 = new Liburua ("3 txerriak", id1);
        
        Liburutegia lib = new Liburutegia("Alejandria");
        System.out.println("Liburuaren datuak:");
        System.out.println("Izenburua: "+l1.izenburu);
        System.out.println("Idazlea: "+l1.getIdazle().getIzbez());
        System.out.println("Liburuaren idazlea aldatu eta datuak berriz erakutsi.");
        l1.setIdazle(id2);
        System.out.println("Liburuaren datuak:");
        System.out.println("Izenburua: "+l1.izenburu);
        System.out.println("Idazlea: "+l1.getIdazle().getIzbez());
        lib.gehituLiburua(l1);
        lib.gehituLiburua(l2);
        lib.gehituLiburua(l3);
        lib.erakutsiLiburuak();
        System.out.println("Txanogorritxu "+lib.liburuaBilatu("Txanogorritxu")+". posizioan dago");
        System.out.println(" Dune ordea "+lib.liburuaBilatu("Dune")+" posizioan dago");
    }
}
