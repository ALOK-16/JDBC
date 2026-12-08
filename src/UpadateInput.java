import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class UpadateInput
{
    public static void main(String[] args) throws Exception{
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/EMPLOYEE_DETAILS", "root", "HARENDRA@5");
        Statement st = con.createStatement();
      int UpdateCount = st.executeUpdate("UPDATE EMPLOYEE SET EADDRESS='UTTAR PRADESH' WHERE ENAME='ABHISHEKH' ");
        System.out.println("THE NUMBER OF ROW UPDATED IS:"+UpdateCount);
        con.close();
    }
}
