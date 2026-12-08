import javax.sql.rowset.CachedRowSet;
import javax.sql.rowset.RowSetFactory;
import javax.sql.rowset.RowSetProvider;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Scanner;

public class CachRwSet2
{
    public static void main(String[] args) throws Exception
    {
        RowSetFactory rsf = RowSetProvider.newFactory();
        CachedRowSet crs = rsf.createCachedRowSet();
        crs.setUrl("jdbc:mysql://127.0.0.1:3306/EMPLOYEE_DETAILS");
        crs.setUsername("root");
        crs.setPassword("HARENDRA@5");
        crs.setCommand("SELECT * FROM EMPLOYEE");
        crs.execute();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("EMPLOYEE NAME :");
            String name = sc.nextLine();
            System.out.println("EMPLOYEE SALARY :");
            int salary = sc.nextInt();
            sc.nextLine();
            System.out.println("EMPLOYEE ADDRESS :");
            String address = sc.nextLine();
            crs.moveToInsertRow();
            crs.updateString(2, name);
            crs.updateFloat(3, salary);
            crs.updateString(4, address);
            crs.insertRow();
            crs.moveToCurrentRow();
            System.out.println("EMPLOYEE RECORD INSERTED SUCCESSFULLY");
            System.out.println("DO YOU WANT TO INSERT ONE MORE RECORD[YES/NO] ");
            String option = sc.nextLine();
            if (option.equalsIgnoreCase("NO"))
            {
                break;
            }
        }
        Connection con= DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/EMPLOYEE_DETAILS","root","HARENDRA@5");
        con.setAutoCommit(false);
        crs.acceptChanges(con);
        crs.close();
    }
}
