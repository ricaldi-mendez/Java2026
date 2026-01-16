package HouseExample;

public class House {

    //por defecto existe un constructor vacio
    // public House () {

    // }

    //Atributos
    private int doors;
    private int windows;
    double area;

    //al crear una instancia de la clase se debe proporcionar estos valores
    public House (int doors, int windows, double area) {
        this.doors= doors;
        this.windows=windows;
        this.area=area;
    }


    //getters y setters : sirven para acceder y modificar los atributos privados
    public int getDoors() {
        return doors;
    }

    public void setDoors(int doors) {
        this.doors = doors;
    }

    public int getWindows() {
        return windows;
    }

    public void setWindows(int windows) {
        this.windows = windows;
    }

    public double getArea() {
        return area;
    }

    public void setArea(double area) {
        this.area = area;
    }

    //Metodos
    public void openDoor() {
        System.out.println("The door is now open.");
    }

    double calculateArea () {
       return area*area;
    }

  
}
