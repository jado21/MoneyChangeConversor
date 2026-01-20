package Artifact;

public class Menu {

    public static void menuPrincipal(){
        System.out.println("""
                Hello, Welcome to this little software.
                What would you be able to do ?
                The next things:
                
                1) Convert your money to
                2) Consult the exchange rates from your original money
                3) Exit
                
                Introduce any number to help you: """);
    }

    public static void solicitudMonedaOrigen(){
        System.out.println("""
                Please, introduce your the coin of your country:
                """);
    }
    void solicitudCantidadDinero(){
        System.out.println("""
                Plese, introduce the amount of money of your query:
                """);
    }

}
