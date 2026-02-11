import model.Transaction;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransactionDAOImpl implements TransactionDAO {

    // INSERTAR
    @Override
    public void insert(Transaction t) {
        String sql = "INSERT INTO transactions(description, amount, type, date) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, t.getDescription());
            ps.setDouble(2, t.getAmount());
            ps.setString(3, t.getType());
            ps.setDate(4, Date.valueOf(t.getDate()));

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // LISTAR TODOS
    @Override
    public List<Transaction> listAll() {
        List<Transaction> list = new ArrayList<>();
        String sql = "SELECT * FROM transactions";

        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Transaction t = new Transaction(
                        rs.getInt("id"),
                        rs.getString("description"),
                        rs.getDouble("amount"),
                        rs.getString("type"),
                        rs.getDate("date").toLocalDate()
                );
                list.add(t);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // BUSCAR POR ID
    @Override
    public Transaction findById(int id) {
        String sql = "SELECT * FROM transactions WHERE id=?";
        Transaction t = null;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                t = new Transaction(
                        rs.getInt("id"),
                        rs.getString("description"),
                        rs.getDouble("amount"),
                        rs.getString("type"),
                        rs.getDate("date").toLocalDate()
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return t;
    }

    // ACTUALIZAR
    @Override
    public void update(Transaction t) {
        String sql = "UPDATE transactions SET description=?, amount=?, type=?, date=? WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, t.getDescription());
            ps.setDouble(2, t.getAmount());
            ps.setString(3, t.getType());
            ps.setDate(4, Date.valueOf(t.getDate()));
            ps.setInt(5, t.getId());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ELIMINAR
    @Override
    public void delete(int id) {
        String sql = "DELETE FROM transactions WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}