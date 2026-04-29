import java.sql.*;
import java.util.Scanner;

public class AddRecordShek {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/javadb";
        String user = "root";
        String password = "";

        Scanner scanner = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(url, user, password);

           
            String selectQuery = "SELECT studentid, lname, fname, mi FROM student";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(selectQuery);

            System.out.println("Existing Students in the database:");

            while (rs.next()) {
                String id = rs.getString("studentid");
                String lname = rs.getString("lname");
                String fname = rs.getString("fname");
                String mi = rs.getString("mi");

                System.out.println("Student ID: " + id +
                        ", Last Name: " + lname +
                        ", First Name: " + fname +
                        ", MI: " + mi);
            }

            rs.close();
            stmt.close();

           
            System.out.println("\nAdd a new student to the database.");

            System.out.print("Enter Student ID: ");
            String newID = scanner.nextLine();

            System.out.print("Enter Last Name: ");
            String lname = scanner.nextLine();

            System.out.print("Enter First Name: ");
            String fname = scanner.nextLine();

            System.out.print("Enter Middle Initial: ");
            String mi = scanner.nextLine();

            String insertQuery = "INSERT INTO students (studentid, lname, fname, mi) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(insertQuery);

            ps.setString(1, newID);
            ps.setString(2, lname);
            ps.setString(3, fname);
            ps.setString(4, mi);

            ps.executeUpdate();

            System.out.println("\nSuccessfully added the student: " +
                    newID + ", " + lname + ", " + fname + " " + mi);

            ps.close();
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        scanner.close();
    }
}