import javax.sql.rowset.JdbcRowSet;
import javax.sql.rowset.RowSetFactory;
import javax.sql.rowset.RowSetProvider;
import java.util.Scanner;

public class RwSet2
{
    public static void main(String[] args) throws Exception
    {
        RowSetFactory rsf= RowSetProvider.newFactory();
        JdbcRowSet jrs=rsf.createJdbcRowSet();
        jrs.setUrl("jdbc:mysql://127.0.0.1:3306/EMPLOYEE_DETAILS");
        jrs.setUsername("root");
        jrs.setPassword("HARENDRA@5");
        jrs.setCommand("SELECT * FROM EMPLOYEE");
        jrs.execute();
        Scanner sc=new Scanner(System.in);
        jrs.moveToInsertRow();
        while (true)
        {
            System.out.println("EMPLOYEE NAME :");
            String name=sc.nextLine();
            System.out.println("EMPLOYEE SALARY :");
            int salary=sc.nextInt();
            sc.nextLine();
            System.out.println("EMPLOYEE ADDRESS :");
            String address=sc.nextLine();
            jrs.updateString(2,name);
            jrs.updateInt(3,salary);
            jrs.updateString(4,address);
            jrs.insertRow();
            System.out.println("EMPLOYEE RECORD INSERTED SUCCESSFULLY");
            System.out.println("DO YOU WANT TO INSERT ONE MORE RECORD[YES/NO] ");
            String option= sc.nextLine();
            if(option.equalsIgnoreCase("NO"))
            {
                break;
            }
        }

    }
}
