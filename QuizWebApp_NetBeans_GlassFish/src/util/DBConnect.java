package util;
import java.sql.*;

public class DBConnect {
    // CHỈNH SỬA: thay host, port, dbname, user, pass theo môi trường của bạn
    private static final String URL = "jdbc:mysql://localhost:3306/quizdb";
    private static final String USER = "root"; // thay bằng user MySQL của bạn
    private static final String PASS = ""; // thay bằng password MySQL của bạn

    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
