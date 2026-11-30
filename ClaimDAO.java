package JavaProject;

import java.sql.*;
import java.util.ArrayList;

public class ClaimDAO {

    public void addClaim(Claim claim) throws SQLException {

        Connection con = DBConnection.getConnection();

        String studentSQL =
                "INSERT INTO students (student_id, student_name) "
                + "VALUES (?, ?) ON DUPLICATE KEY UPDATE "
                + "student_name=VALUES(student_name)";

        PreparedStatement ps1 = con.prepareStatement(studentSQL);

        ps1.setString(1, claim.getStudentUID());
        ps1.setString(2, claim.getStudentName());

        ps1.executeUpdate();

        String claimSQL =
                "INSERT INTO claims "
                + "(item_id, student_id, claim_date, "
                + "verification_details, claim_status) "
                + "VALUES (?, ?, CURDATE(), ?, 'PENDING')";

        PreparedStatement ps2 = con.prepareStatement(claimSQL);

        ps2.setString(1, String.valueOf(claim.getItemId()));
        ps2.setString(2, claim.getStudentUID());
        ps2.setString(3, claim.getClaimedDescription());

        ps2.executeUpdate();

        ps1.close();
        ps2.close();
        con.close();

        System.out.println("Claim saved successfully!");
    }

    public ArrayList<Claim> getAllClaims() throws SQLException {

        ArrayList<Claim> list = new ArrayList<>();

        Connection con = DBConnection.getConnection();

        String sql = "SELECT c.*, s.student_name "
                + "FROM claims c JOIN students s "
                + "ON c.student_id=s.student_id";

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {

            Claim claim = new Claim(
                    rs.getInt("claim_id"),
                    Integer.parseInt(rs.getString("item_id")),
                    rs.getString("student_name"),
                    rs.getString("student_id"),
                    rs.getString("verification_details")
            );

            claim.setStatus(rs.getString("claim_status"));

            list.add(claim);
        }

        rs.close();
        st.close();
        con.close();

        return list;
    }

    public ArrayList<Claim> getClaimsByStatus(String status)
            throws SQLException {

        ArrayList<Claim> list = new ArrayList<>();

        Connection con = DBConnection.getConnection();

        String sql = "SELECT c.*, s.student_name "
                + "FROM claims c JOIN students s "
                + "ON c.student_id=s.student_id "
                + "WHERE c.claim_status=?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, status);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            Claim claim = new Claim(
                    rs.getInt("claim_id"),
                    Integer.parseInt(rs.getString("item_id")),
                    rs.getString("student_name"),
                    rs.getString("student_id"),
                    rs.getString("verification_details")
            );

            claim.setStatus(status);

            list.add(claim);
        }

        rs.close();
        ps.close();
        con.close();

        return list;
    }

    public void updateClaimStatus(int claimId, String status)
            throws SQLException, DuplicateClaimException {

        Connection con = DBConnection.getConnection();

        try {

            con.setAutoCommit(false);

            PreparedStatement check = con.prepareStatement(
                    "SELECT item_id FROM claims "
                    + "WHERE claim_id=? AND claim_status='PENDING'");

            check.setInt(1, claimId);

            ResultSet rs = check.executeQuery();

            if (!rs.next()) {
                throw new SQLException("Claim not found or already processed.");
            }

            String itemId = rs.getString("item_id");

            rs.close();
            check.close();

            if (status.equals("APPROVED")) {

                PreparedStatement duplicate = con.prepareStatement(
                        "SELECT claim_id FROM claims "
                        + "WHERE item_id=? AND claim_status='APPROVED'");

                duplicate.setString(1, itemId);

                ResultSet duplicateResult = duplicate.executeQuery();

                if (duplicateResult.next()) {
                    throw new DuplicateClaimException(
                            "This item already has an approved claim!");
                }

                duplicateResult.close();
                duplicate.close();
            }

            PreparedStatement update = con.prepareStatement(
                    "UPDATE claims SET claim_status=? "
                    + "WHERE claim_id=? AND claim_status='PENDING'");

            update.setString(1, status);
            update.setInt(2, claimId);

            update.executeUpdate();
            update.close();

            PreparedStatement decision = con.prepareStatement(
                    "INSERT INTO claim_decisions "
                    + "(claim_id, decision, decision_date, remarks) "
                    + "VALUES (?, ?, CURDATE(), ?)");

            decision.setInt(1, claimId);
            decision.setString(2, status);
            decision.setString(3, "Claim " + status);

            decision.executeUpdate();
            decision.close();

            if (status.equals("APPROVED")) {

                PreparedStatement itemUpdate = con.prepareStatement(
                        "UPDATE found_items SET item_status='RETURNED' "
                        + "WHERE item_id=?");

                itemUpdate.setString(1, itemId);
                itemUpdate.executeUpdate();
                itemUpdate.close();

                PreparedStatement returned = con.prepareStatement(
                        "INSERT INTO returned_items "
                        + "(item_id, claim_id, student_id, return_date) "
                        + "SELECT item_id, claim_id, student_id, CURDATE() "
                        + "FROM claims WHERE claim_id=?");

                returned.setInt(1, claimId);
                returned.executeUpdate();
                returned.close();
            }

            con.commit();

            System.out.println("Claim " + status + " successfully!");

        } catch (SQLException | DuplicateClaimException e) {

            con.rollback();
            throw e;

        } finally {

            con.setAutoCommit(true);
            con.close();
        }
    }

    public ArrayList<Claim> getReturnedClaims() throws SQLException {

        ArrayList<Claim> list = new ArrayList<>();

        Connection con = DBConnection.getConnection();

        String sql = "SELECT c.*, s.student_name "
                + "FROM returned_items r "
                + "JOIN claims c ON r.claim_id=c.claim_id "
                + "JOIN students s ON r.student_id=s.student_id";

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {

            Claim claim = new Claim(
                    rs.getInt("claim_id"),
                    Integer.parseInt(rs.getString("item_id")),
                    rs.getString("student_name"),
                    rs.getString("student_id"),
                    rs.getString("verification_details")
            );

            claim.setStatus("RETURNED");
            list.add(claim);
        }

        rs.close();
        st.close();
        con.close();

        return list;
    }
}