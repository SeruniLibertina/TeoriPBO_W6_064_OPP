public class Rectangle extends Shape {
    private double length;
    private double width;

    // Constructor
    public Rectangle(double l, double w) {
        super("Rectangle");
        this.length = l;
        this.width = w;
    }

    // Menghitung luas persegi panjang: panjang * lebar 
    @Override
    public double area() {
        return length * width;
    }

    // Mengembalikan deskripsi rectangle
    @Override
    public String toString() {
        return super.toString() + " of length " + length + " and width " + width;
    }
}