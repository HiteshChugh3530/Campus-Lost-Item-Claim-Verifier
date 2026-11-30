package JavaProject;

public class Claim {

    private int claimId;
    private int itemId;
    private String studentName;
    private String studentUID;
    private String claimedDescription;
    private String status;

    public Claim(int claimId, int itemId, String studentName,
                 String studentUID, String claimedDescription) {

        this.claimId = claimId;
        this.itemId = itemId;
        this.studentName = studentName;
        this.studentUID = studentUID;
        this.claimedDescription = claimedDescription;
        this.status = "PENDING";
    }

    public int getClaimId() {
        return claimId;
    }

    public int getItemId() {
        return itemId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getStudentUID() {
        return studentUID;
    }

    public String getClaimedDescription() {
        return claimedDescription;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void displayClaim() {
        System.out.println("Claim ID: " + claimId);
        System.out.println("Item ID: " + itemId);
        System.out.println("Student Name: " + studentName);
        System.out.println("Student UID: " + studentUID);
        System.out.println("Description: " + claimedDescription);
        System.out.println("Status: " + status);
        System.out.println("-------------------------");
    }
}