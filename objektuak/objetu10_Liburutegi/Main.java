package objektuak.objetu10_Liburutegi;

import javax.print.attribute.standard.OrientationRequested;

public class Main {
    public void main(String[]args){
        Idazlea id1=new Idazlea("Oier", "Euskalduna");
        Idazlea id2 = new Idazlea("Asier", "Usurbil");
        Liburua l1 = new Liburua("Pepitin",id1);
        System.out.println("Liburuaren datuak:");
        System.out.println("Izenburua: "+l1.izenburu);
        System.out.println("Idazlea: "+l1.getIdazle().getIzbez());
        System.out.println("Liburuaren idazlea aldatu eta datuak berriz erakutsi.");
        l1.setIdazle(id2);
        System.out.println("Liburuaren datuak:");
        System.out.println("Izenburua: "+l1.izenburu);
        System.out.println("Idazlea: "+l1.getIdazle().getIzbez());
    }
}
