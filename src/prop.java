import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Properties;

public class prop {
    public static void main(String[] args) throws Exception {
        Properties pro = new Properties();
        FileInputStream is = new FileInputStream("DataBase.Properties");
        pro.load(is);//to load  all properties from properties file into java properties object
        String jdbcurl = pro.getProperty("URL");
        String jdbcuser = pro.getProperty("USER");
        String jdbcpassword = pro.getProperty("PASSWORD");
        Connection con = DriverManager.getConnection(jdbcurl, jdbcuser, jdbcpassword);
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM EMPLOYEE");
        while (rs.next()) {
            System.out.println(rs.getInt(1) + "\t" + rs.getString(2) + "\t" + rs.getInt(3) + "\t" + rs.getString(4));
        }
        con.close();
        System.out.println(System.getProperty("user.dir"));

    }

}
