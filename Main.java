import java.sql.Connection;
import java.sql.DriverManager;

public class Main {
    public static void main(String[] args) {

        String url = "jdbc:sqlserver://localhost\\SQLEXPRESS;databaseName=master;integratedSecurity=true;encrypt=true;trustServerCertificate=true";

        try {
            Connection conn = DriverManager.getConnection(url);
            System.out.println("Connected thành công!");
        } catch (Exception e) {
            System.out.println("Lỗi kết nối!");
            e.printStackTrace();
        }
    }
}
