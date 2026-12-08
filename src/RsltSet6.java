import java.sql.*;

public class RsltSet6
{
    public static void main(String[] args) throws Exception
    {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/EMPLOYEE_DETAILS", "root", "HARENDRA@5");
        Statement st = con.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_UPDATABLE);
        System.out.println(st.getResultSetHoldability());
        DatabaseMetaData dbmd= con.getMetaData();
        if(dbmd.supportsResultSetHoldability(1))
        {
            System.out.println("HOLD_CURSORS_OVER_COMMIT");
        }
        if (dbmd.supportsResultSetHoldability(2))
        {
            System.out.println("CLOSE_CURSORS_AT_COMMIT");
        }
    }
}
