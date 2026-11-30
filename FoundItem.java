package JavaProject;

public class FoundItem {

    private int itemId;
    private String itemName;
    private String description;
    private String location;
    private String status;

    public FoundItem(int itemId, String itemName,
                     String description, String location) {

        this.itemId = itemId;
        this.itemName = itemName;
        this.description = description;
        this.location = location;
        this.status = "AVAILABLE";
    }

    public int getItemId() {
        return itemId;
    }

    public String getItemName() {
        return itemName;
    }

    public String getDescription() {
        return description;
    }

    public String getLocation() {
        return location;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void displayItem() {
        System.out.println("Item ID: " + itemId);
        System.out.println("Item Name: " + itemName);
        System.out.println("Description: " + description);
        System.out.println("Location: " + location);
        System.out.println("Status: " + status);
        System.out.println("-------------------------");
    }
}