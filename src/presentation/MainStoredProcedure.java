package presentation;

import utils.ConnectDB;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
import java.util.Scanner;

public class MainStoredProcedure {
    public static void main(String[] args) {
        // Bài toán: tôi nhập vào id sinh viên hãy trả về kết quả tuổi sau 20 năm là bao nhiêu
        // gửi vào id student và phải out ra là tuổi của sinh viên sau 20 năm là bao nhiêu

        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập vào id của sinh viên: ");
        int id = Integer.parseInt(sc.nextLine());

        try (
                Connection conn = ConnectDB.openConnection();
                CallableStatement ctst = conn.prepareCall("CALL proc_get_age_after_20_year(?,?)");
                ) {

            // Set tham số
            ctst.setInt(1, id);

            // đăng ký tham số OUT
            ctst.registerOutParameter(2, Types.INTEGER);

            // thực thi
            ctst.execute();

            // lấy ra giá trị tham số OUT
            System.out.println("Tuổi của sinh viên sau 20 năm là " + ctst.getInt(2));

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }
}
