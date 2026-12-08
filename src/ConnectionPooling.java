import com.mysql.cj.jdbc.MysqlConnectionPoolDataSource;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.concurrent.Callable;

import static com.mysql.cj.jdbc.MysqlConnectionPoolDataSource.*;

public class ConnectionPooling
{
    public static void main(String[] args) throws Exception
    {
        MysqlConnectionPoolDataSource ds=new MysqlConnectionPoolDataSource();
        ds.setURL("jdbc:mysql://127.0.0.1:3306/EMPLOYEE_DETAILS");
        ds.setUser("root");
        ds.setPassword("HARENDRA@5");
        Connection con=ds.getConnection();
        Statement st=con.createStatement();
        ResultSet rs= st.executeQuery("SELECT * FROM EMPLOYEE");
        while (rs.next())
        {
            System.out.println(rs.getInt(1)+"\t"+rs.getString(2)+"\t"+rs.getInt(3)+"\t"+rs.getString(4));
        }
    }
}
