import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        double num1 = sc.nextDouble();
        double num2 = sc.nextDouble();
        String operator = sc.next();
        double result = 0;
        switch (operator) {
            case "+":
                result = num1 + num2;
                break;
            case "-":
                result = num1 - num2;
                break;
            case "*":
                result = num1 * num2;
                break;
            case "/":
                if (num2 != 0) {
                    result = num1 / num2;
                } else {
                    System.out.println("Cannot divide by zero!");
                    return;
                }
                break;
            default:
                System.out.println("Invalid operator!");
                return;
        }
        
        System.out.println(result);
        saveHistory(num1, operator, num2, result);
    }

    public static void saveHistory(double num1, String operator, double num2, double result) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO history (num1, operator, num2, result) VALUES (?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setDouble(1, num1);
            ps.setString(2, operator);
            ps.setDouble(3, num2);
            ps.setDouble(4, result);

            ps.executeUpdate();

            System.out.println("History saved successfully!");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}