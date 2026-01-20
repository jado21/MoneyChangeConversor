package ClassAPI;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class Codes {
    @SerializedName("supported_codes")
    List<List<String>> supportedCodes;


    public void listaDeCodigos(){
        for (List<String> e : supportedCodes ){
            System.out.println("Cod: "+ e.getFirst() +" -> Country : "+e.getLast());
        }
    }
}
