import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;
import java.util.*;

public class DynamicInput {
    public static void main(String[] args) throws Exception {

        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/EMPLOYEE_DETAILS", "root", "HARENDRA@5");
        Statement st = con.createStatement();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("ENTER EMPLOYEE NAME :");
            String name = sc.next();
            System.out.println("ENTER EMPLOYEE SALARY :");
            double salary = sc.nextDouble();
            System.out.println("ENTER EMPLOYEE ADDRESS :");
            String address = sc.next();
            String sqlquery = String.format("INSERT INTO EMPLOYEE(ENAME,ESALARY,EADDRESS) VALUES('%s',%f,'%s')", name, salary, address);
            st.executeUpdate(sqlquery);
            System.out.println("RECORD INSERTED SUCCESSFULLY");
            System.out.println("DO YOU WANT TO INSERT ONE MORE RECORD[YES/NO]:");
            String option = sc.next();
            if (option.equalsIgnoreCase("NO")) {
                break;
            }
        }
    }
}
