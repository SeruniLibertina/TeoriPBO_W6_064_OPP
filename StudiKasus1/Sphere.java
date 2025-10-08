public class Sphere extends Shape { // [cite: 31]
    private double radius; // [cite: 34]

    // Constructor [cite: 36]
    public Sphere(double r) {
        super("Sphere"); // [cite: 40]
        this.radius = r;
    }

    // Menghitung luas permukaan bola: 4 * PI * r^2 [cite: 10]
    @Override
    public double area() {
        return 4 * Math.PI * radius * radius; // [cite: 48]
    }

    // Mengembalikan deskripsi sphere [cite: 54]
    @Override
    public String toString() {
        return super.toString() + " of radius " + radius; // [cite: 58]
    }
}