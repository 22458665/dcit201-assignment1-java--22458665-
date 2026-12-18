// Nana Kwame Owusu-Forfie, 22458665, Question 4 (Abstraction)

public class NotificationService {

    private final List<Notification> notifications = new ArrayList<>();

    public void add(Notification n) {
        if (n != null) {
            notifications.add(n);
        }
    }

    public double sendAll() {
        double total = 0;
        for (Notification n : notifications) {
            System.out.println(n.send());
            if (n.isValidRecipient()) {
                total += n.getCost();
            }
        }
        return total;
    }

   
    public void scheduleAll(String dateTime) {
        for (Notification n : notifications) {
            if (n.isValidRecipient() && n instanceof Schedulable s) {
                System.out.println(s.schedule(dateTime));
            }
        }
    }
}
