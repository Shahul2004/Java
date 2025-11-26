import java.sql.*;
import java.util.Scanner;

class DBOperations {
    private static final String URL = "jdbc:mysql://localhost:3306/instution";
    private static final String USER = "root";
    private static final String PASSWORD = "Hameed@4";
    private Connection conn;

    // 1. Connect to Database
    public void connect() {
        try {
            //Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("✅ Connected to the database.");
        } catch (SQLException e) {
            System.out.println("❌ Connection Failed!");
            e.printStackTrace();
        }
    }

    // 2. Insert Record
    public void insertRecord(String courseName, String duration, double fees) {
        String sql = "INSERT INTO course (coursename, duration, fees) VALUES (?, ?, ?)";
        //connect();
        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, courseName);
            pstmt.setString(2, duration);
            pstmt.setDouble(3, fees);
            int rows = pstmt.executeUpdate();
            System.out.println(rows + " record(s) inserted.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 3. Update Record
    public void updateRecord(int id, String courseName, String duration, double fees) {
        String sql = "UPDATE course SET coursename=?, duration=?, fees=? WHERE id=?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, courseName);
            pstmt.setString(2, duration);
            pstmt.setDouble(3, fees);
            pstmt.setInt(4, id);
            int rows = pstmt.executeUpdate();
            System.out.println(rows + " record(s) updated.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 4. Delete Record
    public void deleteRecord(int id) {
        String sql = "DELETE FROM course WHERE id=?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            int rows = pstmt.executeUpdate();
            System.out.println(rows + " record(s) deleted.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 5. View Records
    public void viewRecords() {
        String sql = "SELECT * FROM course";
        try (PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            System.out.println("\nID\tCourse Name\tDuration\tFees");
            System.out.println("--------------------------------------------------");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + "\t" +
                                   rs.getString("coursename") + "\t" +
                                   rs.getString("duration") + "\t" +
                                   rs.getDouble("fees"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

public class CourseApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DBOperations db = new DBOperations();

        db.connect();

        while (true) {
            System.out.println("\n=== Course Management ===");
            System.out.println("1. Insert Record");
            System.out.println("2. Update Record");
            System.out.println("3. Delete Record");
            System.out.println("4. View Records");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter course name: ");
                    String cname = sc.nextLine();
                    System.out.print("Enter duration: ");
                    String dur = sc.nextLine();
                    System.out.print("Enter fees: ");
                    double fees = sc.nextDouble();
                    db.insertRecord(cname, dur, fees);
                    break;
                case 2:
                    System.out.print("Enter course ID to update: ");
                    int uid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter course name: ");
                    String ucname = sc.nextLine();
                    System.out.print("Enter duration: ");
                    String udur = sc.nextLine();
                    System.out.print("Enter fees: ");
                    double ufees = sc.nextDouble();
                    db.updateRecord(uid, ucname, udur, ufees);
                    break;
                case 3:
                    System.out.print("Enter course ID to delete: ");
                    int did = sc.nextInt();
                    db.deleteRecord(did);
                    break;
                case 4:
                    db.viewRecords();
                    break;
                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
