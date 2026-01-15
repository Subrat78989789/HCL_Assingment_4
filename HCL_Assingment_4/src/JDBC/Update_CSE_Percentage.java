package JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Update_CSE_Percentage {

    public static void main(String[] args) {

        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/college", "root", "Subrat@2003");

            Statement st = con.createStatement();

            String update = "UPDATE student SET percentage = percentage + (percentage * 0.05) WHERE branch = 'CSE'";
            int rows = st.executeUpdate(update);

            System.out.println(rows + " record(s) updated");

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
