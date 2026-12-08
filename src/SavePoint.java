import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Savepoint;
import java.sql.Statement;
import java.util.Scanner;

public class SavePoint {
    public static void main(String[] args) throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/EMPLOYEE_DETAILS", "root", "HARENDRA@5");
        Statement st = con.createStatement();
        con.setAutoCommit(false);
        // System.out.println(con.getTransactionIsolation());//METHOD TO GET TRANSACTION ISLOLATION METHOD
        // con.setTransactionIsolation(4);// METHOD TO SET TRANSACTIOPN ISOLATION
        st.executeUpdate("INSERT INTO POLITICIAN(NAME,PARTY) VALUES('NARENDRA MODI','BJP')");
        st.executeUpdate("INSERT INTO POLITICIAN(NAME,PARTY) VALUES('YOGI ADITYANATH','BJP')");
        Savepoint sp = con.setSavepoint();
        st.executeUpdate("INSERT INTO POLITICIAN(NAME,PARTY) VALUES('RAHUL GANDHI','BJP')");
        System.out.println("OOPS.... WRONG ENTRY");
        con.rollback(sp);
        //con.releaseSavepoint(sp);
        System.out.println("OPERATIONS ARE ROLL BACK FROM SAVE POINT");
        con.commit();
        con.close();

    }
}
