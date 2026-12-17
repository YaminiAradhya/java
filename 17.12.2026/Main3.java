class Vehicle3 {
    String registrationNumber;
    String brand;
    double rentPerDay;

    Vehicle3() {
        System.out.println("Vehicle Constructor");
        registrationNumber = "Not Assigned";
        brand = "Not Assigned";
        rentPerDay = 0;
    }

    Vehicle3(String number, String brand, double rent) {
        System.out.println("Vehicle Constructor");
        registrationNumber = number;
        this.brand = brand;
        rentPerDay = rent;
    }

    Vehicle3(Vehicle3 v) {
        System.out.println("Vehicle Copy Constructor");
        registrationNumber = v.registrationNumber;
        brand = v.brand;
        rentPerDay = v.rentPerDay;
    }
}

class Car3 extends Vehicle3 {
    int seats;
    boolean ac;

    Car3() {
        super();
        System.out.println("Car Constructor");
    }

    Car3(String number, String brand, double rent, int seats, boolean ac) {
        super(number, brand, rent);
        System.out.println("Car Constructor");
        this.seats = seats;
        this.ac = ac;
    }

    Car3(Car3 c) {
        super(c);
        System.out.println("Car Copy Constructor");
        seats = c.seats;
        ac = c.ac;
    }

    double calculateRent(int days) {
        double total = rentPerDay * days;

        if (ac) {
            total = total + total * 0.10;
        }

        return total;
    }

    void display(int days) {
        System.out.println("Registration: " + registrationNumber);
        System.out.println("Brand: " + brand);
        System.out.println("Seats: " + seats);
        System.out.println("AC: " + ac);
        System.out.println("Total Rent: " + calculateRent(days));
    }
}

class Main3 {
    public static void main(String[] args) {
        Car3 c1 = new Car3("TN01AB1234", "Toyota", 2000, 5, true);

        Car3 c2 = new Car3();

        Car3 c3 = new Car3(c1);

        c1.display(3);
        c3.display(2);
    }
}

/*
Vehicle constructor runs first because Car inherits Vehicle.
The parent constructor is called using super().
*/