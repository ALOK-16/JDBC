import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.Scanner;

public class DynamicUpdate
{
    public static void main(String[] args) throws Exception
    {
        Scanner sc=new Scanner(System.in);
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/EMPLOYEE_DETAILS", "root", "HARENDRA@5");
        Statement st = con.createStatement();
        System.out.println("ENTER INCREMENT AMOUNT");
        double salary=sc.nextDouble();
        System.out.println("ENTER SALARY RANGE");
        double salrange=sc.nextDouble();
        String sqlquery=String.format("UPDATE EMPLOYEE SET ESALARY=ESALARY+%f WHERE ESALARY<%f",salary,salrange);
        int rs=st.executeUpdate(sqlquery);
        System.out.println("THE NUMBERS OF ROWS UPDATED"+ rs);
        con.close();
    }
}
