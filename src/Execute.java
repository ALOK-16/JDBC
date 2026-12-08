import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class Execute {
    public static void main(String[] args) throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/EMPLOYEE_DETAILS", "root", "HARENDRA@5");
        Statement st = con.createStatement();
        Scanner sc=new Scanner(System.in);
        System.out.println("ENTER THE QUERY");
        String SqlQuery=sc.nextLine();
        boolean b=st.execute(SqlQuery);
        if(b==true)    //SELECT QUERY
        {
            ResultSet rs=st.getResultSet();
            while (rs.next())
            {
                System.out.println( rs.getInt(1)+"\t"+ rs.getString(2)+"\t"+rs.getInt(3)+"\t"+ rs.getString(4));
            }
        }
        else   // NON SELECT QUERY
        {
            int UpdateCount=st.getUpdateCount();
            System.out.println("THE NO OF ROW EFFECTED :"+UpdateCount);
        }
    }
}
