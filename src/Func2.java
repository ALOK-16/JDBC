import java.lang.reflect.Type;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Types;

public class Func2
{
    public static void main(String[] args) throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/EMPLOYEE_DETAILS", "root", "HARENDRA@5");
        CallableStatement cst = con.prepareCall("{?=call GET_EMP_DETAILS(?,?)}");
        cst.setInt(2, 1);
        cst.setInt(3, 20);
        cst.registerOutParameter(1, Types.LONGNVARCHAR);
        cst.execute();
        String Employeedetails = cst.getNString(1);
        System.out.println(Employeedetails);
    }
}
