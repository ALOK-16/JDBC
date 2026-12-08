import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Types;

public class Storedprcdr
{
    public static void main(String[] args) throws Exception
    {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/EMPLOYEE_DETAILS", "root", "HARENDRA@5");
        CallableStatement cst= con.prepareCall("{call pro(?,?,?)}");
        cst.setInt(1,100);
        cst.setInt(2,200);
        cst.registerOutParameter(3, Types.INTEGER);
       cst.execute();
      int result =cst.getInt(3);
        System.out.println("RESULT :"+result);
        con.close();
    }
}
