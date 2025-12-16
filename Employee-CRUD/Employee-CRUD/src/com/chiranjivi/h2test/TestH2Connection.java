package com.chiranjivi.h2test;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
public class TestH2Connection {

    public static void main(String[] args) {
        Connection connection = null;
        Statement stmt = null;

        try {
            // Load the H2 JDBC Driver
            Class.forName("org.h2.Driver");

            // Connect to H2 Database
            // Example URLs:
            // In-memory: jdbc:h2:mem:testdb
            // File-based: jdbc:h2:~/test
            String url = "jdbc:h2:~/test"; // change if needed
            String user = "sa";
            String password = "";

            connection = DriverManager.getConnection(url, user, password);
            System.out.println(" H2 Database connected successfully!");

            // Optional: Run a simple test query
            stmt = connection.createStatement();
            stmt.execute("CREATE TABLE IF NOT EXISTS TEST(ID INT PRIMARY KEY, NAME VARCHAR(255));");
            stmt.execute("INSERT INTO TEST VALUES(1, 'Hello H2!');");

            ResultSet rs = stmt.executeQuery("SELECT * FROM TEST;");
            while (rs.next()) {
                System.out.println("Data: ID=" + rs.getInt("ID") + ", NAME=" + rs.getString("NAME"));
            }

            rs.close();
            stmt.close();
            connection.close();

            System.out.println(" Connection test completed successfully.");

        } catch (Exception e) {
            System.err.println(" Error connecting to H2 Database:");
            e.printStackTrace();
        }
    }

}

