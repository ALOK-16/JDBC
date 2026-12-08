import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class RsltSet3
{
    public static void main(String[] args) throws Exception
    {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/EMPLOYEE_DETAILS", "root", "HARENDRA@5");
        Statement st = con.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_UPDATABLE);
        ResultSet rs = st.executeQuery("SELECT * FROM EMPLOYEE");
        System.out.println("RECORD BEFORE UPDATION");
        while (rs.next())
        {
            System.out.println(rs.getInt(1) + "\t" + rs.getString(2) + "\t" + rs.getInt(3) + "\t" + rs.getString(4));
        }
        System.out.println("APPLICATION IS GOING TO PAUSING STATE ,PLEASE UPDATE DATABASE");
        System.in.read();
        rs.beforeFirst();
        System.out.println("RECORD AFTER UPDATION");
        while (rs.next())
        {
           rs.refreshRow();
            System.out.println(rs.getInt(1) + "\t" + rs.getString(2) + "\t" + rs.getInt(3) + "\t" + rs.getString(4));
        }

    }
}
