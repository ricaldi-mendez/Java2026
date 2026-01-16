package condicionales;

public class Condicionales {

    public static void main(String [] args) {
    
    int edad = 17;
    int day = 2;
    
    switch (day) {
        case 1: 
            System.out.println("Monday");
            break;
        case 2:
            System.out.println("Tuesday");          
            break;
        case 3:
            System.out.println("Wednesday");
            break;
        default :
            System.out.println("Another day");  
    }  
    }

    public int verificarEdad(int edad) {
        if (edad >= 18) {
            return edad;
        } else {
            return 0;
        }
    }
}
