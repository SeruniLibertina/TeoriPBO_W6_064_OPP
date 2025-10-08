package StudiKasus2;

public class Salesperson implements Comparable<Salesperson> {
    private String firstName, lastName;
    private int totalSales;

    // Constructor: Sets up the sales person object with the given data. [cite: 131, 134]
    public Salesperson(String first, String last, int sales) {
        this.firstName = first;
        this.lastName = last;
        this.totalSales = sales;
    }

    // Returns the sales person as a string. [cite: 144]
    @Override
    public String toString() {
        return lastName + ", " + firstName + ": \t" + totalSales;
    }

    // Returns true if the sales people have the same name. [cite: 150, 151]
    @Override
    public boolean equals(Object other) {
        // Memastikan objek lain adalah instance dari Salesperson sebelum casting
        if (!(other instanceof Salesperson)) {
            return false;
        }
        Salesperson otherSalesperson = (Salesperson) other;
        return (lastName.equals(otherSalesperson.getLastName()) &&
                firstName.equals(otherSalesperson.getFirstName()));
    }

    /**
     * Metode untuk membandingkan dua objek Salesperson.
     * Urutan perbandingan:
     * 1. Total penjualan (sales) secara ascending (kecil ke besar).
     * 2. Jika penjualan sama, maka dibandingkan berdasarkan nama belakang (lastName) secara alfabetis.
     * 3. Jika nama belakang sama, maka dibandingkan berdasarkan nama depan (firstName) secara alfabetis.
     */
    @Override
    public int compareTo(Salesperson other) {
        // Mengubah parameter menjadi Salesperson, tidak perlu casting lagi
        int result;
        
        // 1. Bandingkan berdasarkan total penjualan
        if (this.totalSales < other.getSales()) {
            result = -1; // Sales kita lebih kecil
        } else if (this.totalSales > other.getSales()) {
            result = 1; // Sales kita lebih besar
        } else {
            // 2. Jika sales sama, bandingkan berdasarkan nama belakang
            int lastNameCompare = this.lastName.compareTo(other.getLastName());
            if (lastNameCompare != 0) {
                result = lastNameCompare; // Nama belakang berbeda, gunakan hasil perbandingannya
            } else {
                // 3. Jika nama belakang sama, bandingkan berdasarkan nama depan
                result = this.firstName.compareTo(other.getFirstName());
            }
        }
        return result;
    }

    // First name accessor. [cite: 170]
    public String getFirstName() {
        return firstName;
    }

    // Last name accessor. [cite: 178]
    public String getLastName() {
        return lastName;
    }

    // Total sales accessor. [cite: 186]
    public int getSales() {
        return totalSales;
    }
}