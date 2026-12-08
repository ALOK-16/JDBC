import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class DatePrpdstmnt
{
    public static void main(String[] args) throws Exception
    {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/EMPLOYEE_DETAILS", "root", "HARENDRA@5");
        Scanner sc = new Scanner(System.in);
        PreparedStatement pst = con.prepareStatement("INSERT INTO USER(NAME,DOB) VALUES(?,?)");
        System.out.println("ENTER YOUR NAME :");
        String name=sc.next();
        System.out.println("ENTER YOUR DATE OF BIRTH [YYYY-MM-DD] :");
        String dob=sc.next();
      Date sqldate= java.sql.Date.valueOf(dob);
        pst.setString(1,name);
        pst.setString(2,dob);
        int UpdateCount=pst.executeUpdate();

    }
}
