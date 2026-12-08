import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;
public class Aggregate
{
    public static void main(String[] args) throws Exception
    {
        Scanner sc=new Scanner(System.in);
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/EMPLOYEE_DETAILS", "root", "HARENDRA@5");
        Statement st = con.createStatement();
       int num=sc.nextInt();
      //  String SqlQuery=("SELECT COUNT(*) FROM EMPLOYEE");
      //  String SqlQuery=("SELECT MAX(ESALARY) FROM EMPLOYEE");
        // String SqlQuery=("SELECT MIN(ESALARY) FROM EMPLOYEE");
      String SqlQuery=String.format("SELECT ENAME,ESALARY FROM EMPLOYEE ORDER BY ESALARY DESC LIMIT 1 OFFSET %d",num-1);
     //   String SqlQuery=String.format("SELECT * FROM (SELECT *,DENSE_RANK() OVER(ORDER BY ESALARY DESC) AS DENSE_RANK FROM EMPLOYEE) T WHERE DENSE_RANK=%d",num);
        ResultSet rs= st.executeQuery(SqlQuery);
        while (rs.next())
        {
            System.out.println(rs.getString(1)+rs.getInt(2));
        }
    }
}
