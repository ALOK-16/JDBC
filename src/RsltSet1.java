import java.sql.*;

public class RsltSet1
{
    public static void main(String[] args) throws Exception
    {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/EMPLOYEE_DETAILS", "root", "HARENDRA@5");
        Statement st = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_READ_ONLY);
        ResultSet rs= st.executeQuery("SELECT * FROM EMPLOYEE");
        System.out.println("RECORD IN FORWARD DIRECTION");
        while (rs.next())
        {
            System.out.println(rs.getInt(1)+"\t"+rs.getString(2)+"\t"+ rs.getInt(3)+"\t"+ rs.getString(4));
        }
        System.out.println("\n");
        System.out.println("RECORD IN BACKWARD DIRECTION");
        while (rs.previous())
        {
            System.out.println(rs.getInt(1)+"\t"+rs.getString(2)+"\t"+ rs.getInt(3)+"\t"+ rs.getString(4));
        }

    }
}
