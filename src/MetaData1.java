import java.sql.*;

public class MetaData1
{
    public static void main(String[] args) throws Exception
    {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/EMPLOYEE_DETAILS", "root", "HARENDRA@5");
        Statement st = con.createStatement();
        DatabaseMetaData dbmd=con.getMetaData();
        ResultSet rs=st.executeQuery("SELECT * FROM EMPLOYEE");
        ResultSetMetaData rsmd=rs.getMetaData();
        int count=rsmd.getColumnCount();
        for (int i=1;i<=count;i++)
        {
            System.out.println("COLUMN NUMBER :"+i);
            System.out.println("COLUMN NAME :"+rsmd.getColumnName(i));
            System.out.println("COLUMN TYPE :"+rsmd.getColumnType(i));
            System.out.println("COLUMN SIZE :"+rsmd.getColumnDisplaySize(i));
        }
        con.close();
    }
}
