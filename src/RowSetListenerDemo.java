import javax.sql.RowSet;
import javax.sql.RowSetEvent;
import javax.sql.RowSetListener;
import javax.sql.rowset.FilteredRowSet;
import javax.sql.rowset.JdbcRowSet;
import javax.sql.rowset.RowSetFactory;
import javax.sql.rowset.RowSetProvider;

class RowSetListenerImp implements RowSetListener
{
    @Override
    public void rowSetChanged(RowSetEvent event)
    {
        System.out.println("ROWSET CHANGED");
    }

    @Override
    public void rowChanged(RowSetEvent event)
    {
        System.out.println("ROW CHANGED");
    }

    @Override
    public void cursorMoved(RowSetEvent event)
    {
        System.out.println("CURSOR MOVED");
    }
}
public class RowSetListenerDemo
{
    public static void main(String[] args) throws Exception
    {
        RowSetFactory rsf = RowSetProvider.newFactory();
        JdbcRowSet jrs = rsf.createJdbcRowSet();
        jrs.setUrl("jdbc:mysql://127.0.0.1:3306/EMPLOYEE_DETAILS");
        jrs.setUsername("root");
        jrs.setPassword("HARENDRA@5");
        jrs.setCommand("SELECT * FROM EMPLOYEE");
        jrs.addRowSetListener(new RowSetListenerImp());
        jrs.execute();
        while (jrs.next())
        {
            System.out.println(jrs.getInt(1)+"\t"+jrs.getString(2)+"\t"+jrs.getFloat(3)+"\t"+jrs.getString(4));
        }
        jrs.moveToInsertRow();
        jrs.updateString(2,"RIYA SHUKLA");
        jrs.updateInt(3,15000);
        jrs.updateString(4,"UTTAR PRADESH");
        jrs.insertRow();
        jrs.close();
    }
}
