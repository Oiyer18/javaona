package Fitxategi_kudeaketa.ariketa2;

public class Ikaslea {
    private String izena, abizena;
    private int adina;
    private double nota;

    public Ikaslea(String izena, String abizena, int adina, double nota) {
        setAbizena(abizena);
        setAdina(adina);
        setIzena(abizena);
        setNota(nota);
    }

    public void setIzena(String izena) {
        this.izena = izena;
    }

    public String getIzena() {
        return izena;
    }

    public void setAbizena(String abiz) {
        this.abizena = abiz;
    }

    public String getAbizena() {
        return abizena;
    }

    public void setAdina(int adina) {
        this.adina = adina;
    }

    public int getAdina() {
        return adina;
    }

    public void setNota(double not) {
        this.nota = not;
    }

    public double getNota() {
        return nota;
    }

    @Override
    public String toString() {
        System.out.println(
                "Izena: " + getIzena() + " Abizena: " + getAbizena() + " Adina: " + getAdina() + " Nota: " + getNota());
        return "Izena: " + getIzena() + " Abizena: " + getAbizena() + " Adina: " + getAdina() + " Nota: " + getNota();
    }
}
