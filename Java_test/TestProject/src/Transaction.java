import java.util.List;

class Transaction {

    String userId;

    double amount;

    String date;

    String category;

    public Transaction(String userId, double amount, String date, String category) {

        this.userId = userId;

        this.amount = amount;

        this.date = date;

        this.category = category;

    }

    public String getUserId() { return userId; }

    public double getAmount() { return amount; }

    public String getCategory() { return category; }


    List<Transaction> transactions = List.of(

            new Transaction("user1", 100.0, "2025-06-01", "Groceries"),

            new Transaction("user1", 50.0, "2025-06-02", "Groceries"),

            new Transaction("user1", 200.0, "2025-06-03", "Electronics"),

            new Transaction("user2", 300.0, "2025-06-01", "Groceries"),

            new Transaction("user2", 150.0, "2025-06-02", "Clothing")

    );


    //
    // list of Transaction objects with fields: userId, amount,
    // date, and category, group by userId and
    // then by category, and
    // calculate the total amount spent in each category per user.

   /* transactions.stream()
            .collect(Collectors.groupingBy())

    */

}


