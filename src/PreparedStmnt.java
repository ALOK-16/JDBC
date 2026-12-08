import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class PreparedStmnt
{
    public static void main(String[] args) throws Exception
    {
        String SqlQuery="INSERT INTO EMPLOYEE (ENAME,ESALARY,EADDRESS) VALUES (?,?,?)";
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/EMPLOYEE_DETAILS", "root", "HARENDRA@5");
    PreparedStatement pst = con.prepareStatement(SqlQuery);
    pst.setString(1,"HARENDRA SHUKLA");
    pst.setInt(2,126000);
    pst.setString(3,"UTTAR PRADESH");
    pst.executeUpdate();

    }

}
