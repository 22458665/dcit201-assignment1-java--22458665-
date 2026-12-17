// Name: YOUR FULL NAME, Student ID: YOUR ID, Question 3 (Polymorphism)

public class PayrollTest {

    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Nana Owusu", "E001", 3000.00),
            new HourlyEmployee("Serwah Akoto", "H001", 15.00, 180),
            new CommissionEmployee("Yaw Darko", "C001", 2000.00, 50000.00, 0.05),
            new Intern("Diamond Blazi", "I001")
        };

        System.out.println("--- Staff ---");
        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("%nTotal payroll: GHS %.2f%n", Payroll.totalPayroll(staff));

        System.out.println("\n--- Bonus for " + staff[2].getName() + " ---");
        System.out.printf("Default (10%%): GHS %.2f%n", Payroll.calculateBonus(staff[2]));
        System.out.printf("Custom (15%%):  GHS %.2f%n", Payroll.calculateBonus(staff[2], 15));

        System.out.println("\n--- describe() ---");
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }

        System.out.println("\n--- Hourly boundary checks ---");
        HourlyEmployee exactly160 = new HourlyEmployee("Test A", "T001", 15.00, 160);
        HourlyEmployee under160 = new HourlyEmployee("Test B", "T002", 15.00, 100);
        System.out.println(exactly160); // all normal rate: 2400.00
        System.out.println(under160);   // 1500.00
    }
}
