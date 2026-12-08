import javax.sql.rowset.CachedRowSet;
import javax.sql.rowset.RowSetFactory;
import javax.sql.rowset.RowSetProvider;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class CachRwSet {
    public static void main(String[] args) throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/EMPLOYEE_DETAILS", "root", "HARENDRA@5");
        Statement st = con.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_UPDATABLE);
        ResultSet rs = st.executeQuery("SELECT * FROM EMPLOYEE");
        RowSetFactory rsf = RowSetProvider.newFactory();
        CachedRowSet crs = rsf.createCachedRowSet();
        crs.populate(rs);
        con.close();
        //NOW WE CANNOT ACCESS RESULTSET BECAUSE CONNECTION IS CLOSED BUT WE CAN ACCESS CACHED ROWSET
        //   if(rs.next())   //RE:SQLEXCEPTION :OPERATION NOT ALLOWED AFTER RESULTSET CLOSE
        //   {
        //        System.out.println(rs.getInt(1) + "\t" + rs.getString(2) + "\t" + rs.getDouble(3) + "\t" + rs.getString(4));
        //     }
        while (crs.next())
        {
            System.out.println(crs.getInt(1) + "\t" + crs.getString(2) + "\t" + crs.getDouble(3) + "\t" + crs.getString(4));
        }
    }
}

