public class Cylinder extends Shape {
    private double radius;
    private double height;

    // Constructor
    public Cylinder(double r, double h) {
        super("Cylinder");
        this.radius = r;
        this.height = h;
    }

    // Menghitung luas permukaan silinder: 2*PI*r*h + 2*PI*r^2
    @Override
    public double area() {
        return (2 * Math.PI * radius * height) + (2 * Math.PI * radius * radius);
    }

    // Mengembalikan deskripsi cylinder
    @Override
    public String toString() {
        return super.toString() + " of radius " + radius + " and height " + height;
    }
}