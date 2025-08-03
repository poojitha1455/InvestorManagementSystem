import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class InvestoryManager {

    public void addItem(Item item) {
        try (Connection conn = DBConnection.getConnection()) {
            String query = "INSERT INTO items (name, quantity, price) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, item.getName());
            ps.setInt(2, item.getQuantity());
            ps.setDouble(3, item.getPrice());
            ps.executeUpdate();
            System.out.println("Item added successfully.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Item> getAllItems() {
        List<Item> items = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection()) {
            String query = "SELECT * FROM items";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            while (rs.next()) {
                items.add(new Item(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("quantity"),
                    rs.getDouble("price")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return items;
    }

    public void updateQuantity(int id, int newQuantity) {
        try (Connection conn = DBConnection.getConnection()) {
            String query = "UPDATE items SET quantity = ? WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, newQuantity);
            ps.setInt(2, id);
            int rows = ps.executeUpdate();
            if (rows > 0)
                System.out.println("Quantity updated.");
            else
                System.out.println("Item not found.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteItem(int id) {
        try (Connection conn = DBConnection.getConnection()) {
            String query = "DELETE FROM items WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            if (rows > 0)
                System.out.println("Item deleted.");
            else
                System.out.println("Item not found.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
