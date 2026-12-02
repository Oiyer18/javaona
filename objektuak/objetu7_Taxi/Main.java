package objektuak.objetu7_Taxi;

public class Main {
    public void main(String[]args){

        Taxi t1 = new Taxi("1234A", "Lasarte", 1);

        System.out.println("Taxiaren udalherria: "+t1.getUdalherria());
        System.out.println("Taxiaren probintzia: "+t1.getProbintzia());
        System.out.println("Taxiaren motor mota: "+t1.getMotormota());
        System.out.println("Taxiaren matrikula: "+t1.getMatrikula());
    }
}
