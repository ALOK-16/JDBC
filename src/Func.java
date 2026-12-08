import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Types;

public class Func
{
    public static void main(String[] args) throws Exception
    {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/EMPLOYEE_DETAILS", "root", "HARENDRA@5");
        CallableStatement cst=con.prepareCall("{?=call AVG_SALARY(?,?)}");
        cst.setString(2,"HARENDRA SHUKLA");
        cst.setString(3,"ABHISHEKH SHUKLA");
        cst.registerOutParameter(1, Types.FLOAT);
        cst.execute();
        System.out.println("AVERAGE SALARY :"+cst.getFloat(1));

    }
}
