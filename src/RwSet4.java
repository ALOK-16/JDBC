import javax.sql.rowset.JdbcRowSet;
import javax.sql.rowset.RowSetFactory;
import javax.sql.rowset.RowSetProvider;

public class RwSet4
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
        while (jrs.next())
        {
            if (jrs.getInt(3)==15000)
            {
                jrs.deleteRow();
                System.out.println("ROW DELETED SUCCESSFULLY");

            }
        }
        jrs.close();
    }
}
