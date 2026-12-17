
import com.google.gson.*;
public class Main {
    public static void main(String[] args){
        Ikaslea ik1 = new Ikaslea("Oier", "Bocos", 10);
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        String json = gson.toJson(ik1);
        System.out.println(json);
    }
}
