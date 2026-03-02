import java.sql.*;
import java.util.Scanner;

public class App {

    static final String DB_URL = "jdbc:mysql://localhost/students";
    static final String USER = "root";
    static final String PASS = "root";

    static Connection connect() throws SQLException {
        return DriverManager.getConnection(DB_URL, USER, PASS);
    }

    // INSERT
    static void insertStudent() {
        try (Connection conn = connect();
             Scanner sc = new Scanner(System.in)) {

            System.out.print("Enter ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter First Name: ");
            String first = sc.nextLine();

            System.out.print("Enter Last Name: ");
            String last = sc.nextLine();

            System.out.print("Enter Age: ");
            int age = sc.nextInt();

            String sql = "INSERT INTO addmission VALUES (?, ?, ?, ?)";

            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setInt(1, id);
            pst.setString(2, first);
            pst.setString(3, last);
            pst.setInt(4, age);

            pst.executeUpdate();
            System.out.println("Student Inserted Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // VIEW
    static void viewStudents() {
        try (Connection conn = connect();
             Statement stmt = conn.createStatement()) {

            ResultSet rs = stmt.executeQuery("SELECT * FROM addmission");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("first") + " | " +
                                rs.getString("last") + " | " +
                                rs.getInt("age"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // UPDATE
    static void updateStudent() {
        try (Connection conn = connect();
             Scanner sc = new Scanner(System.in)) {

            System.out.print("Enter ID to update: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter New First Name: ");
            String first = sc.nextLine();

            String sql = "UPDATE addmission SET first=? WHERE id=?";

            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, first);
            pst.setInt(2, id);

            pst.executeUpdate();
            System.out.println("Student Updated!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE
    static void deleteStudent() {
        try (Connection conn = connect();
             Scanner sc = new Scanner(System.in)) {

            System.out.print("Enter ID to delete: ");
            int id = sc.nextInt();

            String sql = "DELETE FROM addmission WHERE id=?";

            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setInt(1, id);

            pst.executeUpdate();
            System.out.println("Student Deleted!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n==== STUDENT CRUD MENU ====");
            System.out.println("1. Insert Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Choose Option: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    insertStudent();
                    break;
                case 2:
                    viewStudents();
                    break;
                case 3:
                    updateStudent();
                    break;
                case 4:
                    deleteStudent();
                    break;
                case 5:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid Option!");
            }

        } while (choice != 5);

        sc.close();
    }
}