import java.sql.*;
public class ParameterMtaData
{
    public static void main(String[] args) throws Exception
    {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/EMPLOYEE_DETAILS", "root", "HARENDRA@5");
        Statement st = con.createStatement();
        PreparedStatement pst= con.prepareStatement("INSERT INTO EMPLOYEE(ENAME,ESALARY,EADDRESS) VALUES(?,?,?)");
        ParameterMetaData pmd= pst.getParameterMetaData();
        int count=pmd.getParameterCount();
        for (int i=1;i<=count;i++)
        {
            System.out.println("PARAMETER NUMBER :"+i);
            System.out.println("PARAMETER MODE :"+pmd.getParameterMode(i));
         //   System.out.println("PARAMETER TYPE :"+pmd.getParameterType(i));
          //  System.out.println("PARAMETER PRECISION :"+pmd.getPrecision(i));
         //   System.out.println("PARAMETER SCALE :"+pmd.getScale(i));
         //   System.out.println("PARAMETER ISSIGNED :"+pmd.isSigned(i));
          //  System.out.println("PARAMETER ISNULLABLE :"+pmd.isNullable(i));
        }
        con.close();
    }
}
