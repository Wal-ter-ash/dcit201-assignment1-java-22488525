// Name: Walter Oliver Quarshie
// Student ID: 22488525
// Question 4: Abstraction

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

    // No bodies here: each subclass must write its own
    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    // final: every channel sends in the same way
    public final String send() {
        if (!isValidRecipient()) {
            return "FAILED: invalid recipient " + recipient;
        }
        String preview = message;
        if (message.length() > 30) {
            preview = message.substring(0, 30) + "...";
        }
        return String.format("%s to %s: %s (GHS %.2f)",
                getChannel(), recipient, preview, getCost());
    }
}