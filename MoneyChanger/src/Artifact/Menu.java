package Artifact;

import Client.Controller;

import java.util.Scanner;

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
                Please, introduce the coin code of your country:
                """);
    }
    public static void solicitudCantidadDinero(){
        System.out.println("""
                Plese, introduce the amount of money of your query:
                """);
    }

    public static void subMenuConvertir(){
        Scanner cin = new Scanner(System.in);
        Controller controlador = new Controller();
        int valor;
        double cantidad;

        do {
            System.out.println("""
                    Let's change your money:
                    
                    1) Peru -> USA
                    2) USA -> Peru
                    3) USA -> Argentina
                    4) USA -> Colombia
                    5) USA -> Brazil
                    
                    99) EXIT
                    
                    Choose, from where to where :
                    """);


            try {
                valor= cin.nextInt();
            }catch (ArithmeticException e){
                System.err.println("Error: The value inserted it's not a number");
                cin.nextInt();
                valor=-1;
            }

            switch (valor){
                case 1:
                    System.out.println("Lets Start");
                    solicitudCantidadDinero();
                    cantidad= cin.nextDouble();
                    controlador.convertirMoneda("pen","usd",cantidad);
                    break;
                case 2:
                    System.out.println("Lets Start");
                    solicitudCantidadDinero();
                    cantidad= cin.nextDouble();
                    controlador.convertirMoneda("usd","pen",cantidad);
                    break;
                case 3:
                    System.out.println("Lets Start");
                    solicitudCantidadDinero();
                    cantidad= cin.nextDouble();
                    controlador.convertirMoneda("usd","ars",cantidad);
                    break;
                case 4:
                    System.out.println("Lets Start");
                    solicitudCantidadDinero();
                    cantidad= cin.nextDouble();
                    controlador.convertirMoneda("usd","COP",cantidad);
                    break;
                case 5:
                    System.out.println("Lets Start");
                    solicitudCantidadDinero();
                    cantidad= cin.nextDouble();
                    controlador.convertirMoneda("usd","BRL",cantidad);
                    break;
                case 99:
                    break;
                default:
                    System.out.println("We dont have that option");
                    break;
            }


        }while(valor!=99);


    }

    public static void subMenuConsulta(){
        Scanner cin = new Scanner(System.in);
        int valor;
        Controller contralador=new Controller();
        do {

            System.out.println("""
                Choose your coin code :
                
                1)Colombia (COP)
                2)Chile (CLP)
                3)Bolivia (BOB)
                4)Peru (PEN)
                5)Argentina (ARS)
                6)Mostrar todos los codigos
                
                99) Regresar""");
            solicitudMonedaOrigen();
            try {
                valor= cin.nextInt();
            }catch (ArithmeticException e){
                System.err.println("Error: The value inserted it's not a number");
                cin.nextInt();
                valor=-1;
            }

            switch (valor){
                case 1:
                    contralador.exchangeRates("COP");
                    break;
                case 2:
                    contralador.exchangeRates("CLP");
                    break;
                case 3:
                    contralador.exchangeRates("BOB");
                    break;
                case 4:
                    contralador.exchangeRates("PEN");
                    break;
                case 5:
                    contralador.exchangeRates("ARS");
                    break;
                case 6:
                    contralador.monedasSoportadas();
                    solicitudMonedaOrigen();
                    Scanner temp= new Scanner(System.in);
                    String pais=temp.nextLine();
                    contralador.exchangeRates(pais);
                    break;
                case 99:
                    break;
                default:
                    System.out.println("We dont have that option");
                    break;
            }


        }while (valor!=99);


    }


}
