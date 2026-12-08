import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class InsertIntoTable
{
    public static void main(String[] args) throws Exception
    {
        Connection con= DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/EMPLOYEE_DETAILS","root","HARENDRA@5");
        Statement st=con.createStatement();
       int updatecount= st.executeUpdate("INSERT INTO EMPLOYEE(ENAME,ESALARY,EADDRESS) VALUES('ALOK SHUKLA','10000000.00','UTTAR PRADESH')");
        System.out.println("the number of rows inserted is"+ updatecount);
        con.close();
    }
}
