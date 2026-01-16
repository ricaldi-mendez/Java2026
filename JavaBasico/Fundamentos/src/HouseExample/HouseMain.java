package HouseExample;

public class HouseMain {

    //metodo main
    public static void main(String[] args) {

        House myHouse = new House(4, 6, 120);

        System.out.println("Doors: " + myHouse.getDoors());
        System.out.println("Windows: " + myHouse.getWindows());
        System.out.println("Area: " + myHouse.getArea());

        double area = myHouse.calculateArea();
        System.out.println("El area de la casa es: " + area);

        //mostrar datos = 

        // House myHouse1 = new House();
        // myHouse1.doors = 4;
        // myHouse1.windows = 8;
        // myHouse1.area = 80;
        // myHouse1.openDoor();



    }

}