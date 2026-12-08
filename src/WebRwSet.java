import javax.sql.rowset.RowSetFactory;
import javax.sql.rowset.RowSetProvider;
import javax.sql.rowset.WebRowSet;
import java.io.FileWriter;

public class WebRwSet
{
    public static void main(String[] args) throws Exception
    {
        RowSetFactory rsf= RowSetProvider.newFactory();
        WebRowSet wrs=rsf.createWebRowSet();
        wrs.setUrl("jdbc:mysql://127.0.0.1:3306/EMPLOYEE_DETAILS");
        wrs.setUsername("root");
        wrs.setPassword("HARENDRA@5");
        wrs.setCommand("SELECT * FROM EMPLOYEE");
        wrs.execute();
        FileWriter fw=new FileWriter("emp.xml");
        wrs.writeXml(fw);
        System.out.println("EMPLOYEE DATA PUBLISHED TO emp.xml");
        fw.close();
    }
}
