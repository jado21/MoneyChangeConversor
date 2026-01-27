import Artifact.Menu;
import Client.Controller;

import java.util.InputMismatchException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Controller controlador=new Controller();
        Scanner cin = new Scanner(System.in);
        int opcion;
        do {

            Menu.menuPrincipal();
            try{
                opcion=cin.nextInt();
            }catch (InputMismatchException e){
                System.err.println("Error: The value inserted it's not a number");
                cin.nextInt();
                opcion=-1;
            }

            switch (opcion){
                case 1:
                    System.out.println("You choose option "+opcion);
                    Menu.subMenuConvertir();
                    break;
                case 2:
                    System.out.println("You choose option "+opcion);
                    Menu.subMenuConsulta();
                    break;
                case 3:
                    System.out.println("You choose option "+opcion);
                    System.out.println("Thanks for your time, until next time");
                    break;
                default:
                    System.out.println("We don't have that option yet");
                    break;
            }


        }while(opcion!=3);

    }
}