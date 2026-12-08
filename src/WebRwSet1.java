import javax.sql.rowset.RowSetFactory;
import javax.sql.rowset.RowSetProvider;
import javax.sql.rowset.WebRowSet;
import java.io.FileReader;
import java.sql.Connection;
import java.sql.DriverManager;

public class WebRwSet1
{
    public static void main(String[] args) throws Exception
    {
        Connection con= DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/EMPLOYEE_DETAILS","root","HARENDRA@5");
        con.setAutoCommit(false);
        RowSetFactory rsf= RowSetProvider.newFactory();
        WebRowSet wrs=rsf.createWebRowSet();
        wrs.setCommand("SELECT * FROM EMPLOYEE");
        wrs.execute(con);
        FileReader fr=new FileReader("emp.xml");
      wrs.readXml(fr);
      wrs.moveToCurrentRow();
      wrs.acceptChanges();
        System.out.println("EMP DATA INSERTED SUCCESSFULLY ");
        fr.close();

    }
}
