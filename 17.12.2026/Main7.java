abstract class Shape7 {
    String name;

    Shape7(String name) {
        this.name = name;
    }

    abstract double area();
}

class Circle7 extends Shape7 {
    double radius;

    Circle7(double radius) {
        super("Circle");
        this.radius = radius;
    }

    double area() {
        return 3.14 * radius * radius;
    }
}

class Rectangle7 extends Shape7 {
    double length, width;

    Rectangle7(double length, double width) {
        super("Rectangle");
        this.length = length;
        this.width = width;
    }

    double area() {
        return length * width;
    }
}

class Triangle7 extends Shape7 {
    double base, height;

    Triangle7(double base, double height) {
        super("Triangle");
        this.base = base;
        this.height = height;
    }

    double area() {
        return 0.5 * base * height;
    }
}

class Main7 {
    public static void main(String[] args) {
        Shape7[] shapes = {
            new Circle7(5),
            new Rectangle7(4, 6),
            new Triangle7(8, 5)
        };

        Shape7 largest = shapes[0];

        for (Shape7 s : shapes) {
            System.out.println(s.name + " Area: " + s.area());

            if (s.area() > largest.area()) {
                largest = s;
            }
        }

        System.out.println("Largest Shape: " + largest.name);
    }
}