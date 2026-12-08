import java.sql.*;
public  class CreateTable
{
    public static void main(String[] args) throws Exception
    {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con=DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/EMPLOYEE_DETAILS","root","HARENDRA@5");
            Statement st= con.createStatement();
            st.executeUpdate("CREATE TABLE EMPLOYEE(ENO INT PRIMARY KEY AUTO_INCREMENT, ENAME VARCHAR(20) NOT NULL,ESALARY DOUBLE(10,2) DEFAULT 0 NOT NULL , EADDRESS VARCHAR(50) NOT NULL)");
        System.out.println("Table Created Successfully");
        con.close();
    }

}
