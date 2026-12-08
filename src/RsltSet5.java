import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class RsltSet5
{
    public static void main(String[] args) throws Exception
    {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/EMPLOYEE_DETAILS", "root", "HARENDRA@5");
        Statement st = con.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_UPDATABLE);
        ResultSet rs = st.executeQuery("SELECT * FROM EMPLOYEE");
        rs.moveToInsertRow();//CREATES AN EMPTY ROW
        rs.updateInt(1,28);
        rs.updateString(2,"RIYA SHUKLA");
        rs.updateInt(3,15000);
        rs.updateString(4,"UTTAR PRADESH");
        rs.insertRow();
        con.close();
    }
}
