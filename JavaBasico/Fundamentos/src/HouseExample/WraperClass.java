package HouseExample;

public class WraperClass {

    //datos primitivos
    int number = 10;
    double decimalNumber = 5.5;
    boolean isTrue = true;
    char letter = 'A';

    int telefono = 123458602;

    //clases envolventes (Wrapper Classes)
    Integer wrappedNumber = Integer.valueOf(number);
    Double wrappedDecimalNumber = Double.valueOf(decimalNumber);
    Boolean wrappedIsTrue = Boolean.valueOf(isTrue);
    Character wrappedLetter = Character.valueOf(letter);

    //metodos adicionales
    

}
