import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.text.SimpleDateFormat;
import java.util.Scanner;

public class DatePrpdStmnt1
{
    public static void main(String[] args) throws Exception
    {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/EMPLOYEE_DETAILS", "root", "HARENDRA@5");
        Scanner sc = new Scanner(System.in);
        PreparedStatement pst = con.prepareStatement("INSERT INTO USER(NAME,DOB) VALUES(?,?)");
        System.out.println("ENTER YOUR NAME :");
        String name=sc.next();
        System.out.println("ENTER YOUR DATE OF BIRTH [DD-MM-YYYY] :");
        String dob=sc.next();
        SimpleDateFormat sdf=new SimpleDateFormat("dd-MM-yyyy");
        java.util.Date udate=sdf.parse(dob);
        long l=udate.getTime();
        java.sql.Date sdate= new java.sql.Date(l);
        pst.setString(1,name);
        pst.setDate(2,sdate);
        pst.executeUpdate();

    }
}
