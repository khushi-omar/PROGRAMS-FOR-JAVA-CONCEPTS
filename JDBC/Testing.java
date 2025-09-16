package JDBC;

import java.sql.*;

public class Testing {
    public static void main(String[] args) {
        // DB connection details
        String url = "jdbc:mysql://localhost:3306/testdb"; // make sure testdb exists
        String user = "root";
        String password = "your_password";

        try {
            // 1. Load MySQL Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. Connect
            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("✅ Connected to Database!");

            // 3. Create Statement
            Statement stmt = con.createStatement();

            // 4. Create table (if not exists)
            String createTable = "CREATE TABLE IF NOT EXISTS students (" +
                                 "id INT PRIMARY KEY, " +
                                 "name VARCHAR(50), " +
                                 "age INT)";
            stmt.executeUpdate(createTable);
            System.out.println("✅ Table created (or already exists)");

            // 5. Insert sample values
            String insert = "INSERT INTO students (id, name, age) VALUES " +
                            "(1, 'Khushi', 20), " +
                            "(2, 'Charvi', 21) " +
                            "ON DUPLICATE KEY UPDATE name=VALUES(name), age=VALUES(age)";
            stmt.executeUpdate(insert);
            System.out.println("✅ Sample data inserted");

            // 6. Select values
            ResultSet rs = stmt.executeQuery("SELECT * FROM students");

            System.out.println("\n🎓 Student Records:");
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                int age = rs.getInt("age");
                System.out.println(id + " | " + name + " | " + age);
            }

            // 7. Close
            rs.close();
            stmt.close();
            con.close();
            System.out.println("\n✅ Done!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
