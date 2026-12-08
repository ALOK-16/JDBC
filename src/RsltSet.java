import java.sql.*;

public class RsltSet {
    public static void main(String[] args) throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/EMPLOYEE_DETAILS", "root", "HARENDRA@5");
        Statement st = con.createStatement();
      //  ResultSet rs = st.executeQuery("INSERT INTO EMPLOYEE");
      //  ResultSetMetaData rsmd = rs.getMetaData();
        DatabaseMetaData dbmd = con.getMetaData();
        System.out.println(dbmd.supportsResultSetConcurrency(1003,1007));
        System.out.println(dbmd.supportsResultSetConcurrency(1003,1008));
        System.out.println(dbmd.supportsResultSetType(1003));
        System.out.println(dbmd.supportsResultSetType(1005));
        System.out.println(dbmd.supportsResultSetType(1004));
    }
}