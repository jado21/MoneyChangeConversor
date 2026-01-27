package ClassAPI;

import com.google.gson.annotations.SerializedName;

public class Converter {
    @SerializedName("conversion_rate")
    double conversionRate;

    @SerializedName("conversion_result")
    double resultado;

    public double getConversionRate() {
        return conversionRate;
    }

    public double getResultado() {
        return resultado;
    }
}
