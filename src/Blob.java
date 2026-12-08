import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Blob
{
    public static void main(String[] args) throws Exception
    {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/EMPLOYEE_DETAILS", "root", "HARENDRA@5");
       //File f=new File("/Alok.jpeg");
      // FileInputStream fis=new FileInputStream(f);
        InputStream fis = Blob.class.getResourceAsStream("/Alok.jpeg");
        PreparedStatement pst=con.prepareStatement("INSERT INTO PERSON(NAME,IMG) VALUES(?,?)");
        pst.setString(1,"ALOK");
        pst.setBinaryStream(2,fis);
       int uc= pst.executeUpdate();
       if(uc==0)
       {
           System.out.println("RECORD NOT INSERTED");
       }
       else
       {
           System.out.println("RECORD INSERTED" +uc);
       }
    }
}
