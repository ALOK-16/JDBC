import java.sql.*;
public class DropTable {
    public static void main(String[] args) throws Exception{
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/EMPLOYEE_DETAILS", "root", "HARENDRA@5");
        Statement st = con.createStatement();
        st.executeUpdate("DROP TABLE EMPLOYEE ");
        System.out.println("TABLE DROP SUCCESSFULLY");
        con.close();
    }
}