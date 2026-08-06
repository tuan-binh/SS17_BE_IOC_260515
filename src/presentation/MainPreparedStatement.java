package presentation;

import utils.ConnectDB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class MainPreparedStatement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        // Bài toán: Thêm mới một sinh viên nhập từ bàn phím

        // B1: Tạo kết nối


        // B trung gian nhập hay hiển thị yêu cầu trước đó
        System.out.println("Nhập tên sinh viên: ");
        String name = sc.nextLine();
        System.out.println("Nhập tuổi: ");
        int age = Integer.parseInt(sc.nextLine());

        // B2: Khởi tạo đối tượng để tương tác với DB
        // B3: Viết câu lệnh SQL
        // try-catch resource
        try (
                Connection conn = ConnectDB.openConnection(); // khi hết try-catch tự đóng
                PreparedStatement ptst = conn.prepareStatement("""
                    INSERT INTO students (full_name,age) VALUES (?,?)
                """);
                ) {


            // B4: set các tham số
            ptst.setString(1, name);
            ptst.setInt(2, age);

            // B5: thực thi
            int row = ptst.executeUpdate();

            // B6: hiển thị kết quả thành công hay thật bại
            if(row != 0) {
                System.out.println("Thêm mới thành công");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
//        finally {
//            if(ptst != null) {
//                try {
//                    ptst.close();
//                } catch (SQLException e) {
//                    throw new RuntimeException(e);
//                }
//            }
//
//            if(conn != null) {
//                try {
//                    conn.close();
//                } catch (SQLException e) {
//                    throw new RuntimeException(e);
//                }
//            }
//        }








    }
}
