import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {

    private String type;
    private double amount;
    private String details;
    private String dateTime;

    // Constructor
    public Transaction(String type, double amount, String details) {

        this.type = type;
        this.amount = amount;
        this.details = details;

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        dateTime = LocalDateTime.now().format(formatter);
    }

    @Override
    public String toString() {

        return dateTime
                + " | "
                + type
                + " | ₹"
                + amount
                + " | "
                + details;
    }
}
