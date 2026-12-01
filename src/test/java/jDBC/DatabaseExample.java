package jDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseExample {
    public static void main(String[] args) throws SQLException {
        // 1. Database credentials & URL
        String url = "jdbc:mysql://localhost:3306/learning";
        String user = "root";
        String password = "Hbrb$ot73";

      /*  String query = "SELECT id, enames, city FROM emp WHERE id = ?";

        // 2. Establish connection using try-with-resources (auto-closes)
        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            System.out.println("Connected to the database successfully!");

            // 3. Set parameters and execute query
            pstmt.setInt(1, 101);
          
            ResultSet rs = pstmt.executeQuery();

            // 4. Process the results
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("enames");
                String email = rs.getString("city");
                System.out.println(id + " | " + name + " | " + email);
            }

            System.out.println("done!!");
        } catch (SQLException e) {
            System.err.println("Database connection error: " + e.getMessage());
            e.printStackTrace();
        }
        */
        
        String query = "select enames from  employees where id=4 ";
        
        Connection con = DriverManager.getConnection(url, user, password);
        Statement statement = con.createStatement();
        ResultSet res = statement.executeQuery(query);
        res.next();
        String data=res.getString(1);
        System.out.println(data);
        con.close();
        
        
    }
}

