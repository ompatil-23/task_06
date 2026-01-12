import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class task_06 {
   static Scanner scan = new Scanner(System.in);
    public int options(){
        int choice = 0;
        choice = scan.nextInt();
        switch (choice){
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            default:
                return 0;
        }
    }
    public static void main(String[] args){
        try{
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "system","9325947763");
            System.out.println("What do u want do with ur account?");
            System.out.println("Enter, \n" +
                    "1 for insert\n" +
                    "2 for update\n" +
                    "3 for select\n" +
                    "4 for delete\n");
            task_06 obj = new task_06();
            int i = obj.options();
            if (i == 0)
                System.out.println("Pls, enter valid choice..");
            else if (i == 1){
                PreparedStatement stm1 = con.prepareStatement("insert into students values (?, ?, ?, ?)");
                System.out.println("Enter ur ID : ");
                int id = scan.nextInt();
                System.out.println("Enter ur name : ");
                String name = scan.next();
                System.out.println("Enter ur course name : ");
                String course = scan.next();
                System.out.println("Enter ur age : ");
                int age = scan.nextInt();
                stm1.setInt(1,id);
                stm1.setString(2,name);
                stm1.setString(3,course);
                stm1.setInt(4,age);
                stm1.executeUpdate();
                System.out.println("Values inserted...");
            } else if (i == 2){
                System.out.println("Enter ur ID : ");
                int id = scan.nextInt();
                System.out.println("Enter ur name : ");
                String name = scan.next();
                System.out.println("Enter ur course name : ");
                String course = scan.next();
                System.out.println("Enter ur age : ");
                int age = scan.nextInt();
                PreparedStatement stm2 = con.prepareStatement("update students set student_id = ?, name = ?, course = ?, age = ?");
                stm2.setInt(1,id);
                stm2.setString(2,name);
                stm2.setString(3,course);
                stm2.setInt(4,age);
                stm2.executeUpdate();
                System.out.println("Table updated....");
            } else if (i == 3) {
                int j = 0;
                System.out.println("What do u want to see?\nEnter,\n1 for name\n2 for course\n3 for age");
                j = scan.nextInt();
                switch (j){
                    case 1:
                        System.out.println("Enter ur id : ");
                        int id = scan.nextInt();
                        PreparedStatement stm3_1 = con.prepareStatement("select name from students where student_id = ?");
                        stm3_1.setInt(1,id);
                        ResultSet rs1 = stm3_1.executeQuery();
                        while(rs1.next()){
                            System.out.println("Your name is "+rs1.getString("name"));
                        }
                    case 2:
                        System.out.println("Enter ur id : ");
                        int id2 = scan.nextInt();
                        PreparedStatement stm3_2 = con.prepareStatement("select course from students where student_id = ?");
                        stm3_2.setInt(1,id2);
                        ResultSet rs2 = stm3_2.executeQuery();
                        while(rs2.next()){
                            System.out.println("Your course is "+rs2.getString("course"));
                        }
                    case 3:
                        System.out.println("Enter ur id : ");
                        int id3 = scan.nextInt();
                        PreparedStatement stm3_3 = con.prepareStatement("select age from students where student_id = ?");
                        stm3_3.setInt(1,id3);
                        ResultSet rs3 = stm3_3.executeQuery();
                        while(rs3.next()){
                            System.out.println("Your age is "+rs3.getString("age"));
                        }
                    default:
                        System.out.println("Enter valid choice ...");
                }
            } else if (i == 4) {
                System.out.println("Enter ur id : ");
                int id4 = scan.nextInt();
                PreparedStatement stm4 = con.prepareStatement("delete students where id = ?");
                stm4.setInt(1,id4);
                stm4.executeUpdate();
                System.out.println("Row deleted successfully....");
            }else{
                System.out.println("Invalid choice..");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
