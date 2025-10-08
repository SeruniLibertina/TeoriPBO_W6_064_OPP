public abstract class Shape {
    protected String shapeName; // Variabel untuk menyimpan nama bentuk [cite: 7]

    // Constructor untuk memberi nama pada bentuk
    public Shape(String name) {
        this.shapeName = name;
    }

    // Abstract method yang HARUS diimplementasikan oleh kelas turunan [cite: 7]
    public abstract double area();

    // Method untuk mengembalikan nama bentuk [cite: 8]
    public String toString() {
        return shapeName;
    }
}