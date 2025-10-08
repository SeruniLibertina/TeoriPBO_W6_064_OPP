package StudiKasus3;

public class Commission extends Hourly {
    private double totalSales;
    private double commissionRate;

    // Constructor dengan 6 parameter
    public Commission(String eName, String eAddress, String ePhone,
                      String socSecNumber, double rate, double commRate) {
        // Panggil constructor parent (Hourly)
        super(eName, eAddress, ePhone, socSecNumber, rate);
        
        // Set variabel khusus untuk kelas ini
        this.commissionRate = commRate;
        this.totalSales = 0;
    }

    // Menambahkan total penjualan
    public void addSales(double totalSales) {
        this.totalSales += totalSales;
    }

    // Override method pay() untuk menghitung gaji + komisi
    @Override
    public double pay() {
        double hourlyPayment = super.pay(); // Memanggil pay() dari Hourly untuk gaji per jam
        double commissionPayment = totalSales * commissionRate;
        double totalPayment = hourlyPayment + commissionPayment;
        
        totalSales = 0; // Reset total penjualan setelah dibayar
        
        return totalPayment;
    }

    // Override method toString() untuk menambahkan info penjualan
    @Override
    public String toString() {
        String result = super.toString();
        result += "\nTotal Sales: " + totalSales;
        return result;
    }
}