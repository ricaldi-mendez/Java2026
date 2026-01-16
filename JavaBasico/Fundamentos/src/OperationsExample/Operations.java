package OperationsExample;

import java.util.Scanner;

public class Operations {

    public static void main(String[] args) {

        int firstNumber; 
        int secondNumber;
        Scanner scanner = new Scanner(System.in);

        firstNumber = setNumber(scanner, "Ingrese el primer numero: ");
        secondNumber = setNumber(scanner, "Ingrese el segundo numero: ");

        System.out.println("El resultado de la suma es: " + (firstNumber + secondNumber));

        compare(firstNumber, secondNumber);
    }
 
    public static int setNumber(Scanner scanner , String message) {
        System.out.print(message);
        int number = scanner.nextInt();
        return number;
    }

    public static void compare(int first, int second ) {
        if(first > second) {
            System.out.println(first + " es mayor que " + second);
        }else {
            System.out.println(second + " es mayor que " + first);
        }
    }


}
