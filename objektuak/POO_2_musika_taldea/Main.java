package objektuak.POO_2_musika_taldea;

public class Main {
    public void main(String[]args){
            Musikaria m1 = new Musikaria("Oier", "guitarra", 22);
            Musikaria m2 = new Musikaria("Maide", "Pianoa", 20);
            Musikaria m3 = new Musikaria("Andoni", "guitarra", 22);
            Musikaria m4 = new Musikaria("Hector", "saxofoia", 19);
            Musikataldea musk1 = new Musikataldea("Pogrom");
            musk1.musikariakGehitu(m1);
            musk1.musikariakGehitu(m2);
            musk1.musikariakGehitu(m3);
            musk1.musikariakGehitu(m4);
            musk1.musikariakErakutsi();
            musk1.instrumentuagatikBilatu("guitarra");
    }
}
