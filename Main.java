package JavaProject;

import java.util.Scanner;
import java.sql.SQLException;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        LostFoundService service = new LostFoundService();

        int choice;

        do {

            System.out.println("\n===== CAMPUS LOST ITEM CLAIM VERIFIER =====");
            System.out.println("1. Register Found Item");
            System.out.println("2. View Available Items");
            System.out.println("3. Submit Claim");
            System.out.println("4. View All Claims");
            System.out.println("5. Approve Claim");
            System.out.println("6. Reject Claim");
            System.out.println("7. View Reports");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            try {

                switch (choice) {

                    case 1:

                        System.out.print("Enter Item Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Description: ");
                        String description = sc.nextLine();

                        System.out.print("Enter Location: ");
                        String location = sc.nextLine();

                        service.addFoundItem(
                                name, description, location);

                        break;

                    case 2:

                        service.displayItems();

                        break;

                    case 3:

                        System.out.print("Enter Item ID: ");
                        int itemId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Student Name: ");
                        String studentName = sc.nextLine();

                        System.out.print("Enter Student UID: ");
                        String uid = sc.nextLine();

                        System.out.print("Describe your item: ");
                        String claimDescription = sc.nextLine();

                        service.submitClaim(
                                itemId, studentName,
                                uid, claimDescription);

                        break;

                    case 4:

                        service.displayClaims();

                        break;

                    case 5:

                        System.out.print("Enter Claim ID: ");
                        int approveId = sc.nextInt();

                        service.approveClaim(approveId);

                        break;

                    case 6:

                        System.out.print("Enter Claim ID: ");
                        int rejectId = sc.nextInt();

                        service.rejectClaim(rejectId);

                        break;

                    case 7:

                        System.out.println("\n===== REPORTS =====");
                        System.out.println("1. Approved Claims");
                        System.out.println("2. Rejected Claims");
                        System.out.println("3. Unclaimed Items");
                        System.out.println("4. Returned Items");

                        System.out.print("Enter report choice: ");
                        int report = sc.nextInt();

                        switch (report) {

                            case 1:
                                service.showApprovedClaims();
                                break;

                            case 2:
                                service.showRejectedClaims();
                                break;

                            case 3:
                                service.showUnclaimedItems();
                                break;

                            case 4:
                                service.showReturnedItems();
                                break;

                            default:
                                System.out.println("Invalid report choice.");
                        }

                        break;

                    case 8:

                        System.out.println("Thank you for using the system!");

                        break;

                    default:

                        System.out.println("Invalid choice!");
                }

            } catch (InvalidClaimException |
                     DuplicateClaimException e) {

                System.out.println("Error: " + e.getMessage());

            } catch (SQLException e) {

                System.out.println("Database Error: " + e.getMessage());
            }

        } while (choice != 8);

        sc.close();
    }
}