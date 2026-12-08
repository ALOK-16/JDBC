import java.sql.*;

public class StoredPrcdr1
{
    public static void main(String[] args)throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/EMPLOYEE_DETAILS", "root", "HARENDRA@5");
        CallableStatement cst = con.prepareCall("{call EMP(?)}");
        cst.setString(1, "SAHIL SHAIKH");
// Execute and get ResultSet
        ResultSet rs = cst.executeQuery();
        while (rs.next()) {
            System.out.println(rs.getInt("ENO") + "\t" + rs.getString("ENAME") + "\t" + rs.getDouble("ESALARY"));
        }

    }
}
