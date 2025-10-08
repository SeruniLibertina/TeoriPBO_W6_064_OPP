public class Paint {
    private double coverage; // [cite: 73]

    // Constructor [cite: 75]
    public Paint(double c) {
        coverage = c; // [cite: 79]
    }

    // Method untuk menghitung jumlah cat yang dibutuhkan [cite: 83, 84]
    public double amount(Shape s) {
        System.out.println("Computing amount for " + s); // [cite: 86]
        // Rumus: luas / cakupan 
        return s.area() / coverage; // <-- INI BAGIAN YANG DIPERBAIKI
    }
}