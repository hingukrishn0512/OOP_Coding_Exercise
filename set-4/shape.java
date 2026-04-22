class Shape {
    double d1, d2;

    void getData(double a, double b) {
        d1 = a;
        d2 = b;
    }
}

class Triangle extends Shape {
    double area() {
        return 0.5 * d1 * d2;
    }
}

class RectangleShape extends Shape {
    double area() {
        return d1 * d2;
    }
}

class Main13 {
    public static void main(String[] args) {
        Triangle t = new Triangle();
        t.getData(10, 5);
        System.out.println("Triangle Area: " + t.area());

        RectangleShape r = new RectangleShape();
        r.getData(10, 5);
        System.out.println("Rectangle Area: " + r.area());
    }
}