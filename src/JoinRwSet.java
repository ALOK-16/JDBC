
import javax.sql.rowset.CachedRowSet;
import javax.sql.rowset.JoinRowSet;
import javax.sql.rowset.RowSetFactory;
import javax.sql.rowset.RowSetProvider;
import java.io.FileWriter;
import java.sql.Connection;
import java.sql.DriverManager;

public class JoinRwSet {
    public static void main(String[] args) throws Exception {
        //  Connection con= DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/EMPLOYEE_DETAILS","root","HARENDRA@5");
        Connection con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/IG_CLONE", "root", "HARENDRA@5");
        RowSetFactory rsf = RowSetProvider.newFactory();
        CachedRowSet crs1 = rsf.createCachedRowSet();
        crs1.setCommand("SELECT * FROM USERS");
        crs1.execute(con);
        CachedRowSet crs2 = rsf.createCachedRowSet();
        crs2.setCommand("SELECT * FROM photos");
        crs2.execute(con);
        JoinRowSet jrs = rsf.createJoinRowSet();
        jrs.addRowSet(crs1, 1);
        jrs.addRowSet(crs2, 1);
        //    FileWriter fw=new FileWriter("USER_PHOTO_DETAILS.xml");
        //     jrs.writeXml(fw);
        while (jrs.next()) {
            System.out.println(jrs.getInt(1) + "\t" + jrs.getString(2) + "\t" + jrs.getTimestamp(3) + "\t" + jrs.getString(4) + "\t" + jrs.getInt(5) + "\t" + jrs.getTimestamp(6));

        }
        con.close();
    }
}
