package presentation;

import entity.Student;
import utils.ConnectDB;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Connection con = ConnectDB.openConnection();
        System.out.println("Kết nối thành công");

        // Bài toán: Lấy danh sách sinh viên và hiển thị lên màn hình

        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students";

        try {
            Statement statement = con.createStatement();

            // thực thi câu lệnh SQL
            /**
             * execute -> boolean - thực thi được tất cả câu lệnh SQL
             *
             * executeQuery -> (trả về Resultset) truy vấn - thực thi những câu lệnh truy vấn
             *
             * executeUpdate -> (trả về int - số dòng bị thay đổi) - insert, update và delete
             *
             * */

            ResultSet rs = statement.executeQuery(sql);

            while (rs.next()) {
                Student student = new Student(
                        rs.getInt("id"),
                        rs.getString("full_name"),
                        rs.getInt("age")
                );

                students.add(student);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        students.forEach(System.out::println);

    }
}
