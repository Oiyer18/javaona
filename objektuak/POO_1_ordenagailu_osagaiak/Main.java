package objektuak.POO_1_ordenagailu_osagaiak;

public class Main {
    public void main(String[]args){
        Prozesadorea p1 = new Prozesadorea("Intel", "medio", 3);
        Prozesadorea p2 = new Prozesadorea("Ryzen", "top", 20);
        Prozesadorea p3 = new Prozesadorea("Intel", "tope", 10);
        Ordenagailua o1 = new Ordenagailua("Huawei", "pixel", p1);
        Ordenagailua o2 = new Ordenagailua("Apple", "pro", p2);
        System.out.println("1. ordenagailua:");
        o1.informazioaErakutsi();
        System.out.println("2.ordenagailua:");
        o2.informazioaErakutsi();
        o2.aldatuProzesadorea(p3);
        o2.informazioaErakutsi();
    }
}
