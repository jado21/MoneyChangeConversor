package ClassAPI;

import Client.Controller;
import com.google.gson.annotations.SerializedName;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ExchangeRate {
    @SerializedName("conversion_rates")
    Map<String,Float> changes = new HashMap<>();

    public void mostrarDatos(){
        Map<String,String> paises= new Controller().generarDiccionaio();

        List<String> listaCodigos = changes.keySet().stream().toList();
        System.out.println("Your coin : "+listaCodigos.getFirst()+" / "+paises.get(listaCodigos.getFirst()));
        System.out.println( "Value --> " + changes.get(listaCodigos.getFirst()));
        for (String e : listaCodigos){
            System.out.println(paises.get(e)+" = "+changes.get(e));
        }


    }
}
