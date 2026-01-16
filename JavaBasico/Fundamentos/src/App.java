public class App {
    public static void main(String[] args) throws Exception {

         //variables primitivas

        //los nombres de las vatiables tienen que ser tipos de datos significativos
        float price = 3.5f;
        char initial = 'S';
        boolean available = true;
        short age = 17;
        byte edad = 21;
        //price es de tipo float ? 
        System.out.println(price instanceof Float);

        System.out.println("Available" + available);


      //constantes -> modificador final + tipo de dato + nombre en mayusculas
      final double PI = 3.1416;

      //sentencias de control de flujo  if else for while switch
      if (age >= 18 ){
        System.out.println("es mayor de edad");
      } else {
        System.out.println("es menor de edad");
      }
    }
}
