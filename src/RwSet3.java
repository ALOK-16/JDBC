import javax.sql.rowset.JdbcRowSet;
import javax.sql.rowset.RowSetFactory;
import javax.sql.rowset.RowSetProvider;

public class RwSet3
{
    public static void main(String[] args) throws Exception
    {
        RowSetFactory rfs=RowSetProvider.newFactory();
        JdbcRowSet jrs=rfs.createJdbcRowSet();
        jrs.setUrl("jdbc:mysql://127.0.0.1:3306/EMPLOYEE_DETAILS");
        jrs.setUsername("root");
        jrs.setPassword("HARENDRA@5");
        jrs.setCommand("SELECT * FROM EMPLOYEE");
        jrs.execute();
        while (jrs.next())
        {
            float esal=jrs.getFloat(3);
            if (esal==20000)
            {
                    float new_esal=esal+2000;
                jrs.updateFloat(3,new_esal);
                jrs.updateRow();
                System.out.println("RECORDS UPDATED SUCCESSFULLY");
            }
        }
        jrs.close();

    }
}
