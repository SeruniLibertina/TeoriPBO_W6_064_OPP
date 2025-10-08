import java.text.DecimalFormat; 

public class PaintThings {
    public static void main(String[] args) { // [cite: 105]
        final double COVERAGE = 350; // [cite: 108]
        Paint paint = new Paint(COVERAGE); // [cite: 109]

        // Instansiasi tiga bentuk 
        Rectangle deck = new Rectangle(20, 35);
        Sphere bigBall = new Sphere(15);
        Cylinder tank = new Cylinder(10, 30);

        double deckAmt, ballAmt, tankAmt;

        // Hitung cat yang dibutuhkan untuk setiap bentuk [cite: 22]
        deckAmt = paint.amount(deck);
        ballAmt = paint.amount(bigBall);
        tankAmt = paint.amount(tank);

        DecimalFormat fmt = new DecimalFormat("0.##"); // [cite: 117]
        System.out.println("\nNumber of gallons of paint needed..."); // [cite: 119]
        System.out.println("Deck " + fmt.format(deckAmt)); // [cite: 120]
        System.out.println("Big Ball " + fmt.format(ballAmt)); // [cite: 121]
        System.out.println("Tank " + fmt.format(tankAmt)); // [cite: 122]
    }
}