import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class RetriveDate
{
    public static void main(String[] args) throws Exception
    {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/EMPLOYEE_DETAILS", "root", "HARENDRA@5");
        PreparedStatement pst = con.prepareStatement("SELECT * FROM USER");
        ResultSet rs= pst.executeQuery();
       // SimpleDateFormat sdf=new SimpleDateFormat("dd-MM-yyyy");
        while (rs.next())
        {
            String name=rs.getString(1);
           java.sql.Date sdate= rs.getDate(2);
          //  String S=sdf.format(sdate);
            System.out.println(name+"   "+sdate);
          //  System.out.println(name+"   "+S);
        }
    }
}
