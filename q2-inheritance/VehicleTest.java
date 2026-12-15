// Nana Kwame Owusu-Forfie, 22458665, Question 2 (Inheritance)

public class VehicleTest {

    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.00, "Circle-Madina"),
            new Taxi("GT-5678-24", 10.00, true),
            new Taxi("GT-9999-24", 10.00, false), 
            new IntercityBus("AS-9012-24", 60, 50.00, "STC"),
            new VipBus("AS-3456-24", 45, 50.00, "VIP Jeoun", true)
        };

        double km = 20;
        for (Vehicle v : vehicles) {
            System.out.println(v.getClass().getSimpleName());
            System.out.println("  " + v.getDetails());
            System.out.printf("  Fare for %.0f km: GHS %.2f%n%n", km, v.calculateFare(km));
        }
    }
}
