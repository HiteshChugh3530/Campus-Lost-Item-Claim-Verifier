package JavaProject;

public class TestItemDAO {

    public static void main(String[] args) {

        try {

            ItemDAO dao = new ItemDAO();

            int id = dao.getNextItemId();

            FoundItem item = new FoundItem(
                id,
                "Mobile Phone",
                "Black Samsung phone with a cracked screen",
                "College Library"
            );

            dao.addItem(item);

            System.out.println("Generated Item ID: " + id);

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}