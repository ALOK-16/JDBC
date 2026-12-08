import java.sql.*;
import java.util.*;
 public class TestDriver {
    public static void main(String[] args) throws Exception
    {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/WINE_SHOP","root","HARENDRA@5");
        Statement st= con.createStatement();
        ResultSet rs= st.executeQuery("select * from SELLINGS");
        while (rs.next())
        {
            System.out.println(rs.getString(1)+"  "+rs.getString(2)+"  "+rs.getInt(3)+"  "+rs.getInt(4));
        }
        con.close();
    }
}

