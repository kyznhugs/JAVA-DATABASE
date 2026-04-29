import java.sql.*;
import java.util.Scanner;

public class AddRecordOptimizeShek {

    static final String URL = "jdbc:mysql://localhost:3306/javadb";
    static final String USER = "root";
    static final String PASS = "";

    public static void main(String[] args) {

        try (
            Connection conn = DriverManager.getConnection(URL, USER, PASS);
            Scanner sc = new Scanner(System.in)
        ) {

            Class.forName("com.mysql.cj.jdbc.Driver");

            String selectQuery = "SELECT studentid, lname, fname, mi FROM students";

            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(selectQuery)) {

                System.out.println("Existing Students in the database:");

                while (rs.next()) {
                    System.out.println("Student ID: " + rs.getString("studentid") +
                            ", Last Name: " + rs.getString("lname") +
                            ", First Name: " + rs.getString("fname") +
                            ", MI: " + rs.getString("mi"));
                }
            }

            System.out.println("\nAdd a new student to the database.");

            System.out.print("Enter Student ID: ");
            String id = sc.nextLine();

            System.out.print("Enter Last Name: ");
            String lname = sc.nextLine();

            System.out.print("Enter First Name: ");
            String fname = sc.nextLine();

            System.out.print("Enter Middle Initial: ");
            String mi = sc.nextLine();

            String insertQuery = "INSERT INTO students (studentid, lname, fname, mi) VALUES (?, ?, ?, ?)";

            try (PreparedStatement ps = conn.prepareStatement(insertQuery)) {
                ps.setString(1, id);
                ps.setString(2, lname);
                ps.setString(3, fname);
                ps.setString(4, mi);
                ps.executeUpdate();
            }

            System.out.println("\nSuccessfully added the student: " +
                    id + ", " + lname + ", " + fname + " " + mi);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}