package JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Create_And_Insert_Student {

    public static void main(String[] args) {

        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/college", "root", "Subrat@2003");

            Statement st = con.createStatement();

            String insert = "INSERT INTO student (name, branch, percentage, semester, year_of_passing) VALUES "
                    + "('Rahul', 'CSE', 75, 7, 2024),"
                    + "('Amit', 'EC', 68, 7, 2023),"
                    + "('Neha', 'Civil', 72, 6, 2024)";

            st.executeUpdate(insert);
            System.out.println("Records inserted successfully");

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
