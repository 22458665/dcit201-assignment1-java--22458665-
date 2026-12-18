// Nana Kwame Owusu-Forfie, 22458665, Question 4 (Abstraction)

public abstract class Notification {

    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

 
    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    
    public final String send() {
        if (!isValidRecipient()) {
            return "FAILED: invalid " + getChannel() + " recipient: " + recipient;
        }
        String text = (message == null) ? "" : message;
        String preview = (text.length() > 30) ? text.substring(0, 30) + "..." : text;
        return String.format("[%s] To: %s | \"%s\" | Cost: GHS %.2f",
                getChannel(), recipient, preview, getCost());
    }
}
