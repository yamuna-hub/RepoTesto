
    class Car {
    String model;
    int year;

    // Default constructor
    Car() {
        model = "Unknown";
        year = 2020;
    }

    void display() {
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
    }
}

public class MainCar {
    public static void main(String[] args) {

        Car c = new Car();  // calls default constructor
        c.display();
    }
}


