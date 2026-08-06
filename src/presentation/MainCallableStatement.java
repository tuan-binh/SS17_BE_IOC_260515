package presentation;

import entity.Student;
import utils.ConnectDB;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class MainCallableStatement {
    public static void main(String[] args) {
        // Bài toán: Lấy danh sách sinh viên có tuổi từ 18 đến 25
        Scanner sc = new Scanner(System.in);

        System.out.println("Nhập vào độ tuổi thấp nhất: ");
        int minAge = Integer.parseInt(sc.nextLine());
        System.out.println("Nhập vào độ tuổi cao nhất: ");
        int maxAge = Integer.parseInt(sc.nextLine());

        try (
                Connection conn = ConnectDB.openConnection();
                CallableStatement ctst = conn.prepareCall("SELECT * FROM get_students_by_range_age(?,?)");
                ) {
            ctst.setInt(1, minAge);
            ctst.setInt(2, maxAge);

            ResultSet rs = ctst.executeQuery();
            while (rs.next()) {
                Student student = new Student(
                        rs.getInt("id"),
                        rs.getString("full_name"),
                        rs.getInt("age")
                );
                System.out.println(student);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
}
