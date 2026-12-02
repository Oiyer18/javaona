package objektuak.objetu7_Taxi;

public class Taxi {
    private String probintzia, matrikula, udalherria;
    private int motorra;

public Taxi( String matrikula, String udalherria, int motorra){
    this.probintzia="Bizkaia";
    setUdalerria(udalherria);
    setMatrikula(matrikula);
    setMotormota(motorra);
}
public void setMatrikula(String matrikula){
    this.matrikula=matrikula;
}
public void setUdalerria(String udalherria){
    this.udalherria=udalherria;
}
public String getMatrikula(){
    return matrikula;
}
public String getUdalherria(){
    return udalherria;
}
public int getMotormota(){
    return motorra;
}
public void setProbintzia(String probintzia){
    this.probintzia=probintzia;
}
public void setMotormota(int motorra){
    this.motorra=motorra;
}
public String getProbintzia(){
    return probintzia;
}
}