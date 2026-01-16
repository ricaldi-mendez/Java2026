package bucles;

import java.util.Scanner;

public class Bucle {
    public static void main (String [] args ) {

        //la clase Scanner nos permite leer datos desde la consola
        /* 
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese su edad : ");
        int edad = scanner.nextInt();
        scanner.close();
        */


        //ejercicio 

        /* 
        int totalVentas=0;
        int ventasDelDia=0;
        Scanner scannerVentas = new Scanner(System.in);

        Scanner scannerOption = new Scanner(System.in);
        int option;
  
        do {
            System.out.println("Presione 1 para registrar una venta ");
            System.out.println("Presione 0 para salir ");
            option = scannerOption.nextInt();
            switch (option) {
                case 1:
                    System.out.println("Ingrese una venta: ");
                    int saleValue = scannerVentas.nextInt();
                    totalVentas += saleValue;
                    ventasDelDia++;
                    break;
                case 0:
                    System.out.println("hasta pronto ");
                    break;
                default:
                    System.out.println("opcion no valida ");
                    break;
            }


        }while(option != 0);
   
        System.out.println("El total de ventas del dia es : " + totalVentas);
        System.out.println("El numero de ventas del dia es : " + ventasDelDia);

        */


        int option = 3;
        boolean result = option == 1;

        System.out.println("Result " + result);
    }
    


}
