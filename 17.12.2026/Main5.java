class Product5 {
    int id;
    String name;
    double price;

    Product5(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    double finalPrice() {
        return price;
    }
}

class ElectronicProduct5 extends Product5 {
    int warranty;
    String brand;

    ElectronicProduct5(int id, String name, double price,
                       int warranty, String brand) {
        super(id, name, price);
        this.warranty = warranty;
        this.brand = brand;
    }

    double finalPrice() {
        return super.finalPrice() * 1.18;
    }
}

class Smartphone5 extends ElectronicProduct5 {
    int ram;
    int storage;
    int battery;
    double discount;

    Smartphone5(int id, String name, double price, int warranty,
                String brand, int ram, int storage,
                int battery, double discount) {
        super(id, name, price, warranty, brand);
        this.ram = ram;
        this.storage = storage;
        this.battery = battery;
        this.discount = discount;
    }

    double finalPrice() {
        return super.finalPrice() - discount;
    }
}

class Main5 {
    public static void main(String[] args) {
        Smartphone5 s = new Smartphone5(
            101, "Samsung", 30000, 12,
            "Samsung", 8, 128, 5000, 3000);

        System.out.println("Final Price: " + s.finalPrice());
    }
}

/*
Product returns original price.
ElectronicProduct adds 18% GST.
Smartphone subtracts exchange discount.
*/