import java.sql.*;
import java.util.Scanner;

public class SelectQuery {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/EMPLOYEE_DETAILS", "root", "HARENDRA@5");
        Statement st = con.createStatement();
      //  System.out.println("ENTER THE STATE: ");
       // String city = sc.nextLine();
      // String sql = String.format("SELECT * FROM EMPLOYEE WHERE EADDRESS='%s'", city);
        String sql=String.format("SELECT ENAME,EADDRESS FROM EMPLOYEE");
        //  String sql=String.format("SELECT * FROM EMPLOYEE ORDER BY ESALARY DESC");
        boolean flag = false;
        ResultSet rs = st.executeQuery(sql);
         // ResultSetMetaData metaData = rs.getMetaData();  //--------> METADATA
          //System.out.println(  metaData.getColumnClassName(2));
       // System.out.println(rs);
        while (rs.next()) {
            flag = true;
         //   System.out.println(rs.getInt(1) + "\t" + rs.getString(2) + "\t" + rs.getDouble(3) + "\t" + rs.getString(4));
            System.out.println(rs.getString(1)+rs.getString(2));
        }
        if (!flag)
        {
            System.out.println("NO MATCHED RESULT FOUND");
        }

    }
}
