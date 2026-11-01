import java.sql.*;

public class TestMySQL {
    public static void main(String[] args) {

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/testdb",
                "root",
                "yourpassword"
            );

            System.out.println("Database Connected Successfully");

            Statement stmt = con.createStatement();

            // 🔴 INSERT QUERY (THIS WAS MISSING)
            int rows = stmt.executeUpdate(
                "INSERT INTO students (name, age, branch) VALUES ('Teja', 21, 'CSE')"
            );

            System.out.println("Rows inserted: " + rows);

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
