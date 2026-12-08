import java.sql.*;

public class RowIdDemo
{
    public static void main(String[] args) throws Exception
    {
        Connection con= DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/EMPLOYEE_DETAILS","root","HARENDRA@5");
        Statement st= con.createStatement();
        ResultSet rs=st.executeQuery("SELECT RowId,ENO,ENAME,ESALARY,EADDRESS");
        while (rs.next())
        {
            RowId id= rs.getRowId(1);
            byte [] b=id.getBytes();
            String rowid=new String(b);
            System.out.println(rowid+"\t"+rs.getInt(2)+"\t"+rs.getString(3)+"\t"+rs.getDouble(4)+"\t"+rs.getString(5));
        }
        con.close();
    }
}
