import javax.sql.rowset.JdbcRowSet;
import javax.sql.rowset.RowSetFactory;
import javax.sql.rowset.RowSetProvider;
import javax.sql.rowset.WebRowSet;
import java.sql.Connection;
import java.sql.DriverManager;

public class RwSet1
{
    public static void main(String[] args) throws Exception
    {
        RowSetFactory rsf= RowSetProvider.newFactory();
        JdbcRowSet jrs= rsf.createJdbcRowSet();
        jrs.setUrl("jdbc:mysql://127.0.0.1:3306/EMPLOYEE_DETAILS");
        jrs.setUsername("root");
        jrs.setPassword("HARENDRA@5");
        jrs.setCommand("SELECT * FROM EMPLOYEE");
        jrs.execute();
        System.out.println("EMPLOYEE DETAIL IN FORWARD DIRECTION");
        while (jrs.next())
        {
            System.out.println(jrs.getInt(1)+"\t"+jrs.getString(2)+"\t"+jrs.getInt(3)+"\t"+jrs.getString(4));
        }
        System.out.println("\n");
        System.out.println("EMPLOYEE DETAIL IN BACKWARD DIRECTION");
        while (jrs.previous())
        {
            System.out.println(jrs.getInt(1)+"\t"+jrs.getString(2)+"\t"+jrs.getInt(3)+"\t"+jrs.getString(4));
        }
        System.out.println("\n");
        System.out.println("ACCESSING RANDOMLY");
jrs.absolute(3);
        System.out.println(jrs.getInt(1)+"\t"+jrs.getString(2)+"\t"+jrs.getInt(3)+"\t"+jrs.getString(4));
    }
}
