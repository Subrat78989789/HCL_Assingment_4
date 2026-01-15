package JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Delete_Civil_2024 {

    public static void main(String[] args) {

        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/college", "root", "Subrat@2003");

            Statement st = con.createStatement();

            String delete = "DELETE FROM student WHERE year_of_passing = 2024 AND branch = 'Civil'";
            int rows = st.executeUpdate(delete);

            System.out.println(rows + " record(s) deleted");

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
