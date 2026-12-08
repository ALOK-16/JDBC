import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.Scanner;

public class TransactionManagement
{
    public static void main(String[] args) throws Exception
    {
        Scanner sc=new Scanner(System.in);
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/EMPLOYEE_DETAILS", "root", "HARENDRA@5");
        con.setAutoCommit(false);
        System.out.println("TRANSACTION BEGINS");
        Statement st= con.createStatement();
        st.executeUpdate("UPDATE EMPLOYEE SET ESALARY=ESALARY-5000 WHERE ENAME='NITESH SHUKLA'");
        st.executeUpdate("UPDATE EMPLOYEE SET ESALARY=ESALARY+5000 WHERE ENAME='HARSH GUPTA'");
        System.out.println("DO  YOU WANT TO CONFIRM THIS TRANSACTION [YES/NO] :");
        String option=sc.next();
        if (option.equalsIgnoreCase("YES"))
        {
            con.commit();
            System.out.println("TRANSACTION COMPLETED");
        }
        else
        {
            con.rollback();
            System.out.println("TRANSACTION FAILED");
        }

    }
}
