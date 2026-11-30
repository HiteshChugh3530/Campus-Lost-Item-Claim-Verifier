package JavaProject;

import java.sql.*;
import java.util.ArrayList;

public class ItemDAO {

    public int getNextItemId() throws SQLException {

        Connection con = DBConnection.getConnection();

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(
                "SELECT MAX(CAST(item_id AS UNSIGNED)) FROM found_items");

        int id = 100;

        if (rs.next()) {
            id = rs.getInt(1);

            if (id < 100) {
                id = 100;
            }
        }

        rs.close();
        st.close();
        con.close();

        return id + 1;
    }

    public void addItem(FoundItem item) throws SQLException {

        Connection con = DBConnection.getConnection();

        String sql = "INSERT INTO found_items "
                + "(item_id, item_name, description, location, "
                + "found_date, characteristics, item_status) "
                + "VALUES (?, ?, ?, ?, CURDATE(), ?, ?)";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, String.valueOf(item.getItemId()));
        ps.setString(2, item.getItemName());
        ps.setString(3, item.getDescription());
        ps.setString(4, item.getLocation());
        ps.setString(5, item.getDescription());
        ps.setString(6, "AVAILABLE");

        ps.executeUpdate();

        ps.close();
        con.close();

        System.out.println("Item saved in MySQL successfully!");
    }

    public ArrayList<FoundItem> getAvailableItems()
            throws SQLException {

        ArrayList<FoundItem> list = new ArrayList<>();

        Connection con = DBConnection.getConnection();

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(
                "SELECT * FROM found_items WHERE item_status='AVAILABLE'");

        while (rs.next()) {

            FoundItem item = new FoundItem(
                    Integer.parseInt(rs.getString("item_id")),
                    rs.getString("item_name"),
                    rs.getString("description"),
                    rs.getString("location")
            );

            list.add(item);
        }

        rs.close();
        st.close();
        con.close();

        return list;
    }

    public FoundItem getItemById(int itemId) throws SQLException {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM found_items WHERE item_id=?");

        ps.setString(1, String.valueOf(itemId));

        ResultSet rs = ps.executeQuery();

        FoundItem item = null;

        if (rs.next()) {

            item = new FoundItem(
                    Integer.parseInt(rs.getString("item_id")),
                    rs.getString("item_name"),
                    rs.getString("description"),
                    rs.getString("location")
            );

            item.setStatus(rs.getString("item_status"));
        }

        rs.close();
        ps.close();
        con.close();

        return item;
    }

    public ArrayList<FoundItem> getItemsByStatus(String status)
            throws SQLException {

        ArrayList<FoundItem> list = new ArrayList<>();

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM found_items WHERE item_status=?");

        ps.setString(1, status);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            FoundItem item = new FoundItem(
                    Integer.parseInt(rs.getString("item_id")),
                    rs.getString("item_name"),
                    rs.getString("description"),
                    rs.getString("location")
            );

            item.setStatus(status);
            list.add(item);
        }

        rs.close();
        ps.close();
        con.close();

        return list;
    }
}