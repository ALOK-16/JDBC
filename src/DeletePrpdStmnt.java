import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class DeletePrpdStmnt
{
    public static void main(String[] args) throws Exception
    {
        String SqlQuery="DELETE FROM EMPLOYEE WHERE ENAME=?";
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/EMPLOYEE_DETAILS", "root", "HARENDRA@5");
        PreparedStatement pst=con.prepareStatement(SqlQuery);
        pst.setString(1,"ABHISHEKH SHUKLA");
       int UpdateCount= pst.executeUpdate();
        System.out.println("NUMBER OF RECORD DELETED IS :"+UpdateCount);
        System.out.println("REUSING PREPARED STATEMENT TO DELETE ONE MORE RECORD");
        pst.setString(1,"SAHIL SHAIKH");
        UpdateCount=pst.executeUpdate();
        System.out.println("NUMBER OF RECORD DELETED IS :"+UpdateCount);
    }
}
