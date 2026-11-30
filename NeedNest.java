import java.sql.*;
import java.util.Scanner;

public class NeedNest {

    static Scanner sc = new Scanner(System.in);

    static String url = "jdbc:mysql://localhost:3306/neednest";
    static String user = "root";
    static String password = "**********";

    static Connection connect() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n===== Welcome to NeedNest =====");
            System.out.println("1. Add Request");
            System.out.println("2. View Requests");
            System.out.println("3. Update Request Status");
            System.out.println("4. Delete Request");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        addRequest();
                        break;
                    case 2:
                        viewRequests();
                        break;
                    case 3:
                        updateRequest();
                        break;
                    case 4:
                        deleteRequest();
                        break;
                    case 5:
                        System.out.println("Thank you for using NeedNest!");
                        break;
                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                choice = 0;
            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());
                choice = 0;
            }

        } while (choice != 5);
    }

    static void addRequest() throws SQLException {
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter item needed: ");
        String item = sc.nextLine();

        if (name.trim().isEmpty() || item.trim().isEmpty()) {
            System.out.println("Name and item cannot be empty.");
            return;
        }

        String sql = "INSERT INTO requests (name, item) VALUES (?, ?)";

        try (Connection con = connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, item);
            ps.executeUpdate();

            System.out.println("Request added successfully!");
        }
    }

    static void viewRequests() throws SQLException {
        String sql = "SELECT * FROM requests";

        try (Connection con = connect();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\nID | Name | Item | Status");
            System.out.println("--------------------------");

            boolean found = false;

            while (rs.next()) {
                found = true;
                System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getString("item") + " | " +
                    rs.getString("status")
                );
            }

            if (!found) {
                System.out.println("No requests found.");
            }
        }
    }

    static void updateRequest() throws SQLException {
        System.out.print("Enter request ID: ");
        int id = Integer.parseInt(sc.nextLine());

        System.out.print("Enter new status (Pending/Completed): ");
        String status = sc.nextLine();

        if (!status.equalsIgnoreCase("Pending")
                && !status.equalsIgnoreCase("Completed")) {
            System.out.println("Invalid status.");
            return;
        }

        String sql = "UPDATE requests SET status = ? WHERE id = ?";

        try (Connection con = connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status.equalsIgnoreCase("Pending")
                    ? "Pending" : "Completed");
            ps.setInt(2, id);

            if (ps.executeUpdate() > 0) {
                System.out.println("Request updated successfully!");
            } else {
                System.out.println("Request ID not found.");
            }
        }
    }

    static void deleteRequest() throws SQLException {
        System.out.print("Enter request ID to delete: ");
        int id = Integer.parseInt(sc.nextLine());

        String sql = "DELETE FROM requests WHERE id = ?";

        try (Connection con = connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            if (ps.executeUpdate() > 0) {
                System.out.println("Request deleted successfully!");
            } else {
                System.out.println("Request ID not found.");
            }
        }
    }
}
