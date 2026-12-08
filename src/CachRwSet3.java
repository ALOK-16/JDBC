import javax.sql.rowset.CachedRowSet;
import javax.sql.rowset.RowSetFactory;
import javax.sql.rowset.RowSetProvider;
import java.sql.DriverManager;
import java.util.Scanner;
import java.sql.Connection;

public class CachRwSet3 {
    public static void main(String[] args) throws Exception {
        RowSetFactory rsf = RowSetProvider.newFactory();
        CachedRowSet crs = rsf.createCachedRowSet();
        crs.setUrl("jdbc:mysql://127.0.0.1:3306/EMPLOYEE_DETAILS");
        crs.setUsername("root");
        crs.setPassword("HARENDRA@5");
        crs.setCommand("SELECT * FROM EMPLOYEE");
        crs.execute();
        while (crs.next()) {
            float esal=20000;
            if (crs.getFloat(3) == 22000) {
                crs.updateFloat(3, esal);
                crs.updateRow();
            }

        }
        Connection con= DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/EMPLOYEE_DETAILS","root","HARENDRA@5");
        con.setAutoCommit(false);
     //   crs.setTransactionIsolation(Connection.TRANSACTION_READ_COMMITTED);
        crs.acceptChanges(con);
        System.out.println("ROW UPDATED SUCCESSFULLY");
        crs.close();
    }
}