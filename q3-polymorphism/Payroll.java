// Nana Kwame Owusu-Forfie, 22458665, Question 3 (Polymorphism)

public class Payroll {

    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (Employee e : staff) {
            total += e.calculatePay(); // each object works out its own pay
        }
        return total;
    }

    
    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10);
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100;
    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            return String.format("%s worked %.1f hours", h.getName(), h.getHoursWorked());
        } else if (e instanceof CommissionEmployee c) {
            return String.format("%s sold GHS %.2f", c.getName(), c.getSalesTotal());
        } else {
            return e.getName() + " is on a fixed amount";
        }
    }
}
