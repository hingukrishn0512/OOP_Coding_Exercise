class RectangleCompare {
    double width, height;

    RectangleCompare(double w, double h) {
        width = w;
        height = h;
    }

    double area() {
        return width * height;
    }

    public static void main(String[] args) {
        RectangleCompare r1 = new RectangleCompare(4, 40);
        RectangleCompare r2 = new RectangleCompare(3.5, 35.9);

        System.out.println("Area of Rectangle 1: " + r1.area());
        System.out.println("Area of Rectangle 2: " + r2.area());

        if (r1.area() > r2.area())
            System.out.println("Rectangle 1 is larger");
        else
            System.out.println("Rectangle 2 is larger");
    }
}