import java.time.LocalDate;

public class Transaction {
    private int id;
    private String description;
    private double amount;
    private String type; // INCOME o EXPENSE
    private LocalDate date;

    public Transaction() {}

    public Transaction(int id, String description,
                       double amount, String type,
                       LocalDate date) {
        this.id = id;
        this.description = description;
        this.amount = amount;
        this.type = type;
        this.date = date;
    }

    // getters y setters
}