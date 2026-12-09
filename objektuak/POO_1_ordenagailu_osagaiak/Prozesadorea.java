package objektuak.POO_1_ordenagailu_osagaiak;

public class Prozesadorea {
    private String marka, modeloa;
    private int nukleoak;
    Prozesadorea(String marka, String modeloa, int nukleoak){
        setMarka(marka);
        setModeloa(modeloa);
        setNukleoak(nukleoak);
    }
    public void setMarka(String marka){
        this.marka=marka;
    }
    public void setModeloa(String modeloa){
        this.modeloa=modeloa;
    }
    public void setNukleoak(int nukleoak){
        this.nukleoak=nukleoak;
    }
    public String getMarka(){
        return marka;
    }
    public String getModeloa(){
        return modeloa;
    }
    public Integer getNukleoak(){
        return nukleoak;
    }
}
