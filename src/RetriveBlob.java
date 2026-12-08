import java.io.FileOutputStream;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class RetriveBlob {
    public static void main(String[] args) throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/EMPLOYEE_DETAILS", "root", "HARENDRA@5");
        PreparedStatement pst = con.prepareStatement("SELECT * FROM PERSON");
        ResultSet rs = pst.executeQuery();
        FileOutputStream os = new FileOutputStream("ALOK_NEW.jpeg");
        if (rs.next()) {
            String name = rs.getString(1);
            InputStream is = rs.getBinaryStream(2);
            byte[] buffer = new byte[1024];

            while(is.read(buffer) > 0) {
                os.write(buffer);
            }

            os.flush();
            System.out.println("IMAGE IS AVAILABLE IN : ALOK_NEW.jpeg");
        }

        con.close();
    }
}
