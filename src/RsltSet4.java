import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class RsltSet4 {
    public static void main(String[] args) throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/EMPLOYEE_DETAILS", "root", "HARENDRA@5");
        Statement st = con.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_UPDATABLE);
        ResultSet rs = st.executeQuery("SELECT * FROM EMPLOYEE");
        rs.last();
        rs.deleteRow();
        //  rs.first();
        //   rs.deleteRow();
        //   rs.absolute(-2);
        //    rs.deleteRow();
        System.out.println("ROW DELETED SUCCESSFULLY");
    }
}
