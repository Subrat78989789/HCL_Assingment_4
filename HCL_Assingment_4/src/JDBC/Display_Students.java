package JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Display_Students {

    public static void main(String[] args) {

        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/college", "root", "Subrat@2003");

            Statement st = con.createStatement();

            String query = "SELECT * FROM student WHERE semester = 7 AND branch = 'EC'";
            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {
                System.out.println(
                      
                        rs.getString("name") + " " +
                        rs.getString("branch") + " " +
                        rs.getDouble("percentage") + " " +
                        rs.getInt("semester") + " " +
                        rs.getInt("year_of_passing")
                );
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

