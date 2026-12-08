import java.sql.*;

public class MetaData
{
    public static void main(String[] args) throws Exception
    {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/EMPLOYEE_DETAILS", "root", "HARENDRA@5");
        int count=0;
        Statement st = con.createStatement();
        DatabaseMetaData dbmd= con.getMetaData();
        String catalog=null;
        String schemapattern=null;
        String tablename=null;
        String[] types=null;
        ResultSet rs=dbmd.getTables(catalog,schemapattern,tablename,types);
        while (rs.next())
        {
            count++;
            System.out.println(rs.getString(3));
        }
        System.out.println("THE NUMBER OF TABLES PRESENT IS :"+count);
        con.close();
    }
}
