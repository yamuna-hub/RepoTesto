
    class Car {
    String model;
    int year;

    // Parameterized constructor
    Car(String model, int year) {
        this.model = model;
        this.year = year;
    }

    // Copy constructor
    Car(Car c) {
        this.model = c.model;
        this.year = c.year;
    }

    void display() {
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
    }
}

public class MainCar1 {
    public static void main(String[] args) {

        Car original = new Car("Honda City", 2023);  // normal constructor
        Car copy = new Car(original);                // copy constructor

        System.out.println("Original Car:");
        original.display();

        System.out.println("\nCopied Car:");
        copy.display();
    }
}


