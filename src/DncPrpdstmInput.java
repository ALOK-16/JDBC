import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class DncPrpdstmInput {
    public static void main(String[] args) throws Exception {
        boolean flag = false;
        String SqlQuery = "INSERT INTO EMPLOYEE (ENAME,ESALARY,EADDRESS) VALUES (?,?,?)";
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/EMPLOYEE_DETAILS", "root", "HARENDRA@5");
        PreparedStatement pst = con.prepareStatement(SqlQuery);
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("ENTER EMPLOYEE NAME :");
            String name = sc.nextLine();
            System.out.println("ENTER EMPLOYEE SALARY :");
            int salary = sc.nextInt();
            sc.nextLine();
            System.out.println("ENTER EMPLOYEE ADDRESS :");
            String address = sc.nextLine();
            pst.setString(1, name);
            pst.setInt(2, salary);
            pst.setString(3, address);
            pst.executeUpdate();
            System.out.println("RECORD INSERTED SUCCESSSFULLY");
            System.out.println("DO YOU WANT TO INSERT ONE MORE RECORD [YES/NO] :");
            String option = sc.nextLine();
            if (option.equalsIgnoreCase("NO")) {
                break;
            }
        }
    }

}

