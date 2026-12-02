package objektuak.objetu6;

public class Erreserba {
    String bezeroizena;
    int logelazenb,egunkop,egunprez;

    public Erreserba(String bezeroizena){
        this.bezeroizena=bezeroizena;
    }
    public Erreserba(String bezeroizena, int logelazenb){
        this.bezeroizena=bezeroizena;
        this.logelazenb=logelazenb;
    }
    public Erreserba(String izena, int zenbakia, int egunak, int prezioa){
        this.bezeroizena=izena;
        this.logelazenb=zenbakia;
        this.egunkop=egunak;
        this.egunprez=prezioa;
    }

    public void prezioaKalkulatu(){
        System.out.println("Geldialdiaren prezio guztia: "+egunkop*egunprez);
    }
    public void egunAldatu(int kopuruberri){
        egunkop=kopuruberri;
    }
    public void informazioaErakutsi(){
        System.out.println("Izena: "+bezeroizena);
        System.out.println("Logela zenbakia: "+logelazenb);
        System.out.println("Egun kopurua: "+egunkop);
        prezioaKalkulatu();
    }
}
