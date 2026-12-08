import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class BatchUpdts
{
    public static void main(String[] args) throws Exception
    {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/EMPLOYEE_DETAILS", "root", "HARENDRA@5");
        Statement st= con.createStatement();
       // st.addBatch("SELECT * FROM EMPLOYEEE");
        st.addBatch("INSERT INTO EMPLOYEE(ENAME,ESALARY,EADDRESS) VALUES('NITESH SHUKLA',50000,'UTTAR PRADESH')");
        st.addBatch("UPDATE EMPLOYEE SET ESALARY=35000 WHERE ENAME='SAHIL SHAIKH'");
        int[] count = st.executeBatch();
        int UpdateCount=0;
        for (int x:count)
        {
            UpdateCount=UpdateCount+x;
        }
        System.out.println("THE NUMBER OF ROWS UPDATED :"+UpdateCount);
    }
}
