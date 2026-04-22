class Volume {

    // Cube
    double calculateVolume(double side) {
        return side * side * side;
    }

    // Rectangular box
    double calculateVolume(double l, double w, double h) {
        return l * w * h;
    }

    // Sphere
    double calculateVolumeSphere(double r) {
        return (4.0 / 3) * Math.PI * r * r * r;
    }

    public static void main(String[] args) {
        Volume v = new Volume();

        System.out.println("Cube Volume: " + v.calculateVolume(3));
        System.out.println("Box Volume: " + v.calculateVolume(2, 3, 4));
        System.out.println("Sphere Volume: " + v.calculateVolumeSphere(2));
    }
}