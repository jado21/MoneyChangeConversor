package Client;

import ClassAPI.Codes;
import ClassAPI.Converter;
import ClassAPI.ExchangeRate;
import com.google.gson.Gson;

import javax.imageio.IIOException;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Map;

public class Controller {

    Gson gson = new Gson();
    final protected String APIKEY = "780abb20b30c65288eea21dd";
    Codes data = new Codes();
    ExchangeRate cambios = new ExchangeRate();
    Converter conversor = new Converter();

    public void convertirMoneda(String base, String destino,Double cantidad){
        HttpClient client = HttpClient.newHttpClient();

        HttpRequest solicitud = HttpRequest.newBuilder()
                .uri(URI.create("https://v6.exchangerate-api.com/v6/"+APIKEY+"/pair/"+base+"/"+destino+"/"+cantidad))
                .GET()
                .build();

        HttpResponse<String> response;

        try {
            response = client.send(
                    solicitud,
                    HttpResponse.BodyHandlers.ofString()
            );
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }

        conversor=gson.fromJson(response.body(),Converter.class);
        System.out.println("The amount is -> "+ cantidad +" x "+conversor.getConversionRate());
        System.out.println("Conversion Rate : "+conversor.getConversionRate());
        System.out.println("Converison Result : "+conversor.getResultado());
    }

    public void monedasSoportadas(){
        HttpClient client = HttpClient.newHttpClient();

        HttpRequest solicitud = HttpRequest.newBuilder()
                .uri(URI.create("https://v6.exchangerate-api.com/v6/"+APIKEY+"/codes"))
                .GET()
                .build();
        HttpResponse<String> response;
        try {
            response = client.send(
                    solicitud,
                    HttpResponse.BodyHandlers.ofString()
            );
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }

        data=gson.fromJson(response.body(),Codes.class);
        data.listaDeCodigos();

    }

    public Map<String,String> generarDiccionaio(){
        HttpClient client = HttpClient.newHttpClient();

        HttpRequest solicitud = HttpRequest.newBuilder()
                .uri(URI.create("https://v6.exchangerate-api.com/v6/"+APIKEY+"/codes"))
                .GET()
                .build();
        HttpResponse<String> response;
        try {
            response = client.send(
                    solicitud,
                    HttpResponse.BodyHandlers.ofString()
            );
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }

        data=gson.fromJson(response.body(),Codes.class);

        return data.generarConjunto();
    }

    public void exchangeRates(String countryCode){
        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://v6.exchangerate-api.com/v6/"+APIKEY+"/latest/"+countryCode))
                .build();

        HttpResponse<String> response;
        try {
            response = client.send(
                    request,
                    HttpResponse.BodyHandlers.ofString()
            );
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }

        cambios=gson.fromJson(response.body(),ExchangeRate.class);
        cambios.mostrarDatos();
    }
}
