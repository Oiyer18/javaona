package objektuak.objetu6;

public class Main {
    public void main(String[]args){
        Erreserba r1= new Erreserba("Oier");
        Erreserba r2= new Erreserba("Andoni",221);
        Erreserba r3= new Erreserba("Asier", 344, 4,20);

        r1.prezioaKalkulatu();
        r2.prezioaKalkulatu();
        r3.prezioaKalkulatu();

        r3.egunAldatu(6);
        r1.egunAldatu(2);

        r1.informazioaErakutsi();
        r2.informazioaErakutsi();
        r3.informazioaErakutsi();
    }
}
