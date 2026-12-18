// Nana Kwame Owusu-Forfie, 22458665, Question 4 (Abstraction)

public class SmsNotification extends Notification implements Schedulable {

    private static final int SMS_LENGTH = 160;
    private static final double COST_PER_SMS = 0.05;

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        String r = getRecipient();
        return r != null && r.matches("0\\d{9}");
    }

   
    @Override
    public double getCost() {
        String m = getMessage();
        int length = (m == null) ? 0 : m.length();
        int parts = (length + SMS_LENGTH - 1) / SMS_LENGTH; // rounds up
        return parts * COST_PER_SMS;
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS to " + getRecipient() + " scheduled for " + dateTime;
    }
}
