package JavaProject;

import java.sql.SQLException;
import java.util.ArrayList;

public class LostFoundService {

    private ItemDAO itemDAO = new ItemDAO();
    private ClaimDAO claimDAO = new ClaimDAO();
    private ClaimVerifier verifier = new ClaimVerifier();

    private ArrayList<FoundItem> items = new ArrayList<>();
    private ArrayList<Claim> claims = new ArrayList<>();

    public void addFoundItem(String name, String description,
                             String location) throws SQLException {

        int id = itemDAO.getNextItemId();

        FoundItem item = new FoundItem(
                id, name, description, location);

        itemDAO.addItem(item);

        System.out.println("Generated Item ID: " + id);
    }

    public void displayItems() throws SQLException {

        items = itemDAO.getAvailableItems();

        if (items.isEmpty()) {
            System.out.println("No available items.");
            return;
        }

        items.forEach(item -> item.displayItem());
    }

    public void submitClaim(int itemId, String studentName,
                            String studentUID, String description)
            throws SQLException, InvalidClaimException {

        FoundItem item = itemDAO.getItemById(itemId);

        if (item == null || !item.getStatus().equals("AVAILABLE")) {
            throw new InvalidClaimException(
                    "Item does not exist or is unavailable.");
        }

        boolean matched = verifier.verifyClaim(
                item.getDescription(), description);

        if (!matched) {
            throw new InvalidClaimException(
                    "Claim rejected because the description does not match.");
        }

        Claim claim = new Claim(
                0, itemId, studentName, studentUID, description);

        claimDAO.addClaim(claim);
    }

    public void displayClaims() throws SQLException {

        claims = claimDAO.getAllClaims();

        if (claims.isEmpty()) {
            System.out.println("No claims found.");
            return;
        }

        claims.forEach(claim -> claim.displayClaim());
    }

    public void approveClaim(int claimId)
            throws SQLException, DuplicateClaimException {

        claimDAO.updateClaimStatus(claimId, "APPROVED");
    }

    public void rejectClaim(int claimId) throws SQLException {

        try {
            claimDAO.updateClaimStatus(claimId, "REJECTED");
        } catch (DuplicateClaimException e) {
            System.out.println(e.getMessage());
        }
    }

    public void showApprovedClaims() throws SQLException {

        claims = claimDAO.getClaimsByStatus("APPROVED");

        System.out.println("\nAPPROVED CLAIMS");

        claims.stream().forEach(c -> c.displayClaim());
    }

    public void showRejectedClaims() throws SQLException {

        claims = claimDAO.getClaimsByStatus("REJECTED");

        System.out.println("\nREJECTED CLAIMS");

        claims.stream().forEach(c -> c.displayClaim());
    }

    public void showUnclaimedItems() throws SQLException {

        items = itemDAO.getItemsByStatus("AVAILABLE");

        System.out.println("\nUNCLAIMED ITEMS");

        items.stream().forEach(i -> i.displayItem());
    }

    public void showReturnedItems() throws SQLException {

        claims = claimDAO.getReturnedClaims();

        System.out.println("\nRETURNED ITEMS");

        claims.stream().forEach(c -> c.displayClaim());
    }
}