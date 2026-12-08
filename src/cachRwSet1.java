import javax.sql.rowset.CachedRowSet;
import javax.sql.rowset.JdbcRowSet;
import javax.sql.rowset.RowSetFactory;
import javax.sql.rowset.RowSetProvider;

public class cachRwSet1
{
    public static void main(String[] args) throws Exception
    {
        RowSetFactory rsf= RowSetProvider.newFactory();
        CachedRowSet crs= rsf.createCachedRowSet();
        crs.setUrl("jdbc:mysql://127.0.0.1:3306/EMPLOYEE_DETAILS");
        crs.setUsername("root");
        crs.setPassword("HARENDRA@5");
        crs.setCommand("SELECT * FROM EMPLOYEE");
        crs.execute();
        System.out.println("DATA IN FORWARD DIRECTION");
        while (crs.next())
        {
            System.out.println(crs.getInt(1)+"\t"+crs.getString(2)+"\t"+crs.getDouble(3)+"\t"+crs.getString(4));
        }
        System.out.println("\n");
        System.out.println("DATA IN BACKWARD DIRECTION");
        while (crs.previous())
        {
            System.out.println(crs.getInt(1)+"\t"+crs.getString(2)+"\t"+crs.getDouble(3)+"\t"+crs.getString(4));
        }
    }
}
