public interface TransactionDAO {
    void insert(Transaction t);
    List<Transaction> listAll();
    Transaction findById(int id);
    void update(Transaction t);
    void delete(int id);
}
