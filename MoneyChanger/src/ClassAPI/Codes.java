package ClassAPI;

import com.google.gson.annotations.SerializedName;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Codes {
    @SerializedName("supported_codes")
    List<List<String>> supportedCodes;

    public Map<String,String> generarConjunto(){
        Map<String,String> conjuntoCodigo=new HashMap<>();
        for (List<String> e : supportedCodes ){

            conjuntoCodigo.put(e.getFirst(), e.getLast());
        }
        return conjuntoCodigo;
    }

    public void listaDeCodigos(){
        for (List<String> e : supportedCodes ){
            System.out.println("Cod: "+ e.getFirst() +" -> Country : "+e.getLast());

        }
    }
}
