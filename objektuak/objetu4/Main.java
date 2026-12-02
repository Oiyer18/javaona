package objektuak.objetu4;

public class Main {
    public void main(String[]args){
        Ikaslea ik1= new Ikaslea("Oier","Bocos",22,1);
        Ikaslea ik2= new Ikaslea("Andoni","Susin", 16, 1);
        Ikaslea ik3 = new Ikaslea("Manex", "Etxeberria", 30, 5);

        ik1.informazioaErakutsi();
        ik2.informazioaErakutsi();
        ik3.informazioaErakutsi();

        ik1.adinekoaDa();
        ik2.adinekoaDa();
        ik3.adinekoaDa();
    }
}
